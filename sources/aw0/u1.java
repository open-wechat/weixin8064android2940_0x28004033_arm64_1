package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class u1 implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f10014a;

    public u1(s1 s1Var) {
        this.f10014a = s1Var;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "onUploadFailure, errCode:%s, uploadID:%s", Integer.valueOf(i16), str);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "onUploadFailure, uploadId:%s", str);
        s1 s1Var = this.f10014a;
        b3.H(s1Var.f9921f);
        s1Var.f9919d.onSceneEnd(3, i16, "", s1Var);
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
        s1 s1Var = this.f10014a;
        s1Var.f9926n = b3.g(s1Var.f9921f);
        t2 t2Var = s1Var.f9926n;
        if (t2Var == null || t2Var.f9972i == 105) {
            int i16 = t2Var == null ? -1 : t2Var.f9972i;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s info is null or has paused, status:%d", s1Var.N(), Integer.valueOf(i16));
            ro4.e eVar = s1Var.f9930r;
            if (eVar != null) {
                ((ap4.e) eVar).f();
            }
            s1Var.f9919d.onSceneEnd(3, 0, "info is null or has paused, status" + i16, s1Var);
            s1Var.f9925m.a(3, 0);
            return;
        }
        t2 t2Var2 = s1Var.f9928p;
        if (t2Var2 != null) {
            if (t2Var2.f9967d > j16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoOriginCgi", "%s cdntra originFileInfo cdnEndProc error oldpos:%d newpos:%d", s1Var.N(), Integer.valueOf(s1Var.f9928p.f9967d), Long.valueOf(j16));
                return;
            }
            t2Var2.f9974k = x8.i1();
            t2 t2Var3 = s1Var.f9928p;
            t2Var3.f9967d = (int) j16;
            t2Var3.U = 1032;
            b3.R(t2Var3);
            return;
        }
        if (t2Var.f9967d > j16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoOriginCgi", "%s cdntra cdnEndProc error oldpos:%d newpos:%d", s1Var.N(), Integer.valueOf(s1Var.f9926n.f9967d), Long.valueOf(j16));
            return;
        }
        t2Var.f9974k = x8.i1();
        t2 t2Var4 = s1Var.f9926n;
        t2Var4.f9967d = (int) j16;
        t2Var4.U = 1032;
        b3.R(t2Var4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0224  */
    @Override // ap4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(ap4.k r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u1.c(ap4.k):void");
    }
}
