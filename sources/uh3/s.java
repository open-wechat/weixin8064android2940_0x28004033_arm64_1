package uh3;

import bv4.n0;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import f12.o2;
import java.util.List;
import wq4.q04;

/* loaded from: classes10.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373030d;

    public s(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373030d = finderRedPacketCoverEditUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q04 q04Var = new q04();
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373030d;
        q04Var.set(0, finderRedPacketCoverEditUI.f146400e);
        bv4.m mVarC = n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        finderRedPacketCoverEditUI.f146408p = ((o2) ((jb0.v) mVarC)).Ca(q04Var, 0, 0, null);
        List listC = ph5.b0.c(Long.valueOf(finderRedPacketCoverEditUI.f146409q));
        l65.k kVar = finderRedPacketCoverEditUI.f146408p;
        if (kVar != null) {
            kVar.a(listC, new r(finderRedPacketCoverEditUI));
        }
    }
}
