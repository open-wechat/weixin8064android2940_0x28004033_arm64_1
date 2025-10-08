package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class f4 extends UIComponent {

    /* renamed from: d */
    public final int f126287d;

    /* renamed from: e */
    public final int f126288e;

    /* renamed from: f */
    public Rect f126289f;

    /* renamed from: g */
    public Rect f126290g;

    /* renamed from: h */
    public Rect f126291h;

    /* renamed from: i */
    public c75.s0 f126292i;

    /* renamed from: m */
    public View f126293m;

    /* renamed from: n */
    public jb0 f126294n;

    /* renamed from: o */
    public View f126295o;

    /* renamed from: p */
    public View f126296p;

    /* renamed from: q */
    public View f126297q;

    /* renamed from: r */
    public View f126298r;

    /* renamed from: s */
    public View f126299s;

    /* renamed from: t */
    public View f126300t;

    /* renamed from: u */
    public View f126301u;

    /* renamed from: v */
    public View f126302v;

    /* renamed from: w */
    public boolean f126303w;

    /* renamed from: x */
    public boolean f126304x;

    /* renamed from: y */
    public di5.a f126305y;

    static {
        new o2(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        g82.a aVar = g82.a.f236748a;
        this.f126287d = g82.a.f236749b;
        this.f126288e = g82.a.f236750c;
        this.f126289f = new Rect();
        this.f126290g = new Rect();
        this.f126291h = new Rect();
    }

    public static /* synthetic */ w65.d M3(f4 f4Var, Fragment fragment, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, di5.l lVar, di5.l lVar2, boolean z16, int i16, Object obj) {
        if ((i16 & 32) != 0) {
            z16 = false;
        }
        return f4Var.L3(fragment, baseFinderFeed, s0Var, lVar, lVar2, z16);
    }

    public final w65.d B3(Fragment fragment, BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(xa.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return xa.C3((xa) c1VarA, 3, M3(this, fragment, baseFinderFeed, holder, p2.f127340d, q2.f127465d, false, 32, null), null, 4, null);
    }

    public final void C3(Fragment fragment, BaseFinderFeed feedObj, c75.s0 holder, com.tencent.mm.plugin.finder.view.s4 s4Var) {
        FinderCommentDrawer finderCommentDrawer;
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(holder, "holder");
        M3(this, fragment, feedObj, holder, new r2(s4Var), new s2(s4Var), false, 32, null);
        if (s4Var == null || (finderCommentDrawer = s4Var.f124980a) == null) {
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        xa xaVar = (xa) zVar.a((AppCompatActivity) context).a(xa.class);
        t2 t2Var = new t2(s4Var);
        xaVar.getClass();
        finderCommentDrawer.h(new va(t2Var, xaVar, 1, null));
    }

    public final void D3(Fragment fragment, BaseFinderFeed feedObj, c75.s0 holder, ki kiVar) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(holder, "holder");
        M3(this, fragment, feedObj, holder, new u2(kiVar), new v2(kiVar), false, 32, null);
        if (kiVar != null) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            xa xaVar = (xa) zVar.a((AppCompatActivity) context).a(xa.class);
            w2 w2Var = new w2(kiVar);
            xaVar.getClass();
            kiVar.B3(new va(w2Var, xaVar, 9, null));
        }
    }

    public final void E3(Fragment fragment, BaseFinderFeed feedObj, c75.s0 holder, FinderLikeDrawer finderLikeDrawer) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(holder, "holder");
        M3(this, fragment, feedObj, holder, new d3(finderLikeDrawer), new e3(finderLikeDrawer), false, 32, null);
        if (finderLikeDrawer != null) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            xa xaVar = (xa) zVar.a((AppCompatActivity) context).a(xa.class);
            f3 f3Var = new f3(finderLikeDrawer);
            xaVar.getClass();
            finderLikeDrawer.h(new va(f3Var, xaVar, 7, null));
        }
    }

    public final w65.d F3(Fragment fragment, BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(xa.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return xa.C3((xa) c1VarA, 16, M3(this, fragment, baseFinderFeed, holder, g3.f126417d, h3.f126516d, false, 32, null), null, 4, null);
    }

    public final w65.d G3(Fragment fragment, BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(xa.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return xa.C3((xa) c1VarA, 8, M3(this, fragment, baseFinderFeed, holder, i3.f126609d, j3.f126729d, false, 32, null), null, 4, null);
    }

    public final w65.d I3(Fragment fragment, BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f126303w = true;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(xa.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return xa.C3((xa) c1VarA, 12, L3(fragment, baseFinderFeed, holder, k3.f126867d, new l3(this), true), null, 4, null);
    }

    public final void J3(Fragment fragment, BaseFinderFeed feedObj, c75.s0 holder, com.tencent.mm.plugin.finder.drama.detail.s drawer) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(drawer, "drawer");
        M3(this, fragment, feedObj, holder, new m3(drawer), new n3(drawer), false, 32, null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        xa xaVar = (xa) zVar.a((AppCompatActivity) context).a(xa.class);
        o3 o3Var = new o3(drawer);
        xaVar.getClass();
        drawer.f99500m.add(new va(o3Var, xaVar, 9, null));
    }

    public final void K3(Fragment fragment, BaseFinderFeed feedObj, c75.s0 holder, FinderPlayListDrawer finderPlayListDrawer) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(holder, "holder");
        M3(this, fragment, feedObj, holder, new p3(finderPlayListDrawer), new q3(finderPlayListDrawer), false, 32, null);
        if (finderPlayListDrawer != null) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            xa xaVar = (xa) zVar.a((AppCompatActivity) context).a(xa.class);
            r3 r3Var = new r3(finderPlayListDrawer);
            xaVar.getClass();
            finderPlayListDrawer.h(new va(r3Var, xaVar, 4, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:312:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final w65.d L3(androidx.fragment.app.Fragment r33, com.tencent.mm.plugin.finder.model.BaseFinderFeed r34, c75.s0 r35, di5.l r36, di5.l r37, boolean r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.f4.L3(androidx.fragment.app.Fragment, com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, di5.l, di5.l, boolean):w65.d");
    }
}
