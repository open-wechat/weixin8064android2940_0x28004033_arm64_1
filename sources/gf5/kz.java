package gf5;

/* loaded from: classes9.dex */
public enum kz implements com.tencent.mm.protobuf.h {
    MMLISTEN_ITEM_TYPE_MUSIC(1),
    /* JADX INFO: Fake field, exist only in values array */
    MMLISTEN_ITEM_TYPE_MV(1),
    MMLISTEN_ITEM_TYPE_ARTICLE(2),
    MMLISTEN_ITEM_TYPE_ARTICLE_AUDIO(3),
    MMLISTEN_ITEM_TYPE_FINDER(4),
    MMLISTEN_ITEM_TYPE_LIVE(5),
    MMLISTEN_ITEM_TYPE_BROADCAST(6),
    MMLISTEN_ITEM_TYPE_MV_V2(7),
    MMLISTEN_ITEM_TYPE_MV_BIZ(8),
    MMLISTEN_ITEM_TYPE_CHAT_TTS(9),
    MMLISTEN_ITEM_TYPE_CHATROOM_TTS(10),
    MMLISTEN_ITEM_TYPE_LOCAL_FILE(100),
    MMLISTEN_ITEM_TYPE_LOCAL_WEAPP(101),
    MMLISTEN_ITEM_TYPE_LOCAL_MUSIC_FILE(102),
    MMLISTEN_ITEM_TYPE_LOCAL_MUSIC_WEAPP(103);


    /* renamed from: d, reason: collision with root package name */
    public final int f241795d;

    kz(int i16) {
        this.f241795d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241795d;
    }
}
