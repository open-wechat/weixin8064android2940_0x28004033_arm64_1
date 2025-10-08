package aw0;

import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class g1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9759d;

    /* renamed from: e */
    public final /* synthetic */ j1 f9760e;

    public g1(j1 j1Var, String str) {
        this.f9760e = j1Var;
        this.f9759d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1 j1Var = this.f9760e;
        u0 u0Var = j1Var.f9798a;
        String str = this.f9759d;
        if (u0Var.N(str).equals(str)) {
            return;
        }
        w6.h(j1Var.f9798a.N(str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "delete thumbPath %s", str);
    }
}
