package ho0;

import java.util.List;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f263518d;

    /* renamed from: e */
    public final /* synthetic */ String f263519e;

    /* renamed from: f */
    public final /* synthetic */ List f263520f;

    /* renamed from: g */
    public final /* synthetic */ boolean f263521g;

    public e(h hVar, String str, List list, boolean z16) {
        this.f263518d = hVar;
        this.f263519e = str;
        this.f263520f = list;
        this.f263521g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f263518d.a(this.f263519e, this.f263520f, this.f263521g);
    }
}
