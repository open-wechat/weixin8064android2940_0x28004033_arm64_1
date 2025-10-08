package jq;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.emoji.sync.EmojiSyncLoaderIPC$EmojiSyncData;

/* loaded from: classes10.dex */
public final class m0 implements Parcelable.Creator {
    public m0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        EmojiSyncLoaderIPC$EmojiSyncData emojiSyncLoaderIPC$EmojiSyncData = new EmojiSyncLoaderIPC$EmojiSyncData();
        emojiSyncLoaderIPC$EmojiSyncData.f61820d = parcel.readInt();
        emojiSyncLoaderIPC$EmojiSyncData.f61821e = parcel.readInt();
        emojiSyncLoaderIPC$EmojiSyncData.f61822f = parcel.readInt();
        emojiSyncLoaderIPC$EmojiSyncData.f61823g = parcel.readInt();
        emojiSyncLoaderIPC$EmojiSyncData.f61824h = parcel.readByte() != 0;
        return emojiSyncLoaderIPC$EmojiSyncData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EmojiSyncLoaderIPC$EmojiSyncData[i16];
    }
}
