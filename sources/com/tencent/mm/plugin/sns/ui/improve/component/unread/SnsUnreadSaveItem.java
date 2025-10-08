package com.tencent.mm.plugin.sns.ui.improve.component.unread;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ez3.t;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/component/unread/SnsUnreadSaveItem;", "Landroid/os/Parcelable;", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class SnsUnreadSaveItem implements Parcelable {
    public static final Parcelable.Creator<SnsUnreadSaveItem> CREATOR = new t();

    /* renamed from: d */
    public final String f159123d;

    /* renamed from: e */
    public final boolean f159124e;

    /* renamed from: f */
    public final boolean f159125f;

    public SnsUnreadSaveItem(String feedId, boolean z16, boolean z17) {
        o.g(feedId, "feedId");
        this.f159123d = feedId;
        this.f159124e = z16;
        this.f159125f = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        SnsMethodCalculate.markStartTimeMs("describeContents", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        SnsMethodCalculate.markEndTimeMs("describeContents", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        return 0;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
            return true;
        }
        if (!(obj instanceof SnsUnreadSaveItem)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
            return false;
        }
        SnsUnreadSaveItem snsUnreadSaveItem = (SnsUnreadSaveItem) obj;
        if (!o.b(this.f159123d, snsUnreadSaveItem.f159123d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
            return false;
        }
        if (this.f159124e != snsUnreadSaveItem.f159124e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
            return false;
        }
        boolean z16 = this.f159125f;
        boolean z17 = snsUnreadSaveItem.f159125f;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        int iHashCode = (((this.f159123d.hashCode() * 31) + Boolean.hashCode(this.f159124e)) * 31) + Boolean.hashCode(this.f159125f);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        String str = "SnsUnreadSaveItem(feedId=" + this.f159123d + ", expose=" + this.f159124e + ", indicator=" + this.f159125f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        SnsMethodCalculate.markStartTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
        o.g(out, "out");
        out.writeString(this.f159123d);
        out.writeInt(this.f159124e ? 1 : 0);
        out.writeInt(this.f159125f ? 1 : 0);
        SnsMethodCalculate.markEndTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
    }
}
