package ux;

/* loaded from: classes4.dex */
public final class w implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f376666a;

    public w(String str) {
        this.f376666a = str;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        String str = this.f376666a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "downloadEcsGiftImage success:" + str, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "downloadEcsGiftImage failed:" + str, null);
        }
    }
}
