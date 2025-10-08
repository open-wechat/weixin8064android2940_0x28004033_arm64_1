package xm2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.video.LocalVideoCropInfoParcelable;
import wq4.h24;

/* loaded from: classes12.dex */
public final class ga implements Parcelable.Creator {
    public ga(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        LocalVideoCropInfoParcelable localVideoCropInfoParcelable = new LocalVideoCropInfoParcelable();
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        h24 h24Var = new h24();
        h24Var.parseFrom(bArr);
        localVideoCropInfoParcelable.f122985d = h24Var;
        return localVideoCropInfoParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocalVideoCropInfoParcelable[i16];
    }
}
