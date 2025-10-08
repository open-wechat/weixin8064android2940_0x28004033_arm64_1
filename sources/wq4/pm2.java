package wq4;

/* loaded from: classes7.dex */
public enum pm2 implements com.tencent.mm.protobuf.h {
    GroupChat(3),
    Finder(4),
    WechatFavorite(5),
    SingleChat(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f407480d;

    pm2(int i16) {
        this.f407480d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f407480d;
    }
}
