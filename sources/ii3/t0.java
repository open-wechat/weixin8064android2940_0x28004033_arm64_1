package ii3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t0 implements Parcelable.Creator {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        LyricsInfo lyricsInfo = new LyricsInfo(new ArrayList());
        int i16 = parcel.readInt();
        for (int i17 = 0; i17 < i16; i17++) {
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            lyricsInfo.f146515d.add(bArr);
        }
        return lyricsInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LyricsInfo[i16];
    }
}
