package com.tencent.mm.plugin.sns.ui.widget.multi_image.data;

import android.os.Parcel;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v04.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/multi_image/data/SnsPublishLivePhotoItem;", "Lcom/tencent/mm/plugin/sns/ui/widget/multi_image/data/SnsPublishBaseMultiPicItem;", "CREATOR", "v04/e", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsPublishLivePhotoItem extends SnsPublishBaseMultiPicItem {
    public static final e CREATOR = new e(null);

    /* renamed from: g, reason: collision with root package name */
    public final long f161346g;

    /* renamed from: h, reason: collision with root package name */
    public long f161347h;

    /* renamed from: i, reason: collision with root package name */
    public long f161348i;

    /* renamed from: m, reason: collision with root package name */
    public String f161349m;

    /* renamed from: n, reason: collision with root package name */
    public String f161350n;

    /* renamed from: o, reason: collision with root package name */
    public String f161351o;

    /* renamed from: p, reason: collision with root package name */
    public int f161352p;

    /* renamed from: q, reason: collision with root package name */
    public final int f161353q;

    /* renamed from: r, reason: collision with root package name */
    public int f161354r;

    /* renamed from: s, reason: collision with root package name */
    public String f161355s;

    /* renamed from: t, reason: collision with root package name */
    public final String f161356t;

    public SnsPublishLivePhotoItem(String str, int i16, int i17, long j16, long j17, long j18, String str2, String str3, String str4, int i18, int i19, int i26, String str5, String str6) {
        super(str, i16, i17);
        this.f161346g = j16;
        this.f161347h = j17;
        this.f161348i = j18;
        this.f161349m = str2;
        this.f161350n = str3;
        this.f161351o = str4;
        this.f161352p = i18;
        this.f161353q = i19;
        this.f161354r = i26;
        this.f161355s = str5;
        this.f161356t = str6;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getPicType", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        SnsMethodCalculate.markEndTimeMs("getPicType", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return 6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        SnsMethodCalculate.markStartTimeMs("describeContents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        SnsMethodCalculate.markEndTimeMs("describeContents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return 0;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isLivePhoto", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        boolean z16 = this.f161354r == 0;
        SnsMethodCalculate.markEndTimeMs("isLivePhoto", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return z16;
    }

    public final long f() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return this.f161346g;
    }

    public final String g() {
        SnsMethodCalculate.markStartTimeMs("getMediaUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        SnsMethodCalculate.markEndTimeMs("getMediaUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return this.f161356t;
    }

    public final String h() {
        SnsMethodCalculate.markStartTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        String str = this.f161349m;
        SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return str;
    }

    public final boolean i() {
        SnsMethodCalculate.markStartTimeMs("isParseFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        boolean z16 = this.f161352p == 1 && w6.k(this.f161349m);
        SnsMethodCalculate.markEndTimeMs("isParseFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        return z16;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        SnsMethodCalculate.markStartTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        o.g(parcel, "parcel");
        parcel.writeString(b());
        parcel.writeInt(c());
        parcel.writeInt(a());
        parcel.writeLong(this.f161346g);
        parcel.writeLong(this.f161347h);
        parcel.writeLong(this.f161348i);
        parcel.writeString(this.f161349m);
        parcel.writeString(this.f161350n);
        parcel.writeString(this.f161351o);
        parcel.writeInt(this.f161352p);
        parcel.writeInt(this.f161353q);
        parcel.writeInt(this.f161354r);
        parcel.writeString(this.f161355s);
        parcel.writeString(this.f161356t);
        SnsMethodCalculate.markEndTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
    }
}
