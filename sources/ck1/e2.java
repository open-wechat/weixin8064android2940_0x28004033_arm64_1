package ck1;

/* loaded from: classes12.dex */
public class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d2 f24460d;

    public e2(f2 f2Var, d2 d2Var) {
        this.f24460d = d2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.SearchOrRecommendBizUI", "Has got recommend groups, so notifyDataSetChanged.", null);
        this.f24460d.notifyDataSetChanged();
    }
}
