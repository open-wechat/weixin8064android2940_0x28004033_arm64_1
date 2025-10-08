package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class BizExptReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52696d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52697e = "";

    @Override // ql3.a
    public int g() {
        return 28651;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52696d);
        stringBuffer.append(",0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,");
        stringBuffer.append(this.f52697e);
        stringBuffer.append(",0,0,0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f52696d);
        stringBuffer.append("\r\nType:0\r\nExptType:0\r\nEnterInPageCache:0\r\nBoxUnreadCount:0\r\nBoxHasRedDot:0\r\nListMsgCount:0\r\nFinderCardCntInTop5:0\r\nFinderCardCntInTop10:0\r\nAdCardCntInTop5:0\r\nAdCardCntInTop10:0\r\nValidExposedMsgCnt:0\r\nInvalidExposedMsgCnt:0\r\nExposedMsgMaxIndex:0\r\nReceiveMsgCntInBox:0\r\nSepLineType:0\r\nSepLineFirstExposeIndex:0\r\nClickRecoFlowUnfold:0\r\nSessionIdInt:0\r\nBizRecCardCntInTop5:0\r\nBizRecCardCntInTop10:0\r\nExtraData:");
        stringBuffer.append(this.f52697e);
        stringBuffer.append("\r\nExposedMsgMinIndex:0\r\nArticelClickCount:0\r\nEngineGroupExist:0\r\nFirstScreenMsgIndex:0\r\nNavNewMsgClickCnt:0\r\nMsgExpandMoreCnt:0\r\nIsDataEnd:0");
        return stringBuffer.toString();
    }
}
