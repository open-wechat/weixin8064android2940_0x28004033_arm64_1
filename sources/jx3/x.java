package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Map;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuffer f284577a = new StringBuffer();

    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("append", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        if (!x8.K0(str)) {
            this.f284577a.append(str);
        }
        SnsMethodCalculate.markEndTimeMs("append", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("endTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        this.f284577a.append("</" + str + ">");
        SnsMethodCalculate.markEndTimeMs("endTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("getXml", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        String string = this.f284577a.toString();
        SnsMethodCalculate.markEndTimeMs("getXml", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        return string;
    }

    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        boolean zK0 = x8.K0(str);
        StringBuffer stringBuffer = this.f284577a;
        if (zK0) {
            stringBuffer.append("");
        } else if (str.contains("]]>")) {
            stringBuffer.append("<![CDATA[" + x8.p(str) + "]]>");
        } else {
            stringBuffer.append("<![CDATA[" + str + "]]>");
        }
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public void e(String str) {
        SnsMethodCalculate.markStartTimeMs("startTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        this.f284577a.append("<" + str + ">");
        SnsMethodCalculate.markEndTimeMs("startTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public void f(String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("startTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        StringBuffer stringBuffer = this.f284577a;
        stringBuffer.append("<" + str);
        for (String str2 : map.keySet()) {
            stringBuffer.append(" " + str2 + "=\"" + ((String) map.get(str2)) + "\" ");
        }
        stringBuffer.append(">");
        map.clear();
        SnsMethodCalculate.markEndTimeMs("startTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public void g(int i16) {
        SnsMethodCalculate.markStartTimeMs(MimeTypes.BASE_TYPE_TEXT, "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        this.f284577a.append(i16);
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        SnsMethodCalculate.markEndTimeMs(MimeTypes.BASE_TYPE_TEXT, "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }

    public void h(String str) {
        SnsMethodCalculate.markStartTimeMs(MimeTypes.BASE_TYPE_TEXT, "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
        d(str);
        SnsMethodCalculate.markEndTimeMs(MimeTypes.BASE_TYPE_TEXT, "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert$pullXml");
    }
}
