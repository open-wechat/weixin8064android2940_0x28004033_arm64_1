package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public String f156303a;

    /* renamed from: b, reason: collision with root package name */
    public String f156304b;

    /* renamed from: c, reason: collision with root package name */
    public String f156305c;

    /* renamed from: d, reason: collision with root package name */
    public String f156306d;

    /* renamed from: e, reason: collision with root package name */
    public String f156307e;

    /* renamed from: f, reason: collision with root package name */
    public String f156308f;

    /* renamed from: g, reason: collision with root package name */
    public String f156309g;

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
            return false;
        }
        k kVar = (k) obj;
        boolean z16 = Objects.equals(this.f156303a, kVar.f156303a) && Objects.equals(this.f156304b, kVar.f156304b) && Objects.equals(this.f156305c, kVar.f156305c) && Objects.equals(this.f156306d, kVar.f156306d) && Objects.equals(this.f156307e, kVar.f156307e) && Objects.equals(this.f156308f, kVar.f156308f) && Objects.equals(this.f156309g, kVar.f156309g);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
        int iHash = Objects.hash(this.f156303a, this.f156304b, this.f156305c, this.f156306d, this.f156307e, this.f156308f, this.f156309g);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagItem");
        return iHash;
    }
}
