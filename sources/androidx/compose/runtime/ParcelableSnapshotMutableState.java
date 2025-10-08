package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import j1.b4;
import j1.g5;
import j1.p4;
import j1.q4;
import j1.v2;
import j1.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableState;", ExifInterface.GPS_DIRECTION_TRUE, "Lj1/p4;", "Landroid/os/Parcelable;", "runtime_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes12.dex */
public final class ParcelableSnapshotMutableState<T> extends p4 implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new y2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParcelableSnapshotMutableState(Object obj, q4 policy) {
        super(obj, policy);
        o.g(policy, "policy");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int i17;
        o.g(parcel, "parcel");
        parcel.writeValue(getValue());
        v2 v2Var = v2.f275822a;
        q4 q4Var = this.f275765d;
        if (o.b(q4Var, v2Var)) {
            i17 = 0;
        } else if (o.b(q4Var, g5.f275617a)) {
            i17 = 1;
        } else {
            if (!o.b(q4Var, b4.f275564a)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i17 = 2;
        }
        parcel.writeInt(i17);
    }
}
