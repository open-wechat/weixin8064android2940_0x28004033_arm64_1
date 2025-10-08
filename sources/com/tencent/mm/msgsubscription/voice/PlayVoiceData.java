package com.tencent.mm.msgsubscription.voice;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xw0.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/msgsubscription/voice/PlayVoiceData;", "Landroid/os/Parcelable;", "CREATOR", "xw0/d", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class PlayVoiceData implements Parcelable {
    public static final d CREATOR = new d(null);

    /* renamed from: d */
    public final long f67768d;

    /* renamed from: e */
    public final String f67769e;

    /* renamed from: f */
    public final int f67770f;

    public PlayVoiceData(long j16, String url, int i16) {
        o.g(url, "url");
        this.f67768d = j16;
        this.f67769e = url;
        this.f67770f = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayVoiceData)) {
            return false;
        }
        PlayVoiceData playVoiceData = (PlayVoiceData) obj;
        return this.f67768d == playVoiceData.f67768d && o.b(this.f67769e, playVoiceData.f67769e) && this.f67770f == playVoiceData.f67770f;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f67768d) * 31) + this.f67769e.hashCode()) * 31) + Integer.hashCode(this.f67770f);
    }

    public String toString() {
        return "PlayVoiceData(id=" + this.f67768d + ", url=" + this.f67769e + ", action=" + this.f67770f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeLong(this.f67768d);
        parcel.writeString(this.f67769e);
        parcel.writeInt(this.f67770f);
    }
}
