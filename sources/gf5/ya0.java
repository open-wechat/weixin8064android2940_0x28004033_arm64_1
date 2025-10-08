package gf5;

/* loaded from: classes9.dex */
public enum ya0 implements com.tencent.mm.protobuf.h {
    TingAudioSessionRoute_Default(0),
    TingAudioSessionRoute_Headphones(1),
    TingAudioSessionRoute_Bluetooth(2),
    /* JADX INFO: Fake field, exist only in values array */
    TingAudioSessionRoute_CarAudio(3),
    /* JADX INFO: Fake field, exist only in values array */
    TingAudioSessionRoute_UsbAudio(4),
    /* JADX INFO: Fake field, exist only in values array */
    TingAudioSessionRoute_CarPlay(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f246355d;

    ya0(int i16) {
        this.f246355d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246355d;
    }
}
