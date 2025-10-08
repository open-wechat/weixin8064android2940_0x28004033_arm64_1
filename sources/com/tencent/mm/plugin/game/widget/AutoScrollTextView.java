package com.tencent.mm.plugin.game.widget;

import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import bw2.a;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.List;
import w90.e;
import x90.x;

/* loaded from: classes3.dex */
public class AutoScrollTextView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f133475d;

    /* renamed from: e, reason: collision with root package name */
    public int f133476e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f133477f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f133478g;

    /* renamed from: h, reason: collision with root package name */
    public final Animation f133479h;

    /* renamed from: i, reason: collision with root package name */
    public final Animation f133480i;

    /* renamed from: m, reason: collision with root package name */
    public final e4 f133481m;

    public AutoScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f133475d = new ArrayList();
        this.f133476e = 0;
        this.f133481m = new e4(new a(this), true);
        TextView textView = new TextView(context, attributeSet);
        this.f133477f = textView;
        textView.setVisibility(8);
        TextView textView2 = new TextView(context, attributeSet);
        this.f133478g = textView2;
        textView2.setVisibility(8);
        addView(this.f133477f);
        addView(this.f133478g);
        setOrientation(1);
        setGravity(17);
        setPadding(0, 0, 0, 0);
        this.f133479h = AnimationUtils.loadAnimation(context, R.anim.f34726e3);
        this.f133480i = AnimationUtils.loadAnimation(context, R.anim.f34739eg);
    }

    public final void a(TextView textView, String str) {
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        float textSize = textView.getTextSize();
        ((e) xVar).getClass();
        textView.setText(new SpannableString(a0.j(context, str, textSize)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f133481m.d();
    }

    public void setText(List<String> list) {
        ArrayList arrayList = this.f133475d;
        arrayList.clear();
        e4 e4Var = this.f133481m;
        e4Var.d();
        if (list == null || list.size() == 0) {
            this.f133477f.setVisibility(8);
            this.f133478g.setVisibility(8);
            return;
        }
        arrayList.addAll(list);
        a(this.f133477f, (String) arrayList.get(0));
        this.f133477f.setVisibility(0);
        this.f133476e = 0;
        if (arrayList.size() == 1) {
            return;
        }
        e4Var.c(5000L, 5000L);
    }
}
