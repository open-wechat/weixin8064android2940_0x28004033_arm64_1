package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.Arrays;
import tw4.d5;

/* loaded from: classes3.dex */
public final class k0 extends d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f190375c;

    /* renamed from: d, reason: collision with root package name */
    public final View f190376d;

    /* renamed from: e, reason: collision with root package name */
    public final View f190377e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f190378f;

    /* renamed from: g, reason: collision with root package name */
    public int f190379g;

    /* renamed from: h, reason: collision with root package name */
    public int f190380h;

    /* renamed from: i, reason: collision with root package name */
    public int f190381i;

    /* renamed from: j, reason: collision with root package name */
    public j0 f190382j;

    /* renamed from: k, reason: collision with root package name */
    public View.OnClickListener f190383k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f190375c = context;
        this.f190379g = 5;
        this.f190382j = j0.f190373e;
        setContentView(LayoutInflater.from(context).inflate(R.layout.cbs, (ViewGroup) null));
        setOutsideTouchable(true);
        setFocusable(true);
        View viewFindViewById = getContentView().findViewById(R.id.ovk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f190376d = viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.jge);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f190377e = viewFindViewById2;
        getContentView().setOnClickListener(new i0(this));
    }

    public final void a(View anchor) {
        int height;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!this.f190378f) {
            getContentView().measure(0, 0);
            this.f190378f = true;
        }
        int measuredWidth = getContentView().getMeasuredWidth();
        int measuredHeight = getContentView().getMeasuredHeight();
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int width = iArr[0] + ((anchor.getWidth() - measuredWidth) / 2);
        int i16 = iArr[1] - measuredHeight;
        Point pointH = oj.h(this.f190375c);
        int i17 = pointH.x;
        int i18 = pointH.y;
        int i19 = this.f190379g;
        int i26 = (i17 - i19) - measuredWidth;
        int i27 = i19 + 0;
        if (width <= i26 && width < i27) {
            width = i27;
        }
        View view = this.f190376d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        View view2 = this.f190377e;
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).setMarginStart(((iArr[0] + (anchor.getWidth() / 2)) - width) - (view.getMeasuredWidth() / 2));
        if (i16 <= this.f190381i) {
            j0 j0Var = this.f190382j;
            j0 j0Var2 = j0.f190372d;
            if (j0Var != j0Var2) {
                float f16 = 180;
                getContentView().setRotation(getContentView().getRotation() + f16);
                view2.setRotation(view2.getRotation() + f16);
                this.f190382j = j0Var2;
            }
            height = i16 + this.f190380h + measuredHeight + anchor.getHeight();
        } else {
            j0 j0Var3 = this.f190382j;
            j0 j0Var4 = j0.f190373e;
            if (j0Var3 != j0Var4) {
                float f17 = 180;
                getContentView().setRotation(getContentView().getRotation() + f17);
                view2.setRotation(view2.getRotation() + f17);
                this.f190382j = j0Var4;
            }
            height = i16 - this.f190380h;
        }
        setAnimationStyle(R.style.f49634ec);
        showAtLocation(anchor, 0, width, height);
        kotlin.jvm.internal.o.f(String.format("popX:%s, popY:%s, sw:%s, sh:%s, pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 6)), "format(...)");
    }
}
