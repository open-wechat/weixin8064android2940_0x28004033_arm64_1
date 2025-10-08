package aw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelvideo.APIVideoTransPara;

/* loaded from: classes10.dex */
public final class a implements Parcelable.Creator {
    public a(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new APIVideoTransPara(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new APIVideoTransPara[i16];
    }
}
