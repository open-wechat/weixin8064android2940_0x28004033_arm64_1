package gf5;

/* loaded from: classes2.dex */
public enum c1 implements com.tencent.mm.protobuf.h {
    AudioMixReqInfoAction_None(0),
    AudioMixReqInfoAction_FirstScreen(11),
    AudioMixReqInfoAction_FirstScreen_Force(12),
    AudioMixReqInfoAction_LoadMore(21),
    AudioMixReqInfoAction_PullRefresh(31),
    AudioMixReqInfoAction_RedDotPreload(41);


    /* renamed from: d, reason: collision with root package name */
    public final int f238753d;

    c1(int i16) {
        this.f238753d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238753d;
    }
}
