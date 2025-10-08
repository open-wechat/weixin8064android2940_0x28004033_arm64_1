package dy0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;
import org.libpag.PAGFile;
import pj0.u;

/* loaded from: classes9.dex */
public final class d implements j {

    /* renamed from: d */
    public final /* synthetic */ e f216994d;

    /* renamed from: e */
    public final /* synthetic */ String f216995e;

    /* renamed from: f */
    public final /* synthetic */ String f216996f;

    public d(e eVar, String str, String str2) {
        this.f216994d = eVar;
        this.f216995e = str;
        this.f216996f = str2;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        o.g(mediaId, "mediaId");
        e eVar = this.f216994d;
        String str = eVar.f216998g;
        StringBuilder sb6 = new StringBuilder("cdncallback, mediaId:");
        sb6.append(mediaId);
        sb6.append(", startRet:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j(str, sb6.toString(), null);
        if (gVar == null) {
            return 0;
        }
        int i17 = gVar.field_retCode;
        String str2 = this.f216996f;
        if (i17 == 0) {
            String str3 = this.f216995e;
            boolean zK = w6.k(str3);
            long jL = w6.l(str3);
            m2.j(eVar.f216998g, "success, fileExist:" + zK + ", fileLength:" + jL, null);
            long jD = w6.d(str3, str2, false);
            m2.j(eVar.f216998g, "copied length = " + jD, null);
            w6.h(str3);
            eVar.getClass();
            PAGFile pAGFileLoad = PAGFile.Load(str2);
            boolean z17 = true;
            if (!(pAGFileLoad != null)) {
                pAGFileLoad = null;
            }
            if (pAGFileLoad == null) {
                if (eVar.f216997f.f224508c) {
                    m2.j(eVar.f216998g, "PAGFile.Load null , so del file path:" + str2, null);
                    w6.h(str2);
                }
                z17 = false;
            }
            eVar.e(z17 ? new b(str2) : new a(str2, eVar.f217001m));
        } else {
            m2.j(eVar.f216998g, "failed, " + gVar.field_retCode, null);
            eVar.e(new a(str2, gVar.field_retCode));
        }
        eVar.b(u.f327774f);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
