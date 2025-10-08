package nx2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.handoff.model.HandOffFile;

/* loaded from: classes6.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new HandOffFile(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HandOffFile[i16];
    }
}
