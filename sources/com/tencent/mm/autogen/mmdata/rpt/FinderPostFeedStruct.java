package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderPostFeedStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54679d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54680e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f54681f = "";

    @Override // ql3.a
    public int g() {
        return 19086;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f54679d);
        stringBuffer.append(",0,0,0,0,0,");
        stringBuffer.append(this.f54680e);
        stringBuffer.append(",0,0,0,0,");
        stringBuffer.append(this.f54681f);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:0\r\nSessionId:");
        stringBuffer.append(this.f54679d);
        stringBuffer.append("\r\nFeedId:0\r\nVideoSource:0\r\nPostTime:0\r\nVideoZip:0\r\nCdnUploadTime:0\r\nMediaInfo:");
        stringBuffer.append(this.f54680e);
        stringBuffer.append("\r\nPostStatus:0\r\nRemuxTime:0\r\nInnerVersion:0\r\nCdnUploadRetCode:0\r\nNetType:");
        stringBuffer.append(this.f54681f);
        stringBuffer.append("\r\nRetryCount:0\r\nUploadSpeed:0");
        return stringBuffer.toString();
    }
}
