package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class u extends b {
    public final int A;
    public final int B;

    /* renamed from: h, reason: collision with root package name */
    public final int f146978h;

    /* renamed from: i, reason: collision with root package name */
    public final String f146979i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f146980m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f146981n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f146982o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f146983p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f146984q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f146985r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f146986s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f146987t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f146988u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f146989v;

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f146990w;

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f146991x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f146992y;

    /* renamed from: z, reason: collision with root package name */
    public final int f146993z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ViewGroup parent, z status, int i16) {
        super(parent, status);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f146978h = i16;
        this.f146979i = "MicroMsg.MusicOptionComponent";
        this.f146980m = oh5.h.a(new r(this));
        this.f146981n = oh5.h.a(new j(this));
        this.f146982o = oh5.h.a(new i(this));
        this.f146983p = oh5.h.a(new h(this));
        this.f146984q = oh5.h.a(new s(this));
        this.f146985r = oh5.h.a(new p(this));
        this.f146986s = oh5.h.a(new n(this));
        this.f146987t = oh5.h.a(new q(this));
        this.f146988u = oh5.h.a(new t(this));
        this.f146989v = oh5.h.a(new o(this));
        this.f146990w = new HashMap();
        this.f146991x = new HashMap();
        this.f146993z = R.raw.popvideo_post_selected_origin;
        this.A = R.raw.ui_rescoures_checkbox_unselected;
        this.B = R.color.FG_2;
    }

    public static void p(u uVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        uVar.getClass();
        m2.j(uVar.f146979i, "updateLyricsStatus: " + z16, null);
        uVar.n((WeImageView) ((oh5.n) uVar.f146983p).getValue(), z16);
        uVar.y(3, z16);
        uVar.w(uVar.d(), ((TextView) ((oh5.n) uVar.f146989v).getValue()).getText().toString(), z16);
        if (z17) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_boolean", z16);
            bundle.putBoolean("KEY_FROM_CLICK", z18);
            uVar.f337608d.f(y.f147017n, bundle);
        }
    }

    @Override // qj3.b
    public void b() {
        e().setPadding(e().getPaddingLeft(), e().getPaddingTop(), e().getPaddingRight(), e().getPaddingBottom() + this.f146978h);
        oj.q0(((TextView) ((oh5.n) this.f146987t).getValue()).getPaint());
        r(false);
        t(1, true);
        ((View) ((oh5.n) this.f146985r).getValue()).setOnClickListener(new l(this));
        oj.q0(((TextView) ((oh5.n) this.f146989v).getValue()).getPaint());
        p(this, false, false, false, 4, null);
        t(3, true);
        d().setOnClickListener(new k(this));
        oj.q0(i().getPaint());
        n((WeImageView) ((oh5.n) this.f146981n).getValue(), false);
        y(2, false);
        w(h(), i().getText().toString(), false);
        t(2, true);
        h().setOnClickListener(new m(this));
    }

    public final void c() {
        if (g(1)) {
            r(false);
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_boolean", false);
            this.f337608d.f(y.f147015i, bundle);
            ii3.v vVar = ii3.v.f270415i;
            if (vVar != null) {
                vVar.b();
            }
            p(this, false, false, false, 6, null);
            l(d(), R.id.f39510ni, R.string.f45916ge);
            ((View) ((oh5.n) this.f146985r).getValue()).setTag(R.id.e7_, Boolean.FALSE);
        }
    }

    public final View d() {
        return (View) ((oh5.n) this.f146986s).getValue();
    }

    public final View e() {
        return (View) ((oh5.n) this.f146980m).getValue();
    }

    public final boolean g(int i16) {
        Boolean bool = (Boolean) this.f146990w.get(Integer.valueOf(i16));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final View h() {
        return (View) ((oh5.n) this.f146984q).getValue();
    }

    public final TextView i() {
        return (TextView) ((oh5.n) this.f146988u).getValue();
    }

    public final void j() {
        View viewE = e();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewE, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void l(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "view");
        view.setTag(i16, is4.a.r(this.f146915f.getContext(), i17));
    }

    public final void m() {
        if (g(1)) {
            c();
            return;
        }
        if (g(1)) {
            return;
        }
        r(true);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_boolean", true);
        this.f337608d.f(y.f147015i, bundle);
        ((View) ((oh5.n) this.f146985r).getValue()).setTag(R.id.e7_, Boolean.TRUE);
    }

    public final void n(WeImageView weImageView, boolean z16) {
        if (z16) {
            weImageView.s(this.f146993z, R.color.a9e);
        } else {
            weImageView.s(this.A, this.B);
        }
    }

    public final void r(boolean z16) {
        n((WeImageView) ((oh5.n) this.f146982o).getValue(), z16);
        y(1, z16);
        w((View) ((oh5.n) this.f146985r).getValue(), ((TextView) ((oh5.n) this.f146987t).getValue()).getText().toString(), z16);
    }

    public final void t(int i16, boolean z16) {
        this.f146991x.put(Integer.valueOf(i16), Boolean.valueOf(z16));
    }

    public final void w(View view, String str, boolean z16) {
        view.setContentDescription(this.f146916g.getString(z16 ? R.string.br_ : R.string.bra, str));
    }

    public final void y(int i16, boolean z16) {
        this.f146990w.put(Integer.valueOf(i16), Boolean.valueOf(z16));
    }
}
