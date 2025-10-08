package kq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public class p implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f293532d;

    public p(q qVar) {
        this.f293532d = qVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        q qVar = this.f293532d;
        qVar.f293526f = gVar;
        m2.j("MicroMsg.EmojiUploadCDN", "cdn callback: %s, %s", str, Integer.valueOf(i16));
        if (i16 != 0) {
            if (w6.k(qVar.f293534h)) {
                w6.h(qVar.f293534h);
            }
            qVar.a(11, null);
            return 0;
        }
        if (fVar != null) {
            m2.j("MicroMsg.EmojiUploadCDN", "cdn callback progress: %s, %s, %s", Integer.valueOf(fVar.field_status), Long.valueOf(fVar.field_finishedLength), Long.valueOf(fVar.field_toltalLength));
        }
        if (gVar != null) {
            m2.j("MicroMsg.EmojiUploadCDN", "cdn callback result: %s, %s", Integer.valueOf(gVar.field_retCode), gVar.f214929g);
            if (w6.k(qVar.f293534h)) {
                w6.h(qVar.f293534h);
            }
            String str2 = gVar.f214929g;
            if (gVar.field_retCode != 0 || x8.K0(str2)) {
                int i17 = gVar.field_retCode;
                if (i17 <= -20000 || i17 >= 0) {
                    qVar.a(11, null);
                } else if (i17 == -447) {
                    qVar.a(2, null);
                } else if (i17 == -448) {
                    qVar.a(8, null);
                } else {
                    qVar.b();
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - qVar.f293524d;
                m2.j("MicroMsg.EmojiUploadCDN", "complete cost %d, size %d, rate %d", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(qVar.f293521a.field_size), Long.valueOf(r2.field_size / jCurrentTimeMillis));
                qVar.a(0, str2);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
