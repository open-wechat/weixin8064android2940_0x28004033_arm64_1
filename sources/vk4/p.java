package vk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f384077d;

    public p(s sVar, n nVar) {
        this.f384077d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f384077d;
        String str = sVar.f384089c;
        if (str == null) {
            return;
        }
        r6[] r6VarArrG = new r6(str).r().G(new o(this));
        if (r6VarArrG != null) {
            for (r6 r6Var : r6VarArrG) {
                m2.j("MicroMsg.ViewCaptureHelper", "deleteFile file: %s, result: %b", r6Var.o(), Boolean.valueOf(r6Var.l()));
            }
        }
        sVar.f384089c = null;
    }
}
