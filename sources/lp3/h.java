package lp3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f299106d;

    public h(k kVar) {
        this.f299106d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "check short link timeout", null);
        k kVar = this.f299106d;
        kVar.f299118n.set(true);
        kVar.a();
        u uVar = kVar.f299111d;
        if (uVar != null) {
            uVar.a(kVar.f299112e, false, null);
        }
    }
}
