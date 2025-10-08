package aw0;

import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9958d;

    /* renamed from: e */
    public final /* synthetic */ u1 f9959e;

    public t1(u1 u1Var, String str) {
        this.f9959e = u1Var;
        this.f9958d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        u1 u1Var = this.f9959e;
        s1 s1Var = u1Var.f10014a;
        String str = this.f9958d;
        if (s1Var.L(str).equals(str)) {
            return;
        }
        w6.h(u1Var.f10014a.L(str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "delete thumbPath %s", str);
    }
}
