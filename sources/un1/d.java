package un1;

import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.service.CDNDownloadServiceSlot;
import com.tencent.mm.sdk.platformtools.m2;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public class d implements j {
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
            m2.j("MicroMsg.CDNDownloadServiceSlot", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        if (i16 != 0) {
            m2.e("MicroMsg.CDNDownloadServiceSlot", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            CDNDownloadServiceSlot.b(str, 4, i16, null);
            return 0;
        }
        if (fVar != null) {
            try {
                CDNDownloadServiceSlot.f90135e.Ad(str, fVar.field_finishedLength, fVar.field_toltalLength);
            } catch (RemoteException e16) {
                m2.e("MicroMsg.CDNDownloadServiceSlot", "updateProgressChange: " + e16, null);
            }
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                m2.e("MicroMsg.CDNDownloadServiceSlot", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                CDNDownloadServiceSlot.b(str, 4, gVar.field_retCode, null);
            } else {
                m2.j("MicroMsg.CDNDownloadServiceSlot", "cdn trans suceess, media id : %s", str);
                CDNDownloadServiceSlot.b(str, 3, 0, null);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
