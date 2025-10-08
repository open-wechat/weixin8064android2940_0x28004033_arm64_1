package com.tencent.mm.ui.conversation;

import android.os.Looper;
import com.tencent.mm.repairer.config.chatting.RepairerConfigTopReportDuration;
import java.util.Collection;

/* loaded from: classes7.dex */
public class s6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f195201d;

    public s6(MainUI mainUI) {
        this.f195201d = mainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f195201d.f194441w;
        if (!qVar.f195107t) {
            qVar.f195107t = true;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().f66469a.a(qVar, Looper.getMainLooper());
            nt0.n8.b().q().a(qVar);
            qVar.h();
        }
        o5 o5Var = this.f195201d.f194442x;
        if (o5Var.D) {
            return;
        }
        o5Var.D = true;
        nt0.n8.b().q().a(o5Var);
        o5Var.B(true);
        if (o5Var.t()) {
            Collection collectionO = o5Var.o();
            long j16 = o5Var.f195054t;
            long j17 = 100 * ((long) 1.0f);
            if (j16 <= 0) {
                return;
            }
            String strS = nt0.w1.s();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getLong("top_session_info_report", 0L) > qy1.d.g().c(new RepairerConfigTopReportDuration()) * 1000) {
                ((rd5.t0) rd5.t0.f344539d).g(new n05.a(collectionO, j16, j17, jCurrentTimeMillis, strS));
            }
        }
    }
}
