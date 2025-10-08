package n73;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.i8;
import nt0.n8;
import rg0.j1;

/* loaded from: classes14.dex */
public class h implements i8 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f309283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f309284e;

    public h(k kVar, f fVar) {
        this.f309284e = kVar;
        this.f309283d = fVar;
    }

    @Override // nt0.i8
    public void Q() {
        k kVar = this.f309284e;
        m2.j("MicroMsg.MsgSynchronizeServer", "receive onNotifyUserStatusChange, needWaitExtLoginCallback[%b], isWebWXOnline:[%b]", Boolean.valueOf(kVar.f309294d), Boolean.valueOf(j1.b().u()));
        if (kVar.f309294d && j1.b().u()) {
            m2.j("MicroMsg.MsgSynchronizeServer", "onNotifyUserStatusChange need send msgSynchronize appMsg.", null);
            n8.b().H(this);
            kVar.f309294d = false;
            kVar.c(this.f309283d, false);
        }
    }
}
