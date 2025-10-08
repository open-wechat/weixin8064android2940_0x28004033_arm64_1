package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class z0 extends c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f18362a;

    /* renamed from: b, reason: collision with root package name */
    public final List f18363b;

    /* renamed from: c, reason: collision with root package name */
    public List f18364c;

    /* renamed from: d, reason: collision with root package name */
    public final String f18365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(String name, List attributeList, List subNodes, String aliasName) {
        super(null);
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(attributeList, "attributeList");
        kotlin.jvm.internal.o.g(subNodes, "subNodes");
        kotlin.jvm.internal.o.g(aliasName, "aliasName");
        this.f18362a = name;
        this.f18363b = attributeList;
        this.f18364c = subNodes;
        this.f18365d = aliasName;
    }

    public final void a(c1 tag) {
        SnsMethodCalculate.markStartTimeMs("addTag", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f18364c.add(0, tag);
        SnsMethodCalculate.markEndTimeMs("addTag", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        return this.f18362a;
    }

    public final List c() {
        SnsMethodCalculate.markStartTimeMs("getSubNodes", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        List list = this.f18364c;
        SnsMethodCalculate.markEndTimeMs("getSubNodes", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        return list;
    }

    public final void d(List list) {
        SnsMethodCalculate.markStartTimeMs("setSubNodes", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        kotlin.jvm.internal.o.g(list, "<set-?>");
        this.f18364c = list;
        SnsMethodCalculate.markEndTimeMs("setSubNodes", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        String str = "TagBegin(name='" + this.f18362a + "', attributeList=" + this.f18363b + ", aliasName" + this.f18365d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
        return str;
    }
}
