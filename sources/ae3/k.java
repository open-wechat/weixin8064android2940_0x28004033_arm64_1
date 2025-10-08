package ae3;

import android.os.SystemClock;
import com.tencent.mm.plugin.palm.ui.PalmPrintMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.YTBizPalmRegister;
import java.io.ByteArrayOutputStream;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public final class k implements dm.j {

    /* renamed from: d */
    public final PalmPrintMainUI f2722d;

    /* renamed from: e */
    public String f2723e;

    /* renamed from: f */
    public String f2724f;

    /* renamed from: g */
    public be3.h f2725g;

    /* renamed from: h */
    public be3.g f2726h;

    public k(PalmPrintMainUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f2722d = activity;
        this.f2723e = "";
        this.f2724f = "";
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws NoSuchAlgorithmException {
        YTBizPalmRegister.ImageDataResult imageDataResult;
        YTBizPalmRegister.ImageDataResult imageDataResult2;
        m2.j("MicroMsg.PalmPrintLogic", "[cdnCallback] mediaId:" + str + "\uff0cstartRet:" + i16 + "\uff0cproginfo:" + fVar + "\uff0cres:" + gVar, null);
        if (i16 == -21005) {
            m2.e("MicroMsg.PalmPrintLogic", "[cdnCallback] failed\uff0crepeated request, this mediaID is uploading", null);
            return 0;
        }
        PalmPrintMainUI palmPrintMainUI = this.f2722d;
        if (gVar == null || gVar.field_retCode != 0 || !kotlin.jvm.internal.o.b(this.f2723e, str)) {
            if (i16 == 0) {
                return 0;
            }
            t.f2739a.e(this.f2723e, gVar != null ? gVar.field_fileId : null, palmPrintMainUI.f144071g, Integer.valueOf(i16), gVar != null ? Long.valueOf(gVar.field_fileLength) : null);
            m2.e("MicroMsg.PalmPrintLogic", "[cdnCallback] failed\uff1astartRet != 0", null);
            g gVar2 = g.f2712a;
            gVar2.a(this.f2724f);
            gVar2.i(palmPrintMainUI, 80042, "ERR_PALM_CDN_UPLOAD", kotlin.jvm.internal.o.b(palmPrintMainUI.f144072h, "1") ? this.f2725g : null, kotlin.jvm.internal.o.b(palmPrintMainUI.f144072h, "1") ? this.f2726h : null);
            return 0;
        }
        t tVar = t.f2739a;
        tVar.e(this.f2723e, gVar.field_fileId, palmPrintMainUI.f144071g, 0, Long.valueOf(gVar.field_fileLength));
        m2.j("MicroMsg.PalmPrintLogic", "[cdnCallback] success, do check palm result", null);
        String str2 = this.f2724f;
        if (str2 == null || str2.length() == 0) {
            m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, path is empty!", null);
        } else if (w6.k(str2)) {
            w6.h(str2);
        } else {
            m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, file is not exits, path: " + str2 + '!', null);
        }
        String str3 = gVar.field_fileId;
        String str4 = gVar.field_aesKey;
        be3.h hVar = this.f2725g;
        String str5 = (hVar == null || (imageDataResult2 = hVar.f14748b) == null) ? null : imageDataResult2.md5Hex;
        String str6 = str5 == null ? "" : str5;
        String str7 = (hVar == null || (imageDataResult = hVar.f14749c) == null) ? null : imageDataResult.md5Hex;
        String str8 = str7 == null ? "" : str7;
        be3.g gVar3 = this.f2726h;
        String str9 = gVar3 != null ? gVar3.f14744b : null;
        tVar.d("checkpalmuseronlineopenresource");
        ma5.g gVarJ = new zd3.a(palmPrintMainUI.f144071g, str4, str3, palmPrintMainUI.f144078q, str6, str8, str9).j();
        gVarJ.m(palmPrintMainUI);
        gVarJ.K(new h(this));
        return 0;
    }

    public final dm.l a(String str) {
        dm.l lVar = new dm.l();
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(", ");
        sb6.append(str);
        byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        lVar.field_mediaId = rj.k.g(bytes);
        lVar.field_fullpath = str;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 1;
        lVar.field_bzScene = 0;
        lVar.field_largesvideo = 0;
        lVar.f214951h = 5;
        return lVar;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
