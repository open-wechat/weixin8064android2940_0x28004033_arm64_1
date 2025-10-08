package h45;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f259074d;

    public e(j jVar) {
        this.f259074d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f259074d;
        String str = null;
        try {
            jVar.f259082c = ((on5.a) jVar.f259080a).d();
            on5.b bVar = jVar.f259080a;
            nn5.i iVar = jVar.f259082c;
            ((kn5.d) ((on5.a) bVar).f321155b).getClass();
            str = String.format("https://api.twitter.com/oauth/authorize?oauth_token=%s", iVar.f312929d);
        } catch (ln5.a | ln5.b unused) {
        }
        jVar.f259088i.sendMessage(jVar.f259088i.obtainMessage(1000, str));
    }
}
