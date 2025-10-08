package com.tencent.mm.sdk.platformtools;

/* loaded from: classes7.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public String f182575a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuffer f182576b;

    public x0(String str) {
        this.f182575a = "";
        StringBuffer stringBuffer = new StringBuffer();
        this.f182576b = stringBuffer;
        this.f182575a = str;
        stringBuffer.append("<" + str + ">");
    }

    public void a(String str, String str2) {
        StringBuffer stringBuffer = this.f182576b;
        stringBuffer.append("<" + str + ">");
        if (x8.K0(str2)) {
            stringBuffer.append("");
        } else if (str2.contains("]]>")) {
            stringBuffer.append("<![CDATA[" + x8.p(str2) + "]]>");
        } else {
            stringBuffer.append("<![CDATA[" + str2 + "]]>");
        }
        stringBuffer.append("</" + str + ">");
    }
}
