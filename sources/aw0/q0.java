package aw0;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class q0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ t0 f9909d;

    public q0(t0 t0Var) {
        this.f9909d = t0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        t0 t0Var = this.f9909d;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetScenePreloadVideoFake", "%d preload video error startRet[%d]", Integer.valueOf(t0Var.hashCode()), Integer.valueOf(i16));
            s0 s0Var = t0Var.f9955r;
            if (s0Var != null) {
                s0Var.a(t0Var, false, 0, 0);
            }
        }
        if (fVar != null) {
            t0Var.hashCode();
        }
        if (gVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "%d preload video error [%d]", Integer.valueOf(t0Var.hashCode()), Integer.valueOf(gVar.field_retCode));
            if (gVar.field_retCode != 0) {
                s0 s0Var2 = t0Var.f9955r;
                if (s0Var2 != null) {
                    s0Var2.a(t0Var, false, 0, 0);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "%d preload video download all video file", Integer.valueOf(t0Var.hashCode()));
                t0Var.f(t0Var.f9943f, (int) gVar.field_fileLength, t0Var.f9944g);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
