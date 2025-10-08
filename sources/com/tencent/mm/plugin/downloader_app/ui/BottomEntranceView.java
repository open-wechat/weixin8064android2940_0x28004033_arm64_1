package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import is4.a;
import js1.g;
import r75.a0;
import ys1.c;

/* loaded from: classes9.dex */
public class BottomEntranceView extends RelativeLayout implements a0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f91982i = 0;

    /* renamed from: d, reason: collision with root package name */
    public g f91983d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f91984e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f91985f;

    /* renamed from: g, reason: collision with root package name */
    public int f91986g;

    /* renamed from: h, reason: collision with root package name */
    public int f91987h;

    public BottomEntranceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private int getDisplayHeight() {
        return nk.b(getContext()).y;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.f91984e = (TextView) findViewById(R.id.dh8);
        this.f91985f = (ImageView) findViewById(R.id.dh6);
        float fQ = a.q(getContext());
        this.f91985f.getLayoutParams().height = (int) (this.f91985f.getLayoutParams().height * fQ);
        this.f91985f.getLayoutParams().width = (int) (this.f91985f.getLayoutParams().width * fQ);
        this.f91985f.requestLayout();
        this.f91987h = ((getDisplayHeight() - nk.a(getContext())) - nk.h(getContext())) - nk.c(getContext());
        this.f91986g = getResources().getDimensionPixelSize(R.dimen.f36948pb);
        getViewTreeObserver().addOnGlobalLayoutListener(new ys1.a(this));
        setOnClickListener(new c(this));
    }

    public void setData(g gVar) {
        if (gVar == null || x8.K0(gVar.f283853d) || x8.K0(gVar.f283854e)) {
            setVisibility(8);
            return;
        }
        this.f91983d = gVar;
        setVisibility(0);
        this.f91984e.setText(this.f91983d.f283853d);
    }
}
