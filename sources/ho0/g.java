package ho0;

import java.util.List;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f263528d;

    /* renamed from: e */
    public final /* synthetic */ String f263529e;

    /* renamed from: f */
    public final /* synthetic */ List f263530f;

    /* renamed from: g */
    public final /* synthetic */ boolean f263531g;

    /* renamed from: h */
    public final /* synthetic */ boolean f263532h;

    public g(h hVar, String str, List list, boolean z16, boolean z17) {
        this.f263528d = hVar;
        this.f263529e = str;
        this.f263530f = list;
        this.f263531g = z16;
        this.f263532h = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f263528d.c(this.f263529e, this.f263530f, this.f263531g, this.f263532h);
    }
}
