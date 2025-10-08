package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f376077a;

    /* renamed from: b, reason: collision with root package name */
    public final String f376078b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f376079c;

    public x2(int i16, String eventName, Map map, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(eventName, "eventName");
        this.f376077a = i16;
        this.f376078b = eventName;
        this.f376079c = map;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
            return true;
        }
        if (!(obj instanceof x2)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
            return false;
        }
        x2 x2Var = (x2) obj;
        if (this.f376077a != x2Var.f376077a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f376078b, x2Var.f376078b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f376079c, x2Var.f376079c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        int iHashCode = ((Integer.hashCode(this.f376077a) * 31) + this.f376078b.hashCode()) * 31;
        Map map = this.f376079c;
        int iHashCode2 = iHashCode + (map == null ? 0 : map.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        String str = "DynamicTemplateEvent(eventType=" + this.f376077a + ", eventName=" + this.f376078b + ", eventData=" + this.f376079c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEvent");
        return str;
    }
}
