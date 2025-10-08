package um1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f374285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f374286e;

    public a(String str, String str2) {
        this.f374285d = str;
        this.f374286e = str2;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        m2.j("MicroMsg.CDNDownloadHelpper", "getCdnAuthInfo, mediaId = %s", str);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        if (i16 == -21005) {
            m2.j("MicroMsg.CDNDownloadHelpper", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        String str2 = this.f374285d;
        if (i16 != 0) {
            m2.e("MicroMsg.CDNDownloadHelpper", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            for (int i17 = 0; i17 < ((ArrayList) c.f374288a).size(); i17++) {
                WeakReference weakReference = (WeakReference) ((ArrayList) c.f374288a).get(i17);
                if (weakReference != null && (bVar4 = (b) weakReference.get()) != null) {
                    bVar4.K(str2);
                }
            }
            return 0;
        }
        if (fVar != null) {
            m2.j("MicroMsg.CDNDownloadHelpper", "progressInfo : %s", fVar.toString());
            long j16 = fVar.field_toltalLength;
            long j17 = j16 > 0 ? (fVar.field_finishedLength * 100) / j16 : 0L;
            long j18 = j17 >= 0 ? j17 > 100 ? 100L : j17 : 0L;
            for (int i18 = 0; i18 < ((ArrayList) c.f374288a).size(); i18++) {
                WeakReference weakReference2 = (WeakReference) ((ArrayList) c.f374288a).get(i18);
                if (weakReference2 != null && (bVar3 = (b) weakReference2.get()) != null) {
                    bVar3.b2(str2, (int) j18, 100);
                }
            }
            return 0;
        }
        if (gVar != null) {
            int i19 = gVar.field_retCode;
            if (i19 != 0) {
                m2.e("MicroMsg.CDNDownloadHelpper", "cdntra clientid:%s , sceneResult.retCode:%d , sceneResult[%s]", str, Integer.valueOf(i19), gVar);
                for (int i26 = 0; i26 < ((ArrayList) c.f374288a).size(); i26++) {
                    WeakReference weakReference3 = (WeakReference) ((ArrayList) c.f374288a).get(i26);
                    if (weakReference3 != null && (bVar2 = (b) weakReference3.get()) != null) {
                        bVar2.K(str2);
                    }
                }
            } else {
                m2.j("MicroMsg.CDNDownloadHelpper", "cdn trans suceess, sceneResult[%s]", gVar);
                for (int i27 = 0; i27 < ((ArrayList) c.f374288a).size(); i27++) {
                    WeakReference weakReference4 = (WeakReference) ((ArrayList) c.f374288a).get(i27);
                    if (weakReference4 != null && (bVar = (b) weakReference4.get()) != null) {
                        bVar.G1(str2, this.f374286e);
                    }
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        m2.j("MicroMsg.CDNDownloadHelpper", "decodePrepareResponse, mediaId = %s", str);
        return null;
    }
}
