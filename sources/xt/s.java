package xt;

import bu0.x2;
import com.tencent.mm.autogen.mmdata.rpt.BizScreenshotOpReportStruct;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vj.v6;

@cv4.b(dependencies = {x2.class})
/* loaded from: classes6.dex */
public final class s extends bv4.w implements v6 {
    public boolean aa() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_mp_screenshot_show_source, false);
    }

    public BizScreenshotMsgInfo da(String imgPath) {
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        com.tencent.mm.storage.x0 x0VarPa = x2.Pa();
        x0VarPa.getClass();
        com.tencent.mm.storage.v0 v0VarX0 = x0VarPa.x0(imgPath);
        if (v0VarX0 == null) {
            m2.j("MicroMsg.BizScreenshotInfoStorage", "queryNonExpired, screenshotPath: " + imgPath + ", screenshotInfo is null", null);
            return null;
        }
        m2.j("MicroMsg.BizScreenshotInfoStorage", "queryNonExpired, screenshotInfo: " + v0VarX0, null);
        ah0.v.J(null, new com.tencent.mm.storage.w0(x0VarPa));
        if (x8.i1() - v0VarX0.field_screenshotTime >= 2592000) {
            m2.s("MicroMsg.BizScreenshotInfoStorage", "queryNonExpired, screenshotInfo is expired", null);
            return null;
        }
        String field_screenshotMd5 = v0VarX0.field_screenshotMd5;
        kotlin.jvm.internal.o.f(field_screenshotMd5, "field_screenshotMd5");
        String field_url = v0VarX0.field_url;
        kotlin.jvm.internal.o.f(field_url, "field_url");
        return new BizScreenshotMsgInfo(field_screenshotMd5, field_url, v0VarX0.field_itemShowType, v0VarX0.field_biz, v0VarX0.field_mid, v0VarX0.field_idx);
    }

    public void fa(BizScreenshotMsgInfo info, int i16, int i17) {
        kotlin.jvm.internal.o.g(info, "info");
        if (aa()) {
            BizScreenshotOpReportStruct bizScreenshotOpReportStruct = new BizScreenshotOpReportStruct();
            bizScreenshotOpReportStruct.f52725d = bizScreenshotOpReportStruct.b("url", info.f67110e, true);
            bizScreenshotOpReportStruct.f52726e = info.f67112g;
            bizScreenshotOpReportStruct.f52727f = info.f67113h;
            bizScreenshotOpReportStruct.f52728g = info.f67114i;
            bizScreenshotOpReportStruct.f52729h = i16;
            bizScreenshotOpReportStruct.f52730i = i17;
            bizScreenshotOpReportStruct.k();
        }
    }
}
