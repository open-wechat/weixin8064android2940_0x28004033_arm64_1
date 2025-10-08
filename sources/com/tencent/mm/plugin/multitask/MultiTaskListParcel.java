package com.tencent.mm.plugin.multitask;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/multitask/MultiTaskListParcel;", "Landroid/os/Parcelable;", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class MultiTaskListParcel implements Parcelable {
    public static final Parcelable.Creator<MultiTaskListParcel> CREATOR = new t0();

    /* renamed from: d, reason: collision with root package name */
    public final List f141593d;

    public MultiTaskListParcel(List list) {
        this.f141593d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeTypedList(this.f141593d);
    }

    public MultiTaskListParcel(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        this.f141593d = in6.createTypedArrayList(MultiTaskInfo.CREATOR);
    }
}
