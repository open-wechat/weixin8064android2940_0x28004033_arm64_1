package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ky extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qy f126950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky(qy qyVar) {
        super(0);
        this.f126950d = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        qy qyVar = this.f126950d;
        t21.h hVar = qyVar.f127555w;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        Activity context = qyVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("view_id", "projection_type");
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(qyVar.f127556x));
        lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("projection_time", Long.valueOf(nt0.kc.c() - qyVar.E));
        lVarArr[4] = new oh5.l("break_source", 1);
        ((kq1.a) vVar).lc("break_projection", ph5.c1.j(lVarArr), 25496);
        ah0.v.V(new sx(qyVar.f127555w, qyVar, false));
        qyVar.f127555w = null;
        qyVar.f127556x = 0L;
        return oh5.f0.f319900a;
    }
}
