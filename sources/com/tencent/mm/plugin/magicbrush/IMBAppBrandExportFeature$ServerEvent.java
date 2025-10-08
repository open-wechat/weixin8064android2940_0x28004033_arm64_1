package com.tencent.mm.plugin.magicbrush;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0003\u0082\u0001\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"com/tencent/mm/plugin/magicbrush/IMBAppBrandExportFeature$ServerEvent", "Landroid/os/Parcelable;", ExifInterface.GPS_DIRECTION_TRUE, "CleanUpPkgImplsEvent", "Lcom/tencent/mm/plugin/magicbrush/IMBAppBrandExportFeature$ServerEvent$CleanUpPkgImplsEvent;", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class IMBAppBrandExportFeature$ServerEvent<T extends Parcelable> implements Parcelable {

    /* renamed from: d */
    public final Parcelable f139118d;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/IMBAppBrandExportFeature$ServerEvent$CleanUpPkgImplsEvent;", "Lcom/tencent/mm/plugin/magicbrush/IMBAppBrandExportFeature$ServerEvent;", "Landroid/os/Parcelable;", "mb-api_release"}, k = 1, mv = {1, 9, 0})
    public static final class CleanUpPkgImplsEvent extends IMBAppBrandExportFeature$ServerEvent<Parcelable> {
        public static final Parcelable.Creator<CleanUpPkgImplsEvent> CREATOR = new q3();

        public CleanUpPkgImplsEvent() {
            super(null, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            kotlin.jvm.internal.o.g(out, "out");
            out.writeInt(1);
        }
    }

    public IMBAppBrandExportFeature$ServerEvent(Parcelable parcelable, kotlin.jvm.internal.i iVar) {
        this.f139118d = parcelable;
    }
}
