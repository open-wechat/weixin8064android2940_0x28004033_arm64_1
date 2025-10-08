package gf5;

/* loaded from: classes2.dex */
public enum lc0 implements com.tencent.mm.protobuf.h {
    TingPresetListLoadModeDefault(0),
    TingPresetListLoadModeKeepPreset(1),
    TingPresetListLoadModeKeepList(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f241966d;

    lc0(int i16) {
        this.f241966d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241966d;
    }
}
