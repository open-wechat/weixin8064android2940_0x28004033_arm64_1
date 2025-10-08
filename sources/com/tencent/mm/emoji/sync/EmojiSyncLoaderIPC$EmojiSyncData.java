package com.tencent.mm.emoji.sync;

import android.os.Parcel;
import android.os.Parcelable;
import jq.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/emoji/sync/EmojiSyncLoaderIPC$EmojiSyncData", "Landroid/os/Parcelable;", "CREATOR", "jq/m0", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiSyncLoaderIPC$EmojiSyncData implements Parcelable {
    public static final m0 CREATOR = new m0(null);

    /* renamed from: d */
    public int f61820d;

    /* renamed from: e */
    public int f61821e;

    /* renamed from: f */
    public int f61822f;

    /* renamed from: g */
    public int f61823g;

    /* renamed from: h */
    public boolean f61824h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f61820d);
        parcel.writeInt(this.f61821e);
        parcel.writeInt(this.f61822f);
        parcel.writeInt(this.f61823g);
        parcel.writeByte(this.f61824h ? (byte) 1 : (byte) 0);
    }
}
