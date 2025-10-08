package xp;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ b f425746d;

    public a(b bVar) {
        this.f425746d = bVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        di5.l lVar;
        b bVar = this.f425746d;
        bVar.getClass();
        m2.j("MicroMsg.EmojiLoader.EmojiFetcher", "callback " + i16 + ' ' + fVar + ' ' + gVar, null);
        if (i16 != 0 || gVar == null || gVar.field_retCode != 0) {
            if ((i16 != 0 || (gVar != null && gVar.field_retCode != 0)) && (lVar = bVar.f425748b) != null) {
                lVar.invoke(Boolean.FALSE);
            }
            return 0;
        }
        bVar.getClass();
        StringBuilder sb6 = new StringBuilder("download ");
        j jVar = bVar.f425747a;
        if (jVar == null) {
            o.o("fetcherConfig");
            throw null;
        }
        sb6.append(jVar.f425763a.getMd5());
        sb6.append(" finish");
        m2.j("MicroMsg.EmojiLoader.EmojiFetcher", sb6.toString(), null);
        di5.l lVar2 = bVar.f425748b;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.TRUE);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
