package av0;

import com.tencent.mm.sdk.platformtools.x;
import wu0.g;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f9506d;

    /* renamed from: e, reason: collision with root package name */
    public final g f9507e;

    /* renamed from: f, reason: collision with root package name */
    public final xu0.d f9508f;

    /* renamed from: g, reason: collision with root package name */
    public final xu0.c f9509g;

    /* renamed from: h, reason: collision with root package name */
    public final xu0.b f9510h;

    public a(String str, g gVar, vu0.b bVar, xu0.d dVar) {
        this.f9506d = str;
        wu0.d dVar2 = bVar.f386186a;
        if (gVar == null) {
            this.f9507e = dVar2.f417270e;
        } else {
            this.f9507e = gVar;
        }
        this.f9508f = dVar;
        xu0.c cVar = this.f9507e.f417330y;
        if (cVar != null) {
            this.f9509g = cVar;
        } else {
            this.f9509g = dVar2.f417273h;
        }
        this.f9510h = dVar2.f417272g;
    }

    @Override // java.lang.Runnable
    public void run() {
        xu0.c cVar = this.f9509g;
        String str = this.f9506d;
        yu0.b bVarA = cVar.a(str);
        xu0.d dVar = this.f9508f;
        g gVar = this.f9507e;
        if (bVarA == null) {
            if (dVar != null) {
                dVar.a(false, gVar.C);
                return;
            }
            return;
        }
        byte[] bArr = bVarA.f439714c;
        if (x.E(bArr, 10, 10, null) == null) {
            gVar.getClass();
        } else if (((com.tencent.mm.modelimage.loader.impr.a) this.f9510h).d(str, bArr, gVar)) {
            if (dVar != null) {
                dVar.a(true, gVar.C);
                return;
            }
            return;
        }
        if (dVar != null) {
            dVar.a(false, gVar.C);
        }
    }
}
