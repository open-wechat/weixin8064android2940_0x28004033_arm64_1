package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f313457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313458e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f313459f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f313460g;

    public i0(j0 j0Var, int i16, String str, Map map) {
        this.f313460g = j0Var;
        this.f313457d = i16;
        this.f313458e = str;
        this.f313459f = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313460g.f313464a.f313466d.f313493i.error(String.valueOf(this.f313457d), this.f313458e, this.f313459f);
    }
}
