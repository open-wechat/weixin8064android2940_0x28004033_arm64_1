package com.tencent.mm.plugin.fav.ui.widget;

import a12.o;
import a12.p;
import a12.q;
import a12.x;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.c5;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import r75.a0;

/* loaded from: classes3.dex */
public class FavSearchActionView extends LinearLayout implements a0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f95864m = 0;

    /* renamed from: d, reason: collision with root package name */
    public ImageButton f95865d;

    /* renamed from: e, reason: collision with root package name */
    public FavTagPanel f95866e;

    /* renamed from: f, reason: collision with root package name */
    public final List f95867f;

    /* renamed from: g, reason: collision with root package name */
    public final List f95868g;

    /* renamed from: h, reason: collision with root package name */
    public final List f95869h;

    /* renamed from: i, reason: collision with root package name */
    public q f95870i;

    public FavSearchActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f95867f = new LinkedList();
        this.f95868g = new LinkedList();
        this.f95869h = new LinkedList();
    }

    public static String a(Context context, int i16) {
        if (context == null) {
            return "";
        }
        if (i16 == 3) {
            return context.getString(R.string.cdh);
        }
        if (i16 == 5) {
            return context.getString(R.string.cdf);
        }
        if (i16 == 6) {
            return context.getString(R.string.cd_);
        }
        if (i16 == 7) {
            return context.getString(R.string.cda);
        }
        if (i16 == 8) {
            return context.getString(R.string.f47152cd1);
        }
        if (i16 == 17) {
            return context.getString(R.string.cde);
        }
        if (i16 == 18) {
            return context.getString(R.string.cdc);
        }
        switch (i16) {
        }
        return "";
    }

    public final void b() {
        if (this.f95867f.isEmpty() && this.f95868g.isEmpty()) {
            this.f95866e.setEditHint(getResources().getString(R.string.f46521y8));
        } else {
            this.f95866e.setEditHint("");
        }
    }

    public final void c(String str) {
        List list = this.f95869h;
        ((LinkedList) list).clear();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        for (String str2 : str.split(" ")) {
            if (!x8.K0(str2)) {
                ((LinkedList) list).add(str2);
            }
        }
    }

    public void d(int i16, boolean z16) {
        List list = this.f95867f;
        ((LinkedList) list).clear();
        ((LinkedList) list).add(Integer.valueOf(i16));
        if (this.f95866e == null) {
            return;
        }
        b();
        this.f95866e.setType(a(getContext(), i16));
        if (this.f95870i == null) {
            return;
        }
        c(this.f95866e.getEditText());
        if (z16) {
            ((c5) this.f95870i).a(list, this.f95869h, this.f95868g, false);
        }
        g0.INSTANCE.c(11126, 1);
    }

    public List<String> getSearchKeys() {
        FavTagPanel favTagPanel = this.f95866e;
        if (favTagPanel != null) {
            c(favTagPanel.getEditText());
        }
        return this.f95869h;
    }

    public List<String> getSearchTags() {
        return this.f95868g;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f95865d = (ImageButton) findViewById(R.id.mdl);
        FavTagPanel favTagPanel = (FavTagPanel) findViewById(R.id.dwl);
        this.f95866e = favTagPanel;
        if (favTagPanel != null) {
            favTagPanel.setEditTextColor(getResources().getColor(R.color.f35557fa));
            this.f95866e.setTagTipsDrawable(0);
            this.f95866e.setTagHighlineBG(0);
            this.f95866e.setTagSelectedBG(0);
            this.f95866e.setTagSelectedTextColorRes(R.color.aaq);
            this.f95866e.setTagNormalBG(0);
            this.f95866e.setTagNormalTextColorRes(R.color.aaw);
            this.f95866e.setEditHint(getResources().getString(R.string.f46521y8));
            this.f95866e.k(true);
            FavTagPanel favTagPanel2 = this.f95866e;
            favTagPanel2.f185985o = false;
            favTagPanel2.f185986p = true;
            favTagPanel2.setCallBack((x) new o(this));
        }
        ImageButton imageButton = this.f95865d;
        if (imageButton != null) {
            imageButton.setOnClickListener(new p(this));
        }
    }

    public void setOnSearchChangedListener(q qVar) {
        this.f95870i = qVar;
    }
}
