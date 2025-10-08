package xw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d implements Parcelable.Creator {
    public d(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        long j16 = parcel.readLong();
        String string = parcel.readString();
        o.d(string);
        return new PlayVoiceData(j16, string, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PlayVoiceData[i16];
    }
}
