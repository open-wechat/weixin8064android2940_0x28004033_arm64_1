package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class AppBrandMenuHeader extends LinearLayout {
    public static final wt0.o0 G = new wt0.o0(is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 1.8f), is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 18));
    public View A;
    public RecyclerView B;
    public LinearLayout C;
    public RecyclerView D;
    public RecyclerView E;
    public Boolean F;

    /* renamed from: d */
    public final c65.c f81293d;

    /* renamed from: e */
    public View f81294e;

    /* renamed from: f */
    public boolean f81295f;

    /* renamed from: g */
    public LinearLayout f81296g;

    /* renamed from: h */
    public TextView f81297h;

    /* renamed from: i */
    public ImageView f81298i;

    /* renamed from: m */
    public TextView f81299m;

    /* renamed from: n */
    public TextView f81300n;

    /* renamed from: o */
    public TextView f81301o;

    /* renamed from: p */
    public TextView f81302p;

    /* renamed from: q */
    public ImageView f81303q;

    /* renamed from: r */
    public TextView f81304r;

    /* renamed from: s */
    public TextView f81305s;

    /* renamed from: t */
    public LinearLayout f81306t;

    /* renamed from: u */
    public LinearLayout f81307u;

    /* renamed from: v */
    public FrameLayout f81308v;

    /* renamed from: w */
    public LinearLayout f81309w;

    /* renamed from: x */
    public TextView f81310x;

    /* renamed from: y */
    public TextView f81311y;

    /* renamed from: z */
    public TextView f81312z;

    public AppBrandMenuHeader(Context context) {
        super(context);
        this.f81293d = new c65.c();
        this.f81294e = LayoutInflater.from(context).inflate(R.layout.fi, this);
    }

    public final void a(boolean z16) {
        if (z16) {
            this.f81297h.setVisibility(0);
            this.f81298i.setVisibility(8);
        } else {
            this.f81297h.setVisibility(8);
            this.f81298i.setVisibility(0);
        }
    }

    public final void b(String str, String str2, String str3) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = str;
        w0Var.f275954c = 0;
        w0Var.f275960f = str2 + "?" + str3;
        w0Var.f275967k = 1246;
        w0Var.f275962g = true;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(getContext(), w0Var);
    }

    public final boolean c(wq4.d9 d9Var) {
        wq4.a9 a9Var;
        LinkedList linkedList;
        return (d9Var == null || (a9Var = d9Var.f397232g) == null || (linkedList = a9Var.f394541d) == null || linkedList.isEmpty()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f81293d.dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x046e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setPage(com.tencent.mm.plugin.appbrand.page.h7 r29) {
        /*
            Method dump skipped, instructions count: 1859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.AppBrandMenuHeader.setPage(com.tencent.mm.plugin.appbrand.page.h7):void");
    }

    public AppBrandMenuHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81293d = new c65.c();
        this.f81294e = LayoutInflater.from(context).inflate(R.layout.fi, this);
    }
}
