package xn1;

import com.tencent.mm.sdk.platformtools.m2;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class a implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f425454d;

    public a(c cVar) {
        this.f425454d = cVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, f fVar, g gVar, boolean z16) {
        if (fVar != null) {
            fVar.toString();
        }
        if (gVar != null) {
            gVar.toString();
        }
        if (i16 == -21006) {
            m2.j("FileDownloaderWAGameProxy", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        if (i16 != 0) {
            m2.e("FileDownloaderWAGameProxy", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            c.b(this.f425454d, str, 4, i16, null, false);
            return 0;
        }
        if (fVar == null) {
            if (gVar != null) {
                int i17 = gVar.field_retCode;
                if (i17 != 0) {
                    m2.e("FileDownloaderWAGameProxy", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                    c.b(this.f425454d, str, 4, gVar.field_retCode, null, gVar.field_isResume);
                } else {
                    m2.j("FileDownloaderWAGameProxy", "cdn trans suceess, media id : %s", str);
                    c.b(this.f425454d, str, 3, 0, null, gVar.field_isResume);
                }
            }
            return 0;
        }
        long j16 = fVar.field_finishedLength;
        long j17 = fVar.field_toltalLength;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f425454d.f425458a;
        concurrentHashMap.containsKey(str);
        if (concurrentHashMap.containsKey(str)) {
            ip.b bVar = ((b) concurrentHashMap.get(str)).f425455a;
            if (bVar == null) {
                m2.e("FileDownloaderWAGameProxy", "error proxy_callback null", null);
            } else {
                bVar.c(str, j16, j17);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
