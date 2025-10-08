package com.tencent.mm.storage.emotion;

import android.os.Parcel;
import android.os.Parcelable;
import gl.q2;
import ht4.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uu4.f;
import uu4.g;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/storage/emotion/EmojiIPSetInfo;", "Lgl/q2;", "Landroid/os/Parcelable;", "<init>", "()V", "uu4/g", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class EmojiIPSetInfo extends q2 implements Parcelable {

    /* renamed from: v */
    public static final g f183364v = new g(null);

    /* renamed from: w */
    public static final e0 f183365w = q2.initAutoDBInfo(EmojiIPSetInfo.class);
    public static final Parcelable.Creator<EmojiIPSetInfo> CREATOR = new f();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.q2, ht4.f0
    public e0 getDBInfo() {
        e0 info = f183365w;
        o.f(info, "info");
        return info;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.field_key);
        parcel.writeString(this.field_title);
        parcel.writeString(this.field_desc);
        parcel.writeString(this.field_iconUrl);
        parcel.writeString(this.field_panelUrl);
    }
}
