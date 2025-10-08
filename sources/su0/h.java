package su0;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f358993e;

    public h(g gVar, String str) {
        this.f358993e = gVar;
        this.f358992d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f358993e;
        for (Object obj : ((on0.f) gVar.f358982b).keySet().toArray()) {
            String str = (String) obj;
            if (str.startsWith(this.f358992d)) {
                ((on0.f) gVar.f358982b).remove(str);
            }
        }
    }
}
