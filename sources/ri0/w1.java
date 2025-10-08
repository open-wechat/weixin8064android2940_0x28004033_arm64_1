package ri0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w1 {

    /* renamed from: a */
    public int f346256a;

    /* renamed from: b */
    public e f346257b;

    /* renamed from: c */
    public rm0.d f346258c;

    /* renamed from: d */
    public int f346259d;

    /* renamed from: e */
    public int f346260e;

    /* renamed from: f */
    public int f346261f;

    /* renamed from: g */
    public int f346262g;

    /* renamed from: h */
    public int f346263h;

    /* renamed from: i */
    public int f346264i;

    /* renamed from: j */
    public final e4 f346265j;

    /* renamed from: k */
    public long f346266k;

    public w1(String userId, int i16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        this.f346256a = 1;
        this.f346259d = 2;
        this.f346265j = new e4("LiveVisitorRendererCounter", (d4) new v1(this), true);
    }

    public final void a() {
        m2.j("LiveVisitorRenderer", "queue release", null);
        e eVar = this.f346257b;
        if (eVar != null) {
            eVar.n();
        }
        this.f346257b = null;
        rm0.d dVar = this.f346258c;
        if (dVar != null) {
            dVar.n();
        }
        this.f346258c = null;
        this.f346265j.d();
    }
}
