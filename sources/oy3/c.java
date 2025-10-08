package oy3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l3;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pw3.u0;
import pw3.x0;
import rg0.j1;
import rj.k;
import wk5.i0;
import wk5.n0;
import wq4.j84;
import wq4.lv5;
import wq4.t84;

/* loaded from: classes4.dex */
public final class c {
    public final int a(lv5 imageInfo) {
        SnsMethodCalculate.markStartTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        o.g(imageInfo, "imageInfo");
        String str = imageInfo.f404465t;
        m2.j("MicroMsg.SnsCmtImageUploadMgr", "checkImageUploadFinish >> id: " + str, null);
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "checkImageUploadFinish localId is empty", null);
            SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 3;
        }
        o.d(str);
        if (!n0.y(str, "sns_cmt_local_", false)) {
            m2.s("MicroMsg.SnsCmtImageUploadMgr", "checkImageUploadFinish >> localId is no contains CMT_IMAGE_LOCAL_SUFFIX", null);
            SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 1;
        }
        int i16 = Integer.parseInt(d(imageInfo));
        if (i16 == -1) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "uploading depend localMediaId can not get the media", null);
            SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 3;
        }
        g2 g2VarJ1 = l4.mc().J1(i16);
        try {
            f from = new t84().parseFrom(g2VarJ1.h());
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MediaUploadInfo");
            t84 t84Var = (t84) from;
            m2.j("MicroMsg.SnsCmtImageUploadMgr", "state " + t84Var.f410560n + "uploadId: " + i16, null);
            if (x0.F0(t84Var)) {
                SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                return 3;
            }
            String str2 = f6.d(l4.ga(), g2VarJ1.e()) + x0.Z(g2VarJ1.e());
            if (w6.l(str2) == 0) {
                m2.j("MicroMsg.SnsCmtImageUploadMgr", "path not exist  " + str2, null);
                SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                return 3;
            }
            if (!x0.G0(t84Var)) {
                SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                return 1;
            }
            if (t84Var.f410556g != null) {
                LinkedList linkedList = t84Var.f410558i;
                if (linkedList.size() > 0) {
                    SnsMethodCalculate.markStartTimeMs("fillInfoWithSnsMedia", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                    String Url = t84Var.f410556g.f402165d;
                    o.f(Url, "Url");
                    String Url2 = ((j84) linkedList.get(0)).f402165d;
                    o.f(Url2, "Url");
                    String md52 = t84Var.f410569w;
                    o.f(md52, "md5");
                    imageInfo.f404452d = Url;
                    imageInfo.f404459n = Url2;
                    imageInfo.f404466u = md52;
                    m2.j("MicroMsg.SnsCmtImageUploadMgr", "fillInfoWithSnsMedia >> url: " + Url + " thumb: " + Url2 + " md5: " + md52, null);
                    SnsMethodCalculate.markEndTimeMs("fillInfoWithSnsMedia", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                    SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
                    return 2;
                }
            }
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "upload info url is error", null);
            SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 3;
        } catch (Exception unused) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "parse uploadInfo error", null);
            SnsMethodCalculate.markEndTimeMs("checkImageUploadFinish", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 3;
        }
    }

    public final int b(lv5 imageInfo) {
        SnsMethodCalculate.markStartTimeMs("getMediaUploadServerError", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        o.g(imageInfo, "imageInfo");
        String strD = imageInfo.f404465t;
        if (strD == null || strD.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("getMediaUploadServerError", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 0;
        }
        o.d(strD);
        if (n0.y(strD, "sns_cmt_local_", false)) {
            strD = d(imageInfo);
        }
        int i16 = Integer.parseInt(strD);
        if (i16 == -1) {
            SnsMethodCalculate.markEndTimeMs("getMediaUploadServerError", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 0;
        }
        try {
            f from = new t84().parseFrom(l4.mc().J1(i16).h());
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MediaUploadInfo");
            int i17 = ((t84) from).f410565s;
            SnsMethodCalculate.markEndTimeMs("getMediaUploadServerError", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return i17;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getMediaUploadServerError", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return 0;
        }
    }

    public final boolean c(lv5 imageInfo) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("insertCmtImageInfoToStorage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        o.g(imageInfo, "imageInfo");
        String str = imageInfo.f404452d;
        m2.j("MicroMsg.SnsCmtImageUploadMgr", "insertCmtImageInfoToStorage >> path: " + str, null);
        if (!w6.k(str)) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "insertCmtImageInfoToStorage, originPath not exist", null);
            SnsMethodCalculate.markEndTimeMs("insertCmtImageInfoToStorage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return false;
        }
        imageInfo.f404452d = str;
        u0 u0Var = new u0(str, 2);
        u0Var.f331569e = 2;
        int iI2 = l4.mc().i2(u0Var);
        m2.j("MicroMsg.SnsCmtImageUploadMgr", "insertCmtImageInfoToStorage >> snsMediaStorageMediaId: " + iI2, null);
        if (iI2 < 0) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "insertCmtImageInfoToStorage, originPath not exist", null);
            SnsMethodCalculate.markEndTimeMs("insertCmtImageInfoToStorage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
            return false;
        }
        String mediaId = String.valueOf(iI2);
        SnsMethodCalculate.markStartTimeMs("wrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        o.g(mediaId, "mediaId");
        imageInfo.f404465t = "sns_cmt_local_".concat(mediaId);
        SnsMethodCalculate.markEndTimeMs("wrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        imageInfo.f404454f = u0Var.f331571g;
        imageInfo.f404455g = u0Var.f331572h;
        imageInfo.f404457i = u0Var.f331573i;
        SnsMethodCalculate.markStartTimeMs("uploadImageInfo", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        m2.j("MicroMsg.SnsCmtImageUploadMgr", "uploadImageInfo >> path: " + imageInfo.f404452d + " id: " + imageInfo.f404465t, null);
        if (l4.Fd()) {
            m2.e("MicroMsg.SnsCmtImageUploadMgr", "is invalid to getSnsInfoStorage", null);
            SnsMethodCalculate.markEndTimeMs("uploadImageInfo", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        } else {
            StringBuilder sb6 = new StringBuilder("");
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            sb6.append(' ');
            sb6.append(System.currentTimeMillis());
            byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            String strG = k.g(bytes);
            int i16 = Integer.parseInt(d(imageInfo));
            l3 l3Var = new l3(i16, strG, false, 0);
            b bVar = b.f323146a;
            SnsMethodCalculate.markStartTimeMs("setCustomCallback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            l3Var.f154642x = bVar;
            SnsMethodCalculate.markEndTimeMs("setCustomCallback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            SnsMethodCalculate.markStartTimeMs("setCdnAppType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            l3Var.f154641w = 115;
            SnsMethodCalculate.markEndTimeMs("setCdnAppType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            l4.Hb().u(i16, l3Var.hashCode());
            j1.n().f345592b.g(l3Var);
            SnsMethodCalculate.markEndTimeMs("uploadImageInfo", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        }
        SnsMethodCalculate.markEndTimeMs("insertCmtImageInfoToStorage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        return true;
    }

    public final String d(lv5 lv5Var) {
        SnsMethodCalculate.markStartTimeMs("unWrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        o.g(lv5Var, "<this>");
        String MediaId = lv5Var.f404465t;
        o.f(MediaId, "MediaId");
        String strR = i0.r(MediaId, "sns_cmt_local_", "", false);
        SnsMethodCalculate.markEndTimeMs("unWrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr");
        return strR;
    }
}
