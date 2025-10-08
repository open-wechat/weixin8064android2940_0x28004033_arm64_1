package ng1;

import com.tencent.mm.sdk.platformtools.m2;
import qg1.v;

/* loaded from: classes14.dex */
public class k extends pg1.j {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f311110h;

    public k(u uVar) {
        this.f311110h = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = new v();
        boolean z16 = this.f326998d;
        u uVar = this.f311110h;
        if (z16) {
            long j16 = this.f326999e;
            vVar.f336863d = j16;
            vVar.f336865f = this.f327001g - j16;
            vVar.f336864e = this.f327000f;
            uVar.i(6, 0, vVar);
            hg1.i.L(3, new n(uVar));
            m2.j("MicroMsg.BakPcProcessMgr", "send restore info cmd", null);
            new og1.b(2).P();
            return;
        }
        long j17 = this.f326999e;
        long j18 = this.f327001g;
        if (j17 > j18 && j18 > 0) {
            vVar.f336863d = j17;
            vVar.f336865f = j18 - j17;
        }
        uVar.i(6, 14, vVar);
        m2.e("MicroMsg.BakPcProcessMgr", "init TempDB error", null);
    }
}
