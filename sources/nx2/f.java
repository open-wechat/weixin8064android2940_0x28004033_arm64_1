package nx2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.handoff.model.HandOffFinderFeed;

/* loaded from: classes6.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new HandOffFinderFeed(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HandOffFinderFeed[i16];
    }
}
