package pv;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f330857d;

    public e(String str) {
        this.f330857d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBizConversationPlugin", "unSubscribeContact: " + this.f330857d, null);
    }
}
