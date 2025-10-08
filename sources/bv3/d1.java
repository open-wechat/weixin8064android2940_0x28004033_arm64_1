package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes4.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ XmlSerializer f18251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(XmlSerializer xmlSerializer) {
        super(1);
        this.f18251d = xmlSerializer;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalStateException, IOException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$serialize$1");
        c1 curNode = (c1) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$serialize$1");
        kotlin.jvm.internal.o.g(curNode, "curNode");
        boolean z16 = curNode instanceof z0;
        XmlSerializer xmlSerializer = this.f18251d;
        if (z16) {
            z0 z0Var = (z0) curNode;
            xmlSerializer.startTag(null, z0Var.b());
            SnsMethodCalculate.markStartTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
            SnsMethodCalculate.markEndTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
            for (oh5.l lVar : z0Var.f18363b) {
                xmlSerializer.attribute(null, (String) lVar.f319907d, (String) lVar.f319908e);
            }
        } else if (curNode instanceof a1) {
            xmlSerializer.text("");
            SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagEnd");
            SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagEnd");
            xmlSerializer.endTag(null, ((a1) curNode).f18242a);
        } else if (curNode instanceof b1) {
            SnsMethodCalculate.markStartTimeMs("getText", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$XmlText");
            SnsMethodCalculate.markEndTimeMs("getText", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$XmlText");
            xmlSerializer.text(((b1) curNode).f18245a);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$serialize$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$serialize$1");
        return f0Var;
    }
}
