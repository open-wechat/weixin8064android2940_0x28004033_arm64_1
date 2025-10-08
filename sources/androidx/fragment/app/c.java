package androidx.fragment.app;

import java.util.List;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f6940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f6941e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f6942f;

    public c(p pVar, List list, m3 m3Var) {
        this.f6942f = pVar;
        this.f6940d = list;
        this.f6941e = m3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f6940d;
        m3 m3Var = this.f6941e;
        if (list.contains(m3Var)) {
            list.remove(m3Var);
            this.f6942f.getClass();
            m3Var.f7075a.a(m3Var.f7077c.mView);
        }
    }
}
