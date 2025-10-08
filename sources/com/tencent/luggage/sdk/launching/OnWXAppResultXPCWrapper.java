package com.tencent.luggage.sdk.launching;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;

@Deprecated
/* loaded from: classes8.dex */
public final class OnWXAppResultXPCWrapper<R extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<OnWXAppResultXPCWrapper> CREATOR = new n();

    /* renamed from: d, reason: collision with root package name */
    public final h f29122d = new m(this);

    /* renamed from: e, reason: collision with root package name */
    public final ResultReceiver f29123e;

    /* renamed from: com.tencent.luggage.sdk.launching.OnWXAppResultXPCWrapper$1, reason: invalid class name */
    class AnonymousClass1 extends ResultReceiver {
        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i16, Bundle bundle) {
            bundle.getClass();
            bundle.setClassLoader(SafeParcelableWrapper.class.getClassLoader());
            try {
                try {
                    Parcelable parcelable = ((SafeParcelableWrapper) bundle.getParcelable("parcel")).f29124d;
                    throw null;
                } catch (NullPointerException e16) {
                    e = e16;
                    m2.e("Luggage.WxaSDK.OnWXAppResultXPCWrapper", "onReceiveResult, e = %s", e);
                    throw null;
                }
            } catch (ClassCastException e17) {
                e = e17;
                m2.e("Luggage.WxaSDK.OnWXAppResultXPCWrapper", "onReceiveResult, e = %s", e);
                throw null;
            }
        }
    }

    public OnWXAppResultXPCWrapper(Parcel parcel, AnonymousClass1 anonymousClass1) {
        this.f29123e = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        this.f29123e.writeToParcel(parcel, i16);
    }

    public static final class SafeParcelableWrapper implements Parcelable {
        public static final Parcelable.Creator<SafeParcelableWrapper> CREATOR = new o();

        /* renamed from: d, reason: collision with root package name */
        public final Parcelable f29124d;

        public SafeParcelableWrapper(Parcelable parcelable) {
            this.f29124d = parcelable;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            Parcelable parcelable = this.f29124d;
            if (parcelable == null) {
                parcel.writeString(null);
            } else {
                parcel.writeString(parcelable.getClass().getName());
                parcel.writeParcelable(parcelable, i16);
            }
        }

        public SafeParcelableWrapper(Parcel parcel) {
            String string = parcel.readString();
            if (TextUtils.isEmpty(string)) {
                this.f29124d = null;
                return;
            }
            try {
                this.f29124d = parcel.readParcelable(Class.forName(string).getClassLoader());
            } catch (ClassNotFoundException unused) {
                m2.e("Luggage.WxaSDK.OnWXAppResultXPCWrapper", "ClassNotFoundException with %s", string);
            }
        }
    }
}
