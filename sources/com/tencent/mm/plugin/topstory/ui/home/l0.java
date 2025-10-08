package com.tencent.mm.plugin.topstory.ui.home;

import mh4.e3;
import wq4.fa6;

/* loaded from: classes9.dex */
public class l0 implements xa0.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f165051a;

    public l0(j jVar) {
        this.f165051a = jVar;
    }

    public boolean a(int i16) {
        for (o94.y yVar : this.f165051a.f165017q) {
            if (yVar != null && i16 == yVar.f317461b && yVar.f317465f > 0) {
                return true;
            }
        }
        return false;
    }

    public void b(fa6 fa6Var, int i16) {
        String str = fa6Var.f398926d;
        long j16 = fa6Var.f398934o;
        int i17 = fa6Var.f398931i;
        j jVar = this.f165051a;
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = jVar.f165011m;
        if (lVar != null) {
            lVar.s(str, j16, i17);
        }
        for (o94.y yVar : jVar.f165017q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onNewRedDotReceived item.category:%s category:%s", Integer.valueOf(yVar.f317461b), Integer.valueOf(i16));
            if (jVar.f165004d.isPaused() && o94.u.q()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "proxyActivity is paused in MultiTask, does not clear finderMoreEntry timestamp", null);
                return;
            }
            if (h94.b0.l(yVar.f317461b) && h94.b0.l(i16)) {
                jVar.f165004d.runOnUiThread(new d0(this, yVar, str));
                if (!jVar.f165028x && yVar.f317466g <= 0) {
                    e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236889b, 107, 1, 0, 0L, "");
                }
            }
            if (h94.b0.m(yVar.f317461b) && h94.b0.m(i16)) {
                jVar.f165004d.runOnUiThread(new e0(this, yVar, str));
                if (!jVar.f165028x && yVar.f317466g <= 0) {
                    e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236888a, 107, 1, 0, 0L, "");
                }
            }
            if (h94.b0.n(yVar.f317461b) && h94.b0.n(i16)) {
                jVar.f165004d.runOnUiThread(new f0(this, yVar, str));
                if (!jVar.f165028x && yVar.f317466g <= 0) {
                    e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236890c, 107, 1, 0, 0L, "");
                }
            }
        }
    }

    public void c(int i16, String str, String str2, int i17, int i18, String str3, boolean z16) {
        com.tencent.mm.plugin.topstory.ui.webview.l lVar;
        j jVar = this.f165051a;
        if (z16 && (lVar = jVar.f165011m) != null) {
            lVar.r(str, str2, i17, i18, i16, str3);
        }
        for (o94.y yVar : jVar.f165017q) {
            if (h94.b0.l(yVar.f317461b)) {
                jVar.f165004d.runOnUiThread(new g0(this, yVar, i16, str2));
                if (i16 <= 0 || jVar.f165028x) {
                    return;
                }
                e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r(), 107, 2, yVar.f317466g, 0L, "");
                return;
            }
        }
    }

    public void d(long j16) {
        j jVar = this.f165051a;
        for (o94.y yVar : jVar.f165017q) {
            if (h94.b0.m(yVar.f317461b)) {
                jVar.f165004d.runOnUiThread(new i0(this, yVar));
                return;
            }
        }
    }

    public void e(long j16) {
        j jVar = this.f165051a;
        for (o94.y yVar : jVar.f165017q) {
            if (h94.b0.n(yVar.f317461b)) {
                jVar.f165004d.runOnUiThread(new j0(this, yVar));
                return;
            }
        }
    }
}
