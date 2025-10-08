package g94;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f236866d;

    public a(e eVar) {
        this.f236866d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "check short link timeout", null);
        e eVar = this.f236866d;
        eVar.f236876n.set(true);
        eVar.c();
        eVar.b(false, null);
    }
}
