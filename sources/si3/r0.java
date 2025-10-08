package si3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r0 implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ s0 f356624a;

    public r0(s0 s0Var) {
        this.f356624a = s0Var;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e(this.f356624a.f356628b, "onRecError state is in " + i16, null);
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        di5.p pVar;
        if (bArr == null || i16 <= 0 || (pVar = this.f356624a.f356630d) == null) {
            return;
        }
        pVar.invoke(bArr, Integer.valueOf(i16));
    }
}
