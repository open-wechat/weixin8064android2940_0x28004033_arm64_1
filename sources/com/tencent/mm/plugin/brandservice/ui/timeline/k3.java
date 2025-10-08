package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.os.Looper;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class k3 extends BaseAdapter {

    /* renamed from: d */
    public final BizTimeLineNewMsgUI f88741d;

    /* renamed from: e */
    public final List f88742e;

    /* renamed from: f */
    public final int f88743f;

    /* renamed from: g */
    public final int f88744g;

    /* renamed from: h */
    public final long f88745h;

    /* renamed from: i */
    public q3 f88746i = null;

    /* renamed from: m */
    public final rj.j f88747m = new mn0.h(100, k3.class);

    /* renamed from: n */
    public boolean f88748n = false;

    /* renamed from: o */
    public final List f88749o = new ArrayList();

    /* renamed from: p */
    public final com.tencent.mm.storage.f1 f88750p;

    /* renamed from: q */
    public boolean f88751q;

    public k3(BizTimeLineNewMsgUI bizTimeLineNewMsgUI, List list, int i16, int i17, long j16) {
        m3 m3Var = new m3(this);
        this.f88750p = m3Var;
        this.f88751q = false;
        this.f88741d = bizTimeLineNewMsgUI;
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        n1VarSa.f183628e.a(m3Var, Looper.getMainLooper());
        this.f88742e = list;
        this.f88743f = i16;
        this.f88744g = i17;
        this.f88745h = j16;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public com.tencent.mm.storage.y0 getItem(int i16) {
        List list = this.f88742e;
        if (i16 < list.size()) {
            return (com.tencent.mm.storage.y0) list.get(i16);
        }
        return null;
    }

    public final void c(int i16, r3 r3Var, String str) {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.bhm;
        fVar.f417282c = true;
        fVar.f417299t = i16 != 2;
        vu0.a.b().h(str, r3Var.f89129b, fVar.a());
    }

    public void d(int i16) {
        if ((this.f88743f != 1 || this.f88748n) && i16 == getCount() - 1 && !this.f88751q) {
            com.tencent.mm.sdk.platformtools.x3.i(new p3(this, i16), 300L);
        }
    }

    public final void f(ImageView imageView, String str, com.tencent.mm.storage.y0 y0Var) {
        if (nt0.b2.E(str)) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 40);
            layoutParams.height = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 40);
            imageView.setLayoutParams(layoutParams);
            if (com.tencent.mm.storage.d2.v(str, y0Var)) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
                return;
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.width = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 36);
        layoutParams2.height = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 36);
        imageView.setLayoutParams(layoutParams2);
        if (com.tencent.mm.storage.d2.v(str, y0Var)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f88742e.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:320:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x08f3  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(final int r35, android.view.View r36, android.view.ViewGroup r37) {
        /*
            Method dump skipped, instructions count: 2423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.k3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
