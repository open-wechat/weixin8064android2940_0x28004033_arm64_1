package kk4;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f291054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f291055e;

    public i(q qVar, String str) {
        this.f291055e = qVar;
        this.f291054d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f291055e;
        qVar.f291081c.setVisibility(8);
        qVar.f291087i.a0(this.f291054d);
    }
}
