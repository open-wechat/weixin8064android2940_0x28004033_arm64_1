package pu4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sticker.loader.StickerLoadInfo;

/* loaded from: classes10.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        StickerLoadInfo stickerLoadInfo = new StickerLoadInfo(parcel.readInt());
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        stickerLoadInfo.f183206e = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        stickerLoadInfo.f183207f = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        stickerLoadInfo.f183208g = string3;
        stickerLoadInfo.f183209h = parcel.readInt();
        String string4 = parcel.readString();
        stickerLoadInfo.f183210i = string4 != null ? string4 : "";
        stickerLoadInfo.f183211m = parcel.readInt();
        return stickerLoadInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new StickerLoadInfo[i16];
    }
}
