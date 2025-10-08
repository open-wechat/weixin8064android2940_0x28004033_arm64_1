package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class u1 extends c75.r {

    /* renamed from: e */
    public final boolean f115017e;

    /* renamed from: f */
    public final int f115018f;

    /* renamed from: g */
    public final float f115019g;

    /* renamed from: h */
    public final rg2.j f115020h;

    /* renamed from: i */
    public final di5.p f115021i;

    /* renamed from: m */
    public ViewGroup f115022m;

    public u1(boolean z16, int i16, float f16, rg2.j jVar, di5.p jumProfileCallback) {
        kotlin.jvm.internal.o.g(jumProfileCallback, "jumProfileCallback");
        this.f115017e = z16;
        this.f115018f = i16;
        this.f115019g = f16;
        this.f115020h = jVar;
        this.f115021i = jumProfileCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dxw;
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x020a  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r24, c75.c r25, int r26, int r27, boolean r28, java.util.List r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.u1.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.n(R.id.fs4).setBackground(fv4.a.e(holder.f20431e.getResources(), R.raw.nearby_living_card_btm_bg, 0.0f));
    }

    public final void n(c75.s0 s0Var, q04 q04Var, vg2.b bVar) {
        ImageView imageView = (ImageView) s0Var.n(R.id.o70);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.icp);
        View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag("nearby-live-fluent-preview-view-tag") : null;
        if (viewFindViewWithTag != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveReplayConvert", "bindCover remove fluentView", null);
            if (viewGroup != null) {
                viewGroup.removeView(viewFindViewWithTag);
            }
        }
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("LiveReplayConvert", "bindCover return for thumbIv is null.", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i16 = this.f115018f;
        layoutParams.width = i16;
        float f16 = i16;
        float f17 = this.f115019g;
        layoutParams.height = (int) (f17 * f16);
        imageView.setLayoutParams(layoutParams);
        ViewGroup viewGroup2 = (ViewGroup) s0Var.n(R.id.k68);
        ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i16;
        }
        ViewGroup viewGroup3 = (ViewGroup) s0Var.n(R.id.k68);
        ViewGroup.LayoutParams layoutParams3 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (f17 * f16);
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String str = bVar.f381533q;
        if (str == null) {
            str = "";
        }
        h0Var.f292782d = str;
        if (str.length() == 0) {
            String strY = md2.j4.f304079a.y(q04Var, 1);
            if (strY.length() > 0) {
                h0Var.f292782d = strY;
            } else {
                String strConcat = bVar.f381533q;
                if (strConcat == null) {
                    String string = q04Var.getString(16);
                    boolean z16 = x8.f182599a;
                    if (string == null) {
                        string = "";
                    }
                    String string2 = q04Var.getString(20);
                    if (string2 == null) {
                        string2 = "";
                    }
                    strConcat = string.concat(string2);
                }
                h0Var.f292782d = strConcat;
            }
        }
        if (x8.K0((String) h0Var.f292782d)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string3 = q04Var.getString(19);
            sb6.append(string3 != null ? string3 : "");
            h0Var.f292782d = sb6.toString();
        }
        ((ImageView) s0Var.n(R.id.o70)).setTag(Long.valueOf(bVar.getFeedObject().getFeedObject().getId()));
        FinderObject feedObject = bVar.getFeedObject().getFeedObject();
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3((String) h0Var.f292782d, f40.f119621e), this.f115017e ? p1Var.h(oe2.o1.f319041w) : p1Var.h(oe2.o1.f319025d));
        p1 p1Var2 = new p1(feedObject, h0Var, bVar);
        cVarB.getClass();
        cVarB.f247288g = p1Var2;
        cVarB.f247287f = new q1(feedObject, h0Var, bVar);
        cVarB.c(imageView);
    }
}
