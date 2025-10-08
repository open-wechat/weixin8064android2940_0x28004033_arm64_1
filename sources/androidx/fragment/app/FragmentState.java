package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a2();

    /* renamed from: d, reason: collision with root package name */
    public final String f6899d;

    /* renamed from: e, reason: collision with root package name */
    public final String f6900e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6901f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6902g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6903h;

    /* renamed from: i, reason: collision with root package name */
    public final String f6904i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6905m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6906n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f6907o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f6908p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f6909q;

    /* renamed from: r, reason: collision with root package name */
    public final int f6910r;

    /* renamed from: s, reason: collision with root package name */
    public Bundle f6911s;

    public FragmentState(Fragment fragment) {
        this.f6899d = fragment.getClass().getName();
        this.f6900e = fragment.mWho;
        this.f6901f = fragment.mFromLayout;
        this.f6902g = fragment.mFragmentId;
        this.f6903h = fragment.mContainerId;
        this.f6904i = fragment.mTag;
        this.f6905m = fragment.mRetainInstance;
        this.f6906n = fragment.mRemoving;
        this.f6907o = fragment.mDetached;
        this.f6908p = fragment.mArguments;
        this.f6909q = fragment.mHidden;
        this.f6910r = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append("FragmentState{");
        sb6.append(this.f6899d);
        sb6.append(" (");
        sb6.append(this.f6900e);
        sb6.append(")}:");
        if (this.f6901f) {
            sb6.append(" fromLayout");
        }
        int i16 = this.f6903h;
        if (i16 != 0) {
            sb6.append(" id=0x");
            sb6.append(Integer.toHexString(i16));
        }
        String str = this.f6904i;
        if (str != null && !str.isEmpty()) {
            sb6.append(" tag=");
            sb6.append(str);
        }
        if (this.f6905m) {
            sb6.append(" retainInstance");
        }
        if (this.f6906n) {
            sb6.append(" removing");
        }
        if (this.f6907o) {
            sb6.append(" detached");
        }
        if (this.f6909q) {
            sb6.append(" hidden");
        }
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f6899d);
        parcel.writeString(this.f6900e);
        parcel.writeInt(this.f6901f ? 1 : 0);
        parcel.writeInt(this.f6902g);
        parcel.writeInt(this.f6903h);
        parcel.writeString(this.f6904i);
        parcel.writeInt(this.f6905m ? 1 : 0);
        parcel.writeInt(this.f6906n ? 1 : 0);
        parcel.writeInt(this.f6907o ? 1 : 0);
        parcel.writeBundle(this.f6908p);
        parcel.writeInt(this.f6909q ? 1 : 0);
        parcel.writeBundle(this.f6911s);
        parcel.writeInt(this.f6910r);
    }

    public FragmentState(Parcel parcel) {
        this.f6899d = parcel.readString();
        this.f6900e = parcel.readString();
        this.f6901f = parcel.readInt() != 0;
        this.f6902g = parcel.readInt();
        this.f6903h = parcel.readInt();
        this.f6904i = parcel.readString();
        this.f6905m = parcel.readInt() != 0;
        this.f6906n = parcel.readInt() != 0;
        this.f6907o = parcel.readInt() != 0;
        this.f6908p = parcel.readBundle();
        this.f6909q = parcel.readInt() != 0;
        this.f6911s = parcel.readBundle();
        this.f6910r = parcel.readInt();
    }
}
