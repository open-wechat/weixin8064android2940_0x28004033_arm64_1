package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.kw5;

/* loaded from: classes4.dex */
public class ex implements pp2.o8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kw5 f158495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f158496b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f158497c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f158498d;

    public ex(kw5 kw5Var, Intent intent, Context context, TimeLineObject timeLineObject) {
        this.f158495a = kw5Var;
        this.f158496b = intent;
        this.f158497c = context;
        this.f158498d = timeLineObject;
    }

    @Override // pp2.o8
    public void a(pp2.m8 m8Var) {
        SnsMethodCalculate.markStartTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$1");
        pp2.m8 m8Var2 = pp2.m8.f329513d;
        kw5 kw5Var = this.f158495a;
        boolean z16 = m8Var == m8Var2 ? !com.tencent.mm.sdk.platformtools.x8.K0(kw5Var.getString(5)) : m8Var != pp2.m8.f329514e;
        Context context = this.f158497c;
        Intent intent = this.f158496b;
        if (z16) {
            intent.putExtra("rawUrl", com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsPOICommentFeedNewUrlSwitch"), 0) == 0 ? String.format(tq4.nf.f366638a, kw5Var.getString(5)) : String.format(tq4.nf.f366639b, kw5Var.getString(5), this.f158498d.Id));
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, context);
        } else {
            intent.putExtra("map_view_type", 7);
            intent.putExtra("kwebmap_slat", kw5Var.getFloat(1));
            intent.putExtra("kwebmap_lng", kw5Var.getFloat(0));
            intent.putExtra("kPoiName", kw5Var.getString(3));
            intent.putExtra("Kwebmap_locaion", kw5Var.getString(4));
            oq4.l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$1");
    }
}
