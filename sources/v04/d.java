package v04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f377736a;

    /* renamed from: b, reason: collision with root package name */
    public final int f377737b;

    /* renamed from: c, reason: collision with root package name */
    public final String f377738c;

    public d(String mediaKey, int i16, String errorMsg) {
        o.g(mediaKey, "mediaKey");
        o.g(errorMsg, "errorMsg");
        this.f377736a = mediaKey;
        this.f377737b = i16;
        this.f377738c = errorMsg;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        SnsMethodCalculate.markEndTimeMs("getCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        return this.f377737b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            return true;
        }
        if (!(obj instanceof d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            return false;
        }
        d dVar = (d) obj;
        if (!o.b(this.f377736a, dVar.f377736a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            return false;
        }
        if (this.f377737b != dVar.f377737b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            return false;
        }
        boolean zB = o.b(this.f377738c, dVar.f377738c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        int iHashCode = (((this.f377736a.hashCode() * 31) + Integer.hashCode(this.f377737b)) * 31) + this.f377738c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        String str = "SnsPublishLivePhotoDealResult(mediaKey=" + this.f377736a + ", code=" + this.f377737b + ", errorMsg=" + this.f377738c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        return str;
    }
}
