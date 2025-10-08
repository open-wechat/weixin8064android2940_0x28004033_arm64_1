package aw0;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class d3 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ long f9723d;

    /* renamed from: e */
    public final /* synthetic */ t2 f9724e;

    /* renamed from: f */
    public final /* synthetic */ String f9725f;

    /* renamed from: g */
    public final /* synthetic */ String f9726g;

    /* renamed from: h */
    public final /* synthetic */ int f9727h;

    /* renamed from: i */
    public final /* synthetic */ String f9728i;

    /* renamed from: m */
    public final /* synthetic */ long f9729m;

    /* renamed from: n */
    public final /* synthetic */ e3 f9730n;

    public d3(e3 e3Var, long j16, t2 t2Var, String str, String str2, int i16, String str3, long j17) {
        this.f9730n = e3Var;
        this.f9723d = j16;
        this.f9724e = t2Var;
        this.f9725f = str;
        this.f9726g = str2;
        this.f9727h = i16;
        this.f9728i = str3;
        this.f9729m = j17;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        return this.f9730n.b(i16, gVar, this.f9723d, this.f9724e, this.f9725f, this.f9726g, this.f9727h, this.f9728i, this.f9729m);
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
