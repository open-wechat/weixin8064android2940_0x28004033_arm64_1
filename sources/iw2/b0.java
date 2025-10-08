package iw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamelife.conversation.GameLifeOutputDataWrapper;

/* loaded from: classes6.dex */
public final class b0 implements Parcelable.Creator {
    public b0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new GameLifeOutputDataWrapper(parcel.readString(), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLifeOutputDataWrapper[i16];
    }
}
