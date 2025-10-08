package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import pp2.m8;
import pp2.o8;
import tq4.nf;
import vr.v1;
import wq4.i24;

/* loaded from: classes4.dex */
public class d1 implements o8 {

    /* renamed from: a */
    public final /* synthetic */ i24 f159764a;

    /* renamed from: b */
    public final /* synthetic */ Intent f159765b;

    /* renamed from: c */
    public final /* synthetic */ TimeLineObject f159766c;

    /* renamed from: d */
    public final /* synthetic */ e1 f159767d;

    public d1(e1 e1Var, i24 i24Var, Intent intent, TimeLineObject timeLineObject) {
        this.f159767d = e1Var;
        this.f159764a = i24Var;
        this.f159765b = intent;
        this.f159766c = timeLineObject;
    }

    @Override // pp2.o8
    public void a(m8 m8Var) {
        SnsMethodCalculate.markStartTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7$1");
        m8 m8Var2 = m8.f329513d;
        i24 i24Var = this.f159764a;
        boolean zK0 = true;
        if (m8Var == m8Var2) {
            zK0 = true ^ x8.K0(i24Var.f401275i);
        } else if (m8Var == m8.f329514e) {
            zK0 = false;
        }
        e1 e1Var = this.f159767d;
        Intent intent = this.f159765b;
        if (zK0) {
            i iVar = e1Var.f159770d;
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            int i16 = iVar.U;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            intent.putExtra("rawUrl", i16 == 0 ? String.format(nf.f366638a, i24Var.f401275i) : String.format(nf.f366639b, i24Var.f401275i, this.f159766c.Id));
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, i.s(e1Var.f159770d));
        } else {
            intent.putExtra("map_view_type", 7);
            intent.putExtra("kwebmap_slat", i24Var.f401271e);
            intent.putExtra("kwebmap_lng", i24Var.f401270d);
            intent.putExtra("kPoiName", i24Var.f401273g);
            intent.putExtra("Kwebmap_locaion", i24Var.f401274h);
            oq4.l.j(i.s(e1Var.f159770d), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPoiRedirect", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7$1");
    }
}
