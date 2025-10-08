package bu0;

/* loaded from: classes8.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f17911d;

    public p0(String str) {
        this.f17911d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = v0.f17959c;
        String str2 = this.f17911d;
        if (kotlin.jvm.internal.o.b(str, str2)) {
            v0.f17959c = "";
        }
        com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
        if (kotlin.jvm.internal.o.b(bVar != null ? bVar.f203049e : null, str2)) {
            v0.f17960d = null;
        }
    }
}
