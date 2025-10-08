package sf2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: i */
    public static final s0 f355615i = new q0();

    /* renamed from: j */
    public static final s0 f355616j = new p0();

    /* renamed from: a */
    public final String f355617a;

    /* renamed from: b */
    public final r0 f355618b;

    /* renamed from: c */
    public int f355619c;

    /* renamed from: d */
    public int f355620d;

    /* renamed from: e */
    public long f355621e;

    /* renamed from: f */
    public int f355622f;

    /* renamed from: g */
    public androidx.recyclerview.widget.t2 f355623g;

    /* renamed from: h */
    public di5.p f355624h;

    public u0(String tag, r0 config) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(config, "config");
        this.f355617a = tag;
        this.f355618b = config;
        this.f355622f = -1;
    }

    public final void a(RecyclerView recyclerView, boolean z16, s0 s0Var) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        androidx.recyclerview.widget.t2 t0Var = this.f355623g;
        if (t0Var == null) {
            t0Var = new t0(this, s0Var);
        }
        this.f355623g = t0Var;
        recyclerView.U0(t0Var);
        recyclerView.f(t0Var);
        if (z16) {
            this.f355619c = 0;
            this.f355620d = 0;
            this.f355621e = 0L;
        }
    }

    public final void b(String str) {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastScrollHelper_" + this.f355617a, str, null);
        }
    }
}
