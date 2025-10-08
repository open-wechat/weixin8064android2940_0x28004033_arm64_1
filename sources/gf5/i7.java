package gf5;

/* loaded from: classes4.dex */
public enum i7 implements com.tencent.mm.protobuf.h {
    EmoticonTabItemType_Unknown(0),
    EmoticonTabItemType_QQEmoji(1),
    EmoticonTabItemType_Emoticon(2),
    EmoticonTabItemType_Store(3),
    EmoticonTabItemType_Search(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f240907d;

    i7(int i16) {
        this.f240907d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f240907d;
    }
}
