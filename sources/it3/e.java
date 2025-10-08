package it3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f272390a;

    /* renamed from: b, reason: collision with root package name */
    public h f272391b;

    /* renamed from: c, reason: collision with root package name */
    public lt3.a f272392c;

    public e(int i16, h hVar, lt3.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        hVar = (i17 & 2) != 0 ? null : hVar;
        aVar = (i17 & 4) != 0 ? null : aVar;
        this.f272390a = i16;
        this.f272391b = hVar;
        this.f272392c = aVar;
    }

    public final lt3.a a() {
        SnsMethodCalculate.markStartTimeMs("getMbInfoHelper", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        lt3.a aVar = this.f272392c;
        SnsMethodCalculate.markEndTimeMs("getMbInfoHelper", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        return aVar;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
            return true;
        }
        if (!(obj instanceof e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
            return false;
        }
        e eVar = (e) obj;
        if (this.f272390a != eVar.f272390a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f272391b, eVar.f272391b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f272392c, eVar.f272392c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        int iHashCode = Integer.hashCode(this.f272390a) * 31;
        h hVar = this.f272391b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        lt3.a aVar = this.f272392c;
        int iHashCode3 = iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        return iHashCode3;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        String str = "MagicBrushData(activityHash=" + this.f272390a + ", biz=" + this.f272391b + ", mbInfoHelper=" + this.f272392c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
        return str;
    }
}
