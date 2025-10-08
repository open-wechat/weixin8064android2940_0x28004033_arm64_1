package x94;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ma6;

/* loaded from: classes14.dex */
public abstract class m extends h3 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final b f421722d;

    /* renamed from: e, reason: collision with root package name */
    public ma6 f421723e;

    /* renamed from: f, reason: collision with root package name */
    public final View.OnClickListener f421724f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f421725g;

    public m(View view, b bVar) {
        super(view);
        this.f421724f = new i(this);
        this.f421722d = bVar;
        l(view);
    }

    public abstract g h();

    public abstract View i();

    public void j(View view) {
    }

    public void k(View view) {
        b bVar = this.f421722d;
        if (bVar.S2() != u()) {
            bVar.q4().f421616d = 2;
            bVar.v1(u());
            oh4.a.a(4);
            bVar.q4().d(this.f421723e);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar.v0(), this.f421723e, u(), 2, "");
            return;
        }
        j(view);
        if (n()) {
            t();
            bVar.t();
            m();
            bVar.m();
        }
    }

    public void l(View view) {
    }

    @Override // x94.a
    public void m() {
        this.f421722d.m();
    }

    public boolean n() {
        return false;
    }

    public abstract void o();

    public void p(ma6 ma6Var) {
        this.f421723e = ma6Var;
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoHolder", "onBindItemHolder %s", ma6Var.f404802d);
        o();
    }

    public void q(b bVar, Context context, g gVar, int i16) {
        ma6 ma6VarD = bVar.s4().d(i16);
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar.v0(), ma6VarD, i16, 5, "");
        if (ma6VarD != null) {
            b bVar2 = this.f421722d;
            if (bVar2.B2().d()) {
                bVar2.B2().h();
                this.f421725g = true;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            i1Var.f198461i = new j(this);
            i1Var.f198469q = new k(this, gVar, context, ma6VarD, bVar, i16);
            i1Var.f198453d = new l(this);
            i1Var.u();
        }
    }

    public abstract void r(boolean z16);

    @Override // x94.a
    public void t() {
        this.f421722d.t();
    }

    @Override // x94.a
    public int u() {
        return getAdapterPosition() - this.f421722d.y0().x();
    }
}
