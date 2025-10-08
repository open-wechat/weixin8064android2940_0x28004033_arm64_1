package d80;

/* loaded from: classes10.dex */
public final class c2 implements androidx.activity.result.b {

    /* renamed from: a */
    public final /* synthetic */ String f208844a;

    /* renamed from: b */
    public final /* synthetic */ d2 f208845b;

    /* renamed from: c */
    public final /* synthetic */ androidx.activity.result.b f208846c;

    public c2(String str, d2 d2Var, androidx.activity.result.b bVar) {
        this.f208844a = str;
        this.f208845b = d2Var;
        this.f208846c = bVar;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        StringBuilder sb6 = new StringBuilder("restoreCallback callback key:");
        String str = this.f208844a;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaOptService", sb6.toString(), null);
        this.f208845b.f208850d.remove(str);
        this.f208846c.a((e80.g1) obj);
    }
}
