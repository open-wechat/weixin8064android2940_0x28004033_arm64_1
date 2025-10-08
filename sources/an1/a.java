package an1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.y6;
import wk.v;

/* loaded from: classes13.dex */
public final class a implements v {

    /* renamed from: a */
    public final /* synthetic */ e f4604a;

    public a(e eVar) {
        this.f4604a = eVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.ScreenCastAudioEncoder", "onRecError state is in " + i16, null);
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        if (bArr != null) {
            e eVar = this.f4604a;
            eVar.getClass();
            try {
                di5.l lVar = eVar.f4608a;
                if (lVar != null) {
                    lVar.invoke(bArr);
                }
                y6 y6Var = eVar.f4611d;
                if (y6Var != null) {
                    y6Var.write(bArr);
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.ScreenCastAudioEncoder", "error write to local", null);
            }
        }
    }
}
