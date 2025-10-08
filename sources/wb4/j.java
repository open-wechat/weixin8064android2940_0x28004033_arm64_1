package wb4;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.UUID;
import kj3.p;
import kj3.y;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import mu0.r;
import oh5.n;
import rg0.j1;
import tb4.a0;
import tb4.b0;
import tb4.c0;
import ui3.z;

/* loaded from: classes12.dex */
public final class j extends ki3.a implements b0, a0, u0 {

    /* renamed from: s, reason: collision with root package name */
    public static int f390398s;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f390399f;

    /* renamed from: g, reason: collision with root package name */
    public long f390400g;

    /* renamed from: h, reason: collision with root package name */
    public int f390401h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f390402i;

    /* renamed from: m, reason: collision with root package name */
    public p f390403m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f390404n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f390405o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f390406p;

    /* renamed from: q, reason: collision with root package name */
    public final m f390407q;

    /* renamed from: r, reason: collision with root package name */
    public final VideoTransPara f390408r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ViewGroup parent, z status) {
        super(status, null);
        o.g(parent, "parent");
        o.g(status, "status");
        this.f390399f = parent;
        this.f390401h = -1;
        this.f390404n = oh5.h.a(new h(this));
        oh5.h.a(new i(this));
        oh5.g gVarA = oh5.h.a(new f(this));
        this.f390405o = oh5.h.a(new g(this));
        this.f390406p = new c(this);
        LayoutInflater.from(parent.getContext()).inflate(R.layout.a5u, parent, true);
        parent.setOnClickListener(new a(this));
        ((TextView) ((n) gVarA).getValue()).setOnClickListener(new b(this));
        j1.n().f345592b.a(5207, this);
        this.f390407q = new m();
        this.f390408r = r.Ka().Ma();
    }

    public final void A() {
        ((ViewGroup) ((n) this.f390404n).getValue()).setVisibility(4);
        ((ViewGroup) ((n) this.f390405o).getValue()).setVisibility(0);
        this.f390399f.postDelayed(this.f390406p, 2000L);
        mb4.a.f303760a.b(112L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(kj3.a data) {
        o.g(data, "data");
        String strValueOf = data instanceof kj3.a0 ? String.valueOf(((kj3.a0) data).f290591g) : data instanceof y ? ((y) data).f290694i : "";
        this.f390403m = data instanceof p ? (p) data : null;
        this.f390402i = true;
        ((ViewGroup) ((n) this.f390404n).getValue()).setVisibility(0);
        ((ViewGroup) ((n) this.f390405o).getValue()).setVisibility(4);
        this.f390399f.setVisibility(0);
        k kVar = new k(((k00.f) ((l00.e) n0.c(l00.e.class))).Ca(), strValueOf);
        int i16 = f390398s;
        f390398s = i16 + 1;
        this.f390401h = i16;
        kVar.f390412g = i16;
        j1.n().f345592b.g(kVar);
        mb4.a.f303760a.b(110L);
    }

    @Override // tb4.a0
    public void c(long j16) {
    }

    @Override // tb4.b0
    public void d(h1 h1Var, long j16, boolean z16) {
        this.f390400g = h1Var != null ? h1Var.g() : 0L;
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof k) {
            k kVar = (k) n1Var;
            if (kVar.f390412g == this.f390401h) {
                this.f390402i = false;
                ((ViewGroup) ((n) this.f390404n).getValue()).setVisibility(4);
                String str2 = kVar.f390409d;
                if (i16 != 0 || i17 != 0) {
                    m2.e("MicroMsg.EditorReadPlugin", "tts error, input text:" + str2 + ", errType:" + i16 + ", errCode:" + i17, null);
                    A();
                    return;
                }
                String str3 = com.tencent.mm.plugin.sight.base.c.b() + '/' + UUID.randomUUID();
                String str4 = str3 + ".tts";
                StringBuilder sb6 = new StringBuilder("tts success, input text:");
                sb6.append(str2);
                sb6.append(", speech size:");
                byte[] bArr = kVar.f390413h;
                sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
                sb6.append(", speech duration:");
                sb6.append(kVar.f390414i);
                sb6.append(", path:");
                sb6.append(str3);
                m2.j("MicroMsg.EditorReadPlugin", sb6.toString(), null);
                w6.S(str3, kVar.f390413h);
                h2 h2Var = h2.f293122d;
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new e(this, str4, n1Var, str3, null), 2, null);
            }
        }
    }

    @Override // ki3.r2
    public void release() {
        j1.n().f345592b.s(5207, this);
    }

    public final void z() {
        ((ViewGroup) ((n) this.f390405o).getValue()).setVisibility(4);
        ViewGroup viewGroup = this.f390399f;
        viewGroup.getHandler().removeCallbacks(this.f390406p);
        viewGroup.setVisibility(8);
        ui3.y yVar = ui3.y.f373252v2;
        z zVar = this.f289929d;
        z.p(zVar, yVar, null, 2, null);
        z.p(zVar, ui3.y.f373228n2, null, 2, null);
    }
}
