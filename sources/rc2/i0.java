package rc2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import md2.j4;
import md2.k4;
import org.json.JSONException;
import zk2.r6;

/* loaded from: classes3.dex */
public final class i0 extends r6 implements e72.o, e72.m, e72.l {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f344212d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f344213e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f344214f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f344215g;

    /* renamed from: h, reason: collision with root package name */
    public final View f344216h;

    public i0(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f344212d = root;
        this.f344213e = statusMonitor;
        this.f344214f = basePlugin;
        this.f344215g = (ImageView) root.findViewById(R.id.f42739l65);
        this.f344216h = root.findViewById(R.id.f42738l64);
        root.setOnClickListener(new g0(this));
        s65.a1.h(root, new h0(this));
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        w62.c.b(w62.c.f389175a, this.f344214f.S0(), 1, 0, null, 0, 28, null);
    }

    @Override // e72.o
    public void c() {
        this.f344212d.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_link), Integer.valueOf(R.string.mis));
    }

    @Override // e72.o
    public void e() {
        this.f344212d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f344212d.performClick();
    }

    @Override // e72.o
    public boolean g() {
        j4 j4Var = j4.f304079a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f344214f;
        return j4Var.D(iVar.S0()) && ((zd2.v0) iVar.S0().a(zd2.v0.class)).Q;
    }

    @Override // zk2.r6
    public View i() {
        return this.f344216h;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView imgView = this.f344215g;
        kotlin.jvm.internal.o.f(imgView, "imgView");
        return imgView;
    }

    @Override // e72.o
    public int type() {
        return 4;
    }

    @Override // e72.o
    public boolean u() {
        return !k4.f304092a.A1();
    }
}
