package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b1 extends c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f18245a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(String text) {
        super(null);
        kotlin.jvm.internal.o.g(text, "text");
        this.f18245a = text;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$XmlText");
        String str = "XmlText(text='" + this.f18245a + "')";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$XmlText");
        return str;
    }
}
