package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a1 extends c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f18242a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String name) {
        super(null);
        kotlin.jvm.internal.o.g(name, "name");
        this.f18242a = name;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagEnd");
        String str = "TagEnd(name='" + this.f18242a + "')";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagEnd");
        return str;
    }
}
