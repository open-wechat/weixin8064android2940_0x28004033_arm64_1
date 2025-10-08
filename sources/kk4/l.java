package kk4;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f291067d;

    /* renamed from: e */
    public final /* synthetic */ int f291068e;

    /* renamed from: f */
    public final /* synthetic */ n f291069f;

    public l(n nVar, String str, int i16) {
        this.f291069f = nVar;
        this.f291067d = str;
        this.f291068e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f291069f;
        String str = this.f291067d;
        if (str != null) {
            nVar.f291074e.f291080b.setMMTitle(str);
        }
        nVar.f291074e.f291080b.setMMTitleColor(this.f291068e);
    }
}
