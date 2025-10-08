package gf5;

/* loaded from: classes4.dex */
public enum x6 implements com.tencent.mm.protobuf.h {
    EmoticonBoardPageType_QQEmoji(0),
    EmoticonBoardPageType_Emoticon(1),
    EmoticonBoardPageType_Recommend(2),
    EmoticonBoardPageType_CameraEntry(3),
    EmoticonBoardPageType_SystemEmoji(4),
    EmoticonBoardPageType_EmoticonIPSet(5),
    EmoticonBoardPageType_EmoticonIPTip(6);


    /* renamed from: d, reason: collision with root package name */
    public final int f246032d;

    x6(int i16) {
        this.f246032d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246032d;
    }
}
