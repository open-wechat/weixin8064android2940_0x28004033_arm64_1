package kk3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fn0.b f290956d;

    public m(fn0.b bVar) {
        this.f290956d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.MediaFileUtil", "deleteDaemonMediaFile", null);
        c0 c0Var = c0.f290904a;
        fn0.b bVar = this.f290956d;
        c0Var.j(bVar.f231928f);
        c0Var.j(bVar.f231929g);
    }
}
