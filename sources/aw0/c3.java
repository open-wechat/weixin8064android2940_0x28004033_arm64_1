package aw0;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class c3 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ long f9706d;

    /* renamed from: e */
    public final /* synthetic */ t2 f9707e;

    /* renamed from: f */
    public final /* synthetic */ String f9708f;

    /* renamed from: g */
    public final /* synthetic */ String f9709g;

    /* renamed from: h */
    public final /* synthetic */ int f9710h;

    /* renamed from: i */
    public final /* synthetic */ String f9711i;

    /* renamed from: m */
    public final /* synthetic */ long f9712m;

    /* renamed from: n */
    public final /* synthetic */ e3 f9713n;

    public c3(e3 e3Var, long j16, t2 t2Var, String str, String str2, int i16, String str3, long j17) {
        this.f9713n = e3Var;
        this.f9706d = j16;
        this.f9707e = t2Var;
        this.f9708f = str;
        this.f9709g = str2;
        this.f9710h = i16;
        this.f9711i = str3;
        this.f9712m = j17;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        return this.f9713n.b(i16, gVar, this.f9706d, this.f9707e, this.f9708f, this.f9709g, this.f9710h, this.f9711i, this.f9712m);
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
