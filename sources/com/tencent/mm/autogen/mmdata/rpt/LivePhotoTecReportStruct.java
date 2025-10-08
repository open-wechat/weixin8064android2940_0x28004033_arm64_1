package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import ql3.a;

/* loaded from: classes4.dex */
public final class LivePhotoTecReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f55793f;

    /* renamed from: h, reason: collision with root package name */
    public int f55795h;

    /* renamed from: d, reason: collision with root package name */
    public String f55791d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f55792e = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;

    /* renamed from: g, reason: collision with root package name */
    public String f55794g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55796i = "";

    @Override // ql3.a
    public int g() {
        return 33708;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55791d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55792e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55793f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55794g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55795h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55796i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FunName:");
        stringBuffer.append(this.f55791d);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f55792e);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f55793f);
        stringBuffer.append("\r\nExtras:");
        stringBuffer.append(this.f55794g);
        stringBuffer.append("\r\nCoreVersion:");
        stringBuffer.append(this.f55795h);
        stringBuffer.append("\r\nSysVersion:");
        stringBuffer.append(this.f55796i);
        return stringBuffer.toString();
    }
}
