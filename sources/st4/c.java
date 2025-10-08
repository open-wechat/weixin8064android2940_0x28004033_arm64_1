package st4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        o.g(source, "source");
        return new SimilarEmojiQueryModel(String.valueOf(source.readString()), String.valueOf(source.readString()), String.valueOf(source.readString()), source.readLong(), source.readInt(), String.valueOf(source.readString()), null, null, true, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SimilarEmojiQueryModel[i16];
    }
}
