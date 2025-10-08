package fm1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f231765d;

    /* renamed from: e */
    public final /* synthetic */ int f231766e;

    /* renamed from: f */
    public final /* synthetic */ int f231767f;

    /* renamed from: g */
    public final /* synthetic */ int f231768g;

    /* renamed from: h */
    public final /* synthetic */ c0 f231769h;

    public z(c0 c0Var, String str, int i16, int i17, int i18) {
        this.f231769h = c0Var;
        this.f231765d = str;
        this.f231766e = i16;
        this.f231767f = i17;
        this.f231768g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f231769h;
        String str = this.f231765d;
        c0Var.c(str, this.f231766e, this.f231767f, this.f231768g);
        m2.j("MicroMsg.CardMarkCodeMgr", "run the unmark task, the card is " + str + " system.time:" + System.currentTimeMillis(), null);
    }
}
