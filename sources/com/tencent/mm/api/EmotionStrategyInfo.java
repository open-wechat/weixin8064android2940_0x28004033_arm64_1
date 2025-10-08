package com.tencent.mm.api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vj.f0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/api/EmotionStrategyInfo;", "Landroid/os/Parcelable;", "emojisdk-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class EmotionStrategyInfo implements Parcelable {
    public static final Parcelable.Creator<EmotionStrategyInfo> CREATOR = new f0();

    /* renamed from: d */
    public final String f50553d;

    /* renamed from: e */
    public final String f50554e;

    public EmotionStrategyInfo(String md52, String queryWording) {
        o.g(md52, "md5");
        o.g(queryWording, "queryWording");
        this.f50553d = md52;
        this.f50554e = queryWording;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmotionStrategyInfo)) {
            return false;
        }
        EmotionStrategyInfo emotionStrategyInfo = (EmotionStrategyInfo) obj;
        return o.b(this.f50553d, emotionStrategyInfo.f50553d) && o.b(this.f50554e, emotionStrategyInfo.f50554e);
    }

    public int hashCode() {
        return (this.f50553d.hashCode() * 31) + this.f50554e.hashCode();
    }

    public String toString() {
        return "EmotionStrategyInfo(md5=" + this.f50553d + ", queryWording=" + this.f50554e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f50553d);
        out.writeString(this.f50554e);
    }
}
