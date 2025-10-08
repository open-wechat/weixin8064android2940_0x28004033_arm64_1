package w04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final x04.d f388254a;

    /* renamed from: b, reason: collision with root package name */
    public final SnsPublishLivePhotoItem f388255b;

    public a(x04.d chainJob, SnsPublishLivePhotoItem mediaItem) {
        o.g(chainJob, "chainJob");
        o.g(mediaItem, "mediaItem");
        this.f388254a = chainJob;
        this.f388255b = mediaItem;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("cancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        x04.c cVar = (x04.c) this.f388254a;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("cancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        cVar.f419325b = true;
        SnsMethodCalculate.markEndTimeMs("cancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        SnsMethodCalculate.markEndTimeMs("cancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
    }

    public final SnsPublishLivePhotoItem b() {
        SnsMethodCalculate.markStartTimeMs("getMediaItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        SnsMethodCalculate.markEndTimeMs("getMediaItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        return this.f388255b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
            return false;
        }
        a aVar = (a) obj;
        if (!o.b(this.f388254a, aVar.f388254a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
            return false;
        }
        boolean zB = o.b(this.f388255b, aVar.f388255b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        int iHashCode = (this.f388254a.hashCode() * 31) + this.f388255b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        String str = "SnsPublishLivePhotoJob(chainJob=" + this.f388254a + ", mediaItem=" + this.f388255b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
        return str;
    }
}
