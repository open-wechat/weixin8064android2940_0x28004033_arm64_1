package c24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import nt0.kc;

/* loaded from: classes4.dex */
public final class q0 extends l implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f19214e;

    /* renamed from: f, reason: collision with root package name */
    public final h f19215f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f19216g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f19217h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f19218i;

    /* renamed from: m, reason: collision with root package name */
    public int f19219m;

    /* renamed from: n, reason: collision with root package name */
    public int f19220n;

    /* renamed from: o, reason: collision with root package name */
    public int f19221o;

    /* renamed from: p, reason: collision with root package name */
    public int f19222p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f19223q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f19224r;

    /* renamed from: s, reason: collision with root package name */
    public final di5.r f19225s;

    public q0(String username, h galleryCallback, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z17 = (i16 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(galleryCallback, "galleryCallback");
        this.f19214e = username;
        this.f19215f = galleryCallback;
        this.f19216g = z16;
        this.f19217h = z17;
        this.f19218i = new ArrayList();
        this.f19220n = -1;
        this.f19221o = -1;
        this.f19222p = -1;
        this.f19223q = true;
        p0 p0Var = new p0(this);
        this.f19225s = p0Var;
        rg0.j1.n().f345592b.a(x51.f.CTRL_INDEX, this);
        rg0.j1.n().f345592b.a(764, this);
        x14.l.f419421d.a(p0Var);
        ((j24.a1) galleryCallback).i(1);
        this.f19224r = s14.f.f351463b.f();
    }

    @Override // c24.l
    public void a(int i16, int i17) {
        this.f19220n = -1;
        rg0.j1.n().f345592b.c(764);
    }

    @Override // c24.l
    public void c(int i16, int i17) {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: deleteItem " + i17, null);
        if (i17 >= 0) {
            ArrayList arrayList = this.f19218i;
            if (i17 < arrayList.size()) {
                this.f19220n = i17;
                Object obj = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                z14.f fVar = (z14.f) obj;
                m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: deleteItem1 storyinfo " + fVar + " deleteItemIndex " + this.f19220n + " localid " + fVar.f441069e.f441075a, null);
                v14.v vVar = v14.w.f377876t;
                e24.l lVarI = vVar.i();
                z14.h hVar = fVar.f441069e;
                e24.j jVarR0 = lVarI.R0(hVar.f441075a);
                e24.l lVarI2 = vVar.i();
                StringBuilder sb6 = new StringBuilder();
                int i18 = hVar.f441075a;
                sb6.append(i18);
                sb6.append('_');
                sb6.append(hVar.f441077c);
                String localId = sb6.toString();
                kotlin.jvm.internal.o.g(localId, "localId");
                lVarI2.f218066i.add(localId);
                if (jVarR0 != null) {
                    m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: deleteItem2 storyinfo " + fVar + " deleteItemIndex " + this.f19220n + " localid " + i18 + ' ' + jVarR0.field_storyID, null);
                    long j16 = jVarR0.field_storyID;
                    if (j16 == 0) {
                        v14.e0.f377849a.a(i18);
                        ah0.v.V(new e0(true, this));
                    } else if (this.f19220n != -1) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList2.add(new w14.p(j16, 1));
                        arrayList3.add(Integer.valueOf(i18));
                        rg0.j1.n().f345592b.g(new w14.e(arrayList2, arrayList3));
                    }
                }
                if (hVar.a()) {
                    vVar.l().post(new c0(fVar));
                }
            }
        }
    }

    @Override // c24.l
    public void d() {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: destroy", null);
        rg0.j1.n().f345592b.s(x51.f.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(764, this);
        x14.l.f419421d.j(this.f19225s);
    }

    @Override // c24.l
    public void e(int i16) {
    }

    @Override // c24.l
    public void f() {
        ArrayList arrayListA;
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: initLoad", null);
        ArrayList oldItems = this.f19218i;
        z14.f fVar = (z14.f) ph5.n0.Y(oldItems, 0);
        boolean z16 = this.f19217h;
        boolean z17 = this.f19216g;
        String str = this.f19214e;
        k kVar = l.f19189d;
        if (z16) {
            ArrayList arrayListA2 = kVar.a(str, z17);
            arrayListA = new ArrayList();
            int i16 = 0;
            for (Object obj : arrayListA2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (i16 == 0) {
                    arrayListA.add(obj);
                }
                i16 = i17;
            }
        } else {
            arrayListA = kVar.a(str, z17);
        }
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: preload Db count " + arrayListA.size(), null);
        z14.f fVar2 = (z14.f) ph5.n0.Y(arrayListA, 0);
        h hVar = this.f19215f;
        if (fVar == null || fVar2 == null || fVar.f441068d == fVar2.f441068d) {
            kotlin.jvm.internal.o.g(oldItems, "oldItems");
            androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new j(oldItems, arrayListA), false);
            ((j24.a1) hVar).h(0, oldItems);
            ((j24.a1) hVar).d();
            c0VarA.a(new d0(this, arrayListA));
        } else {
            oldItems.clear();
            oldItems.addAll(arrayListA);
            ((j24.a1) hVar).h(0, oldItems);
            ((j24.a1) hVar).c(0);
            ((j24.a1) hVar).d();
        }
        if (!s14.f.f351463b.f()) {
            n();
        } else if (this.f19223q) {
            this.f19223q = false;
            n();
        }
    }

    @Override // c24.l
    public void g(int i16) {
        this.f19219m = i16;
        if (i16 == 0) {
            return;
        }
        boolean zF = s14.f.f351463b.f();
        v14.w.f377876t.l().post(new l0(this));
        if (zF) {
            x14.l.f419421d.n(false, false);
        }
        if (this.f19224r != zF) {
            this.f19224r = zF;
            ArrayList arrayList = this.f19218i;
            j24.a1 a1Var = (j24.a1) this.f19215f;
            a1Var.h(0, arrayList);
            a1Var.c(0);
        }
    }

    @Override // c24.l
    public void h(int i16, int i17, boolean z16) {
        if (i16 == 3) {
            if (!z16) {
                v14.w.f377876t.l().post(new i0(this));
            } else if (i17 == 0) {
                v14.w.f377876t.l().post(new n0(this));
            } else {
                if (i17 != 1) {
                    return;
                }
                v14.w.f377876t.l().post(new i0(this));
            }
        }
    }

    @Override // c24.l
    public void i(int i16, int i17) {
        this.f19222p = i17;
        if (this.f19219m == 1) {
            v14.w.f377876t.l().post(new l0(this));
        }
    }

    @Override // c24.l
    public void j() {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: pause", null);
    }

    @Override // c24.l
    public void k() {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: resume", null);
        f();
    }

    @Override // c24.l
    public void l(int i16, int i17, boolean z16, e24.j jVar) {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: setFavorite " + i17, null);
        if (i17 >= 0) {
            ArrayList arrayList = this.f19218i;
            if (i17 < arrayList.size()) {
                boolean z17 = !z16;
                Object obj = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                z14.f fVar = (z14.f) obj;
                m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: setFavorite storyinfo " + fVar + " localid " + fVar.f441069e.f441075a + " targetFavorite:" + z17, null);
                e24.j jVarR0 = v14.w.f377876t.i().R0((int) fVar.f441065a.systemRowid);
                if (jVarR0 != null) {
                    if (z17) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 0L, 1L);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 1L, 1L);
                    }
                    d24.d.f(d24.d.f207627a, z17 ? 1L : 2L, String.valueOf(jVarR0.field_storyID), 1L, 0L, 0L, 24, null);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList2.add(Long.valueOf(jVarR0.field_storyID));
                    arrayList3.add(Integer.valueOf((int) jVarR0.systemRowid));
                    v14.e0.f377849a.d(arrayList2, arrayList3, z17);
                }
            }
        }
    }

    @Override // c24.l
    public void m(int i16, int i17, boolean z16) {
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: setPrivacy " + i17, null);
        if (i17 >= 0) {
            ArrayList arrayList = this.f19218i;
            if (i17 < arrayList.size()) {
                this.f19221o = i17;
                boolean z17 = !z16;
                Object obj = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                z14.f fVar = (z14.f) obj;
                m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: setPrivacy storyinfo " + fVar + " setPrivacyItemIndex " + this.f19221o + " localid " + fVar.f441069e.f441075a + " targetPrivacy:" + z17, null);
                e24.j jVarR0 = v14.w.f377876t.i().R0((int) fVar.f441065a.systemRowid);
                if (jVarR0 != null) {
                    if (z17) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 2L, 1L);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 3L, 1L);
                    }
                    d24.d.f(d24.d.f207627a, z17 ? 3L : 4L, String.valueOf(jVarR0.field_storyID), 1L, 0L, 0L, 24, null);
                    long j16 = jVarR0.field_storyID;
                    int i18 = (int) jVarR0.systemRowid;
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Integer.valueOf(i18));
                    arrayList2.add(new w14.q(j16, 4, z17 ? 1 : 0, false));
                    rg0.j1.n().f345592b.g(new w14.e(arrayList2, arrayList3));
                }
            }
        }
    }

    public final void n() {
        boolean z16;
        ArrayList arrayList = this.f19218i;
        boolean z17 = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                z14.f fVar = (z14.f) it.next();
                if (s14.f.f351463b.f()) {
                    z14.a aVar = fVar.f441070f;
                    z16 = aVar.f441059e || aVar.f441060f;
                } else {
                    z16 = fVar.f441070f.f441058d;
                }
                if (z16) {
                    z17 = true;
                    break;
                }
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: updateCommentRead " + z17 + ' ' + zIsEmpty, null);
        if (!z17) {
            x14.l.f419421d.n(z17, zIsEmpty);
        } else if (this.f19219m == 0) {
            x14.l.f419421d.n(z17, zIsEmpty);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        w14.e eVar;
        w14.a aVarK;
        m2.j("MicroMsg.SelfGalleryPresenter", "LogStory: " + i16 + ' ' + i17 + ' ' + str, null);
        if (!(n1Var instanceof w14.e) || (aVarK = (eVar = (w14.e) n1Var).K()) == null) {
            return;
        }
        boolean z16 = aVarK instanceof w14.p;
        List list = eVar.f388426e;
        if (z16) {
            if (i17 == 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    v14.e0.f377849a.a(((Number) it.next()).intValue());
                }
            }
            ah0.v.V(new e0(i17 == 0, this));
            return;
        }
        if (aVarK instanceof w14.q) {
            m2.j("MicroMsg.SelfGalleryPresenter", "onSceneEnd MMSTORY_OBJ_OP_VISIBILITY_TYPE errType:" + i16 + ", errcode:" + i17, null);
            if (i17 == 0) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    w14.q qVar = (w14.q) aVarK;
                    e24.l lVarI = v14.w.f377876t.i();
                    e24.j jVarR0 = lVarI.R0(iIntValue);
                    if (jVarR0 != null) {
                        if (qVar.f388455c == 1) {
                            jVarR0.y0(4);
                        } else {
                            jVarR0.J0(4);
                        }
                        lVarI.replace(jVarR0);
                    }
                }
                ah0.v.V(new g0(this));
                return;
            }
            return;
        }
        if (aVarK instanceof w14.o) {
            long j16 = aVarK.f388404a;
            if (i17 != 0) {
                if (i17 == 324) {
                    ah0.v.V(new f0(this, j16, ((w14.o) aVarK).f388454c == 1, false));
                    return;
                }
                return;
            }
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                int iIntValue2 = ((Number) it6.next()).intValue();
                StringBuilder sb6 = new StringBuilder("onSceneEnd update story favorite: errType ");
                sb6.append(i16);
                sb6.append(", errcode ");
                sb6.append(i17);
                sb6.append(", localId ");
                sb6.append(iIntValue2);
                sb6.append(", favorite:");
                int i18 = ((w14.o) aVarK).f388454c;
                sb6.append(i18);
                m2.j("MicroMsg.SelfGalleryPresenter", sb6.toString(), null);
                e24.l lVarI2 = v14.w.f377876t.i();
                e24.j jVarR02 = lVarI2.R0(iIntValue2);
                if (jVarR02 != null) {
                    if (i18 == 1) {
                        jVarR02.y0(8);
                        jVarR02.field_favoriteTime = kc.e();
                    } else {
                        jVarR02.J0(8);
                        jVarR02.field_favoriteTime = 0;
                    }
                    lVarI2.replace(jVarR02);
                }
            }
            ah0.v.V(new f0(this, j16, ((w14.o) aVarK).f388454c == 1, true));
        }
    }
}
