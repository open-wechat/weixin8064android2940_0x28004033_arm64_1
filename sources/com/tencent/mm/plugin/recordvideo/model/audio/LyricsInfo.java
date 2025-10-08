package com.tencent.mm.plugin.recordvideo.model.audio;

import android.os.Parcel;
import android.os.Parcelable;
import ii3.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.i34;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/model/audio/LyricsInfo;", "Landroid/os/Parcelable;", "CREATOR", "ii3/t0", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LyricsInfo implements Parcelable {
    public static final t0 CREATOR = new t0(null);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f146515d;

    public LyricsInfo(List lyricDatas) {
        o.g(lyricDatas, "lyricDatas");
        this.f146515d = new ArrayList();
        Iterator it = lyricDatas.iterator();
        while (it.hasNext()) {
            this.f146515d.add(((i34) it.next()).toByteArray());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        ArrayList<byte[]> arrayList = this.f146515d;
        parcel.writeInt(arrayList.size());
        for (byte[] bArr : arrayList) {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }
}
