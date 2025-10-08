package com.tencent.mm.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import q35.p;
import q35.q;
import q35.r;
import q35.u;
import q35.v;

/* loaded from: classes2.dex */
public class FTSSearchView extends LinearLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f196617q = 0;

    /* renamed from: d, reason: collision with root package name */
    public TextView f196618d;

    /* renamed from: e, reason: collision with root package name */
    public View f196619e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f196620f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f196621g;

    /* renamed from: h, reason: collision with root package name */
    public FTSEditTextView f196622h;

    /* renamed from: i, reason: collision with root package name */
    public View f196623i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f196624m;

    /* renamed from: n, reason: collision with root package name */
    public WeImageView f196625n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f196626o;

    /* renamed from: p, reason: collision with root package name */
    public v f196627p;

    public FTSSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196626o = false;
        a();
    }

    public final void a() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        boolean z16 = this.f196626o;
        layoutInflater.inflate(z16 ? R.layout.bbq : R.layout.bbp, (ViewGroup) this, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mdr);
        this.f196620f = linearLayout;
        if (z16) {
            linearLayout.setBackgroundColor(getResources().getColor(R.color.f35353u));
        }
        this.f196621g = (LinearLayout) findViewById(R.id.h1e);
        TextView textView = (TextView) findViewById(R.id.b5i);
        this.f196618d = textView;
        textView.setOnClickListener(new p(this));
        WeImageView weImageView = (WeImageView) findViewById(R.id.meb);
        this.f196625n = weImageView;
        weImageView.setVisibility(z16 ? 8 : 0);
        this.f196622h = (FTSEditTextView) findViewById(R.id.gfl);
        if (this.f196624m) {
            View viewFindViewById = findViewById(R.id.gfn);
            this.f196623i = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/search/FTSSearchView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/ui/search/FTSSearchView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f196623i.setOnClickListener(new q(this));
        }
        this.f196625n.setOnClickListener(new r(this));
    }

    public FTSEditTextView getFtsEditText() {
        return this.f196622h;
    }

    public LinearLayout getSearchContainer() {
        return this.f196620f;
    }

    public WeImageView getSearchIcon() {
        return this.f196625n;
    }

    public void setCancelBtnVisible(int i16) {
        TextView textView = this.f196618d;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void setImageSearchListener(u uVar) {
    }

    public void setSearchViewListener(v vVar) {
        this.f196627p = vVar;
    }

    public FTSSearchView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f196626o = false;
        a();
    }

    public FTSSearchView(Context context, boolean z16) {
        super(context);
        this.f196626o = false;
        this.f196624m = z16;
        a();
    }

    public FTSSearchView(Context context, boolean z16, boolean z17) {
        super(context);
        this.f196626o = false;
        this.f196624m = z16;
        this.f196626o = z17;
        a();
    }
}
