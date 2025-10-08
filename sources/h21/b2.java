package h21;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;

/* loaded from: classes3.dex */
public final class b2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        q0 q0VarValueOf;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        boolean z16 = parcel.readInt() > 0;
        int i16 = parcel.readInt();
        String string = parcel.readString();
        kotlin.jvm.internal.o.d(string);
        z1 z1VarValueOf = z1.valueOf(string);
        boolean z17 = parcel.readByte() != 0;
        Parcelable parcelable = parcel.readParcelable(HalfScreenConfig.BackgroundShapeConfig.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable);
        HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = (HalfScreenConfig.BackgroundShapeConfig) parcelable;
        boolean z18 = parcel.readByte() != 0;
        Parcelable parcelable2 = parcel.readParcelable(HalfScreenConfig.CloseWhenClickEmptyAreaConfig.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable2);
        HalfScreenConfig.CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = (HalfScreenConfig.CloseWhenClickEmptyAreaConfig) parcelable2;
        String string2 = parcel.readString();
        kotlin.jvm.internal.o.d(string2);
        a2 a2VarValueOf = a2.valueOf(string2);
        boolean z19 = parcel.readByte() != 0;
        boolean z26 = parcel.readByte() != 0;
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = (WeAppHalfScreenStatusChangeListener) parcel.readParcelable(WeAppHalfScreenStatusChangeListener.class.getClassLoader());
        String string3 = parcel.readString();
        kotlin.jvm.internal.o.d(string3);
        f2 f2VarValueOf = f2.valueOf(string3);
        boolean z27 = parcel.readByte() != 0;
        boolean z28 = parcel.readByte() != 0;
        String string4 = parcel.readString();
        if (TextUtils.isEmpty(string4)) {
            q0VarValueOf = q0.f258333d;
        } else {
            kotlin.jvm.internal.o.d(string4);
            q0VarValueOf = q0.valueOf(string4);
        }
        q0 q0Var = q0VarValueOf;
        boolean z29 = parcel.readByte() != 0;
        int i17 = parcel.readInt();
        Parcelable parcelable3 = parcel.readParcelable(HalfScreenConfig.ShareActionConfig.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable3);
        HalfScreenConfig.ShareActionConfig shareActionConfig = (HalfScreenConfig.ShareActionConfig) parcelable3;
        int i18 = parcel.readInt();
        int i19 = parcel.readInt();
        int i26 = parcel.readInt();
        boolean z36 = parcel.readByte() != 0;
        boolean z37 = parcel.readByte() != 0;
        boolean z38 = parcel.readByte() != 0;
        String string5 = parcel.readString();
        kotlin.jvm.internal.o.d(string5);
        e2 e2VarValueOf = e2.valueOf(string5);
        boolean z39 = parcel.readByte() != 0;
        Parcelable parcelable4 = parcel.readParcelable(HalfScreenConfig.CustomSubjectInfo.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable4);
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = (HalfScreenConfig.CustomSubjectInfo) parcelable4;
        int i27 = parcel.readInt();
        boolean z46 = parcel.readByte() != 0;
        String string6 = parcel.readString();
        kotlin.jvm.internal.o.d(string6);
        boolean z47 = parcel.readByte() != 0;
        int i28 = parcel.readInt();
        boolean z48 = parcel.readByte() != 0;
        boolean z49 = parcel.readByte() != 0;
        boolean z56 = parcel.readByte() != 0;
        boolean z57 = parcel.readByte() != 0;
        String string7 = parcel.readString();
        kotlin.jvm.internal.o.d(string7);
        c2 c2VarValueOf = c2.valueOf(string7);
        String string8 = parcel.readString();
        kotlin.jvm.internal.o.d(string8);
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener = (WeAppHalfScreenHeaderTipsListener) parcel.readParcelable(WeAppHalfScreenHeaderTipsListener.class.getClassLoader());
        boolean z58 = parcel.readByte() != 0;
        String string9 = parcel.readString();
        kotlin.jvm.internal.o.d(string9);
        String string10 = parcel.readString();
        kotlin.jvm.internal.o.d(string10);
        return new HalfScreenConfig(z16, i16, z1VarValueOf, z17, backgroundShapeConfig, z18, closeWhenClickEmptyAreaConfig, a2VarValueOf, z19, z26, weAppHalfScreenStatusChangeListener, f2VarValueOf, z27, z28, q0Var, z29, i17, shareActionConfig, i18, i19, i26, z36, z37, z38, e2VarValueOf, z39, customSubjectInfo, i27, z46, string6, z47, i28, z48, z49, z56, z57, c2VarValueOf, string8, weAppHalfScreenHeaderTipsListener, z58, string9, string10, parcel.readByte() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HalfScreenConfig[i16];
    }
}
