package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class SnsBigPicClickRatioStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57547d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57548e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f57549f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f57550g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f57551h = "";

    @Override // ql3.a
    public int g() {
        return 11599;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,0,0,0,");
        stringBuffer.append(this.f57547d);
        stringBuffer.append(",0,0,0,0,0,0,0,");
        stringBuffer.append(this.f57548e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57549f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57550g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57551h);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PictureCount:0\r\nPictureClickedCount:0\r\nPictureFirstClickIndex:0\r\nNetworkType:0\r\nSnsItemId:0\r\nPublishid:");
        stringBuffer.append(this.f57547d);
        stringBuffer.append("\r\nLastMsgChatInterval:0\r\nTotalMsgCount:0\r\nPictureHistoryClickedCount:0\r\nPictureHistoryPostCount:0\r\nlikeCountSnapShot:0\r\ncommentCountSnapShot:0\r\nPictureDownloadCount:0\r\nPictureScanIndexArray:");
        stringBuffer.append(this.f57548e);
        stringBuffer.append("\r\nPictureScaleInIndexArray:");
        stringBuffer.append(this.f57549f);
        stringBuffer.append("\r\nPictureScaleOutIndexArray:");
        stringBuffer.append(this.f57550g);
        stringBuffer.append("\r\npreloadPicCnt:0\r\npreloadPicIndexArray:");
        stringBuffer.append(this.f57551h);
        stringBuffer.append("\r\nIsCollapsed:0");
        return stringBuffer.toString();
    }
}
