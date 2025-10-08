package aw0;

import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f10029d;

    /* renamed from: e */
    public final /* synthetic */ a1 f10030e;

    public x0(a1 a1Var, String str) {
        this.f10030e = a1Var;
        this.f10029d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f10030e;
        u0 u0Var = a1Var.f9676a;
        String str = this.f10029d;
        if (u0Var.N(str).equals(str)) {
            return;
        }
        w6.h(a1Var.f9676a.N(str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "delete thumbPath %s", str);
    }
}
