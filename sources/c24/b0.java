package c24;

import android.database.Cursor;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import wq4.l26;
import wq4.o16;
import wq4.x16;

/* loaded from: classes4.dex */
public class b0 extends l implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public final h f19108e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f19109f;

    /* renamed from: g, reason: collision with root package name */
    public final int f19110g;

    /* renamed from: h, reason: collision with root package name */
    public final String f19111h;

    /* renamed from: i, reason: collision with root package name */
    public final int f19112i;

    /* renamed from: m, reason: collision with root package name */
    public final int f19113m;

    /* renamed from: n, reason: collision with root package name */
    public final List f19114n;

    /* renamed from: o, reason: collision with root package name */
    public final List f19115o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f19116p;

    /* renamed from: q, reason: collision with root package name */
    public int f19117q;

    /* renamed from: r, reason: collision with root package name */
    public int f19118r;

    /* renamed from: s, reason: collision with root package name */
    public int f19119s;

    /* renamed from: t, reason: collision with root package name */
    public int f19120t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f19121u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f19122v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f19123w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f19124x;

    /* renamed from: y, reason: collision with root package name */
    public final di5.r f19125y;

    public /* synthetic */ b0(List list, String str, h hVar, Map map, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(list, str, hVar, (i17 & 8) != 0 ? new HashMap() : map, (i17 & 16) != 0 ? 0 : i16);
    }

    @Override // c24.l
    public void b(int i16) {
        List userList = this.f19114n;
        kotlin.jvm.internal.o.f(userList, "userList");
        m mVar = (m) ph5.n0.Y(userList, i16);
        if (mVar != null) {
            p(mVar);
        }
        kotlin.jvm.internal.o.f(userList, "userList");
        m mVar2 = (m) ph5.n0.Y(userList, this.f19112i + i16);
        kotlin.jvm.internal.o.f(userList, "userList");
        ah0.v.K("MultiUserGalleryPresenter_checkLoadMore", true, new n(mVar2, (m) ph5.n0.Y(userList, i16 + this.f19113m), this));
    }

    @Override // c24.l
    public void c(int i16, int i17) {
    }

    @Override // c24.l
    public void d() {
        rg0.j1.n().f345592b.s(x51.f.CTRL_INDEX, this);
        x14.l.f419421d.j(this.f19125y);
    }

    @Override // c24.l
    public void e(int i16) {
        this.f19120t = i16;
    }

    @Override // c24.l
    public void f() {
        List list = this.f19114n;
        int size = list.size() <= 3 ? list.size() : 3;
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = list.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            p((m) obj);
        }
        if (list.size() > 0) {
            this.f19115o.add(list.get(0));
            n();
        }
    }

    @Override // c24.l
    public void g(int i16) {
        this.f19119s = i16;
        if (i16 != 1 || this.f19124x) {
            return;
        }
        v14.w.f377876t.l().post(new w(this));
    }

    @Override // c24.l
    public void h(int i16, int i17, boolean z16) {
        if (i16 == 3) {
            if (!z16) {
                v14.w.f377876t.l().post(new t(this));
            } else if (i17 == 0) {
                v14.w.f377876t.l().post(new y(this));
            } else {
                if (i17 != 1) {
                    return;
                }
                v14.w.f377876t.l().post(new t(this));
            }
        }
    }

    @Override // c24.l
    public void i(int i16, int i17) {
        this.f19117q = i16;
        this.f19118r = i17;
        if (this.f19119s == 1) {
            v14.w.f377876t.l().post(new w(this));
        }
    }

    public final void n() {
        if (this.f19116p) {
            return;
        }
        List list = this.f19115o;
        if (list.size() <= 0) {
            return;
        }
        m mVar = (m) list.get(0);
        List list2 = this.f19114n;
        int iIndexOf = list2.indexOf(mVar);
        if (!(iIndexOf >= 0 && iIndexOf < list2.size()) || mVar.f19192b == 2) {
            list.remove(0);
            n();
            return;
        }
        mVar.f19192b = 2;
        m2.j(this.f19111h, "LogStory: loadRemoteForUser " + mVar, null);
        this.f19116p = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(c24.m r9, java.util.ArrayList r10) {
        /*
            r8 = this;
            java.util.List r0 = r8.f19114n
            int r1 = r0.indexOf(r9)
            boolean r2 = r10.isEmpty()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1e
            int r2 = r8.f19117q
            int r5 = r2 + (-1)
            int r2 = r2 + r4
            if (r1 > r2) goto L19
            if (r5 > r1) goto L19
            r2 = r4
            goto L1a
        L19:
            r2 = r3
        L1a:
            if (r2 != 0) goto L1e
            r2 = r4
            goto L1f
        L1e:
            r2 = r3
        L1f:
            boolean r5 = r10.isEmpty()
            r5 = r5 ^ r4
            if (r5 != 0) goto L2c
            int r5 = r8.f19119s
            if (r5 != 0) goto L2b
            goto L2c
        L2b:
            r4 = r3
        L2c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "notifyUser: selection "
            r5.<init>(r6)
            java.lang.String r6 = "userList"
            kotlin.jvm.internal.o.f(r0, r6)
            java.lang.Object r0 = ph5.n0.Y(r0, r1)
            r5.append(r0)
            r0 = 32
            r5.append(r0)
            r5.append(r1)
            r5.append(r0)
            int r6 = r8.f19117q
            r5.append(r6)
            java.lang.String r6 = ", "
            r5.append(r6)
            int r6 = r10.size()
            r5.append(r6)
            r5.append(r0)
            int r6 = r8.f19119s
            r5.append(r6)
            java.lang.String r6 = ", result "
            r5.append(r6)
            r5.append(r2)
            r5.append(r0)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = r8.f19111h
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r7)
            java.util.ArrayList r5 = r9.f19193c
            r9.f19193c = r10
            if (r2 == 0) goto La4
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "remove user from gallery "
            r10.<init>(r2)
            r10.append(r1)
            r10.append(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r9, r7)
            c24.o r9 = new c24.o
            r9.<init>(r8, r1)
            ah0.v.V(r9)
            return
        La4:
            if (r4 != 0) goto La7
            return
        La7:
            int r9 = r8.f19119s
            if (r9 == 0) goto Lc8
            int r9 = r8.f19117q
            if (r1 == r9) goto Lb0
            goto Lc8
        Lb0:
            java.lang.String r9 = "oldItems"
            kotlin.jvm.internal.o.g(r5, r9)
            c24.j r9 = new c24.j
            r9.<init>(r5, r10)
            androidx.recyclerview.widget.c0 r9 = androidx.recyclerview.widget.h0.a(r9, r3)
            c24.r r0 = new c24.r
            r0.<init>(r8, r1, r10, r9)
            ah0.v.V(r0)
            goto Ld0
        Lc8:
            c24.p r9 = new c24.p
            r9.<init>(r8, r1, r10)
            ah0.v.V(r9)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c24.b0.o(c24.m, java.util.ArrayList):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        List list = this.f19115o;
        if (list.size() <= 0) {
            return;
        }
        m mVar = (m) list.get(0);
        List list2 = this.f19114n;
        int iIndexOf = list2.indexOf(mVar);
        if (!(iIndexOf >= 0 && iIndexOf < list2.size())) {
            list.remove(0);
            this.f19116p = false;
            n();
            return;
        }
        m2.j(this.f19111h, "LogStory: " + i16 + ' ' + i17 + ' ' + str + ", " + iIndexOf + ' ' + mVar, null);
    }

    public final void p(m mVar) {
        if (this.f19114n.indexOf(mVar) < 0) {
            return;
        }
        int i16 = mVar.f19192b;
        String str = this.f19111h;
        if (i16 != 0) {
            m2.j(str, "LogStory: preloadForUser already preload", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder("LogStory: preloadForUser ");
        sb6.append(mVar);
        sb6.append(' ');
        boolean z16 = this.f19121u;
        sb6.append(z16);
        sb6.append(' ');
        sb6.append(this.f19110g);
        m2.j(str, sb6.toString(), null);
        k kVar = l.f19189d;
        boolean z17 = this.f19123w;
        boolean z18 = this.f19122v;
        String username = mVar.f19191a;
        if (z17) {
            mVar.f19192b = 1;
            int iE = kc.e();
            v14.n.f377868a.a();
            v14.v vVar = v14.w.f377876t;
            int iMax = Math.max(iE - 86400, (int) (vVar.g().x0(username).field_readTime / 1000));
            mVar.f19194d = iMax;
            ArrayList arrayList2 = new ArrayList();
            for (e24.j jVar : z18 ? vVar.i().e1(username, x8.D0(vVar.e(), username), iMax) : vVar.i().d1(username, x8.D0(vVar.e(), username), iMax, true)) {
                l26 l26VarG0 = jVar.G0();
                o16 o16Var = l26VarG0.f403696h;
                if (o16Var != null && o16Var.f406187e.size() != 0) {
                    arrayList2.add(new z14.f(jVar, jVar.G0(), z14.g.f441072d));
                    m2.j("MicroMsg.Gallery.GalleryController", "getGalleryItemsFromDb story username " + username + ' ' + arrayList2.size() + " content " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413921h + " and " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413919f + " id:" + jVar.field_storyID + " storyUsername: " + jVar.field_userName + " tryCount:" + jVar.E0().f414840e + " flag:" + jVar.field_localFlag, null);
                }
            }
            if (!arrayList2.isEmpty()) {
                m2.j(str, "LogStory: preload add sync item and local item, " + arrayList2.size(), null);
                arrayList.addAll(arrayList2);
            }
        } else if (z16) {
            mVar.f19192b = 2;
            v14.v vVar2 = v14.w.f377876t;
            boolean zD0 = x8.D0(username, vVar2.e());
            ArrayList arrayList3 = (ArrayList) this.f19109f.get(username);
            kotlin.jvm.internal.o.g(username, "username");
            ah0.c cVar = new ah0.c("getGalleryItemsFromDbByStoryId");
            ArrayList arrayList4 = new ArrayList();
            e24.l lVarI = vVar2.i();
            ArrayList arrayList5 = new ArrayList();
            String str2 = "select *,rowid from MMStoryInfo " + lVarI.x0(username, zD0);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str2);
            String str3 = e24.l.f218052n;
            if (!zD0) {
                str3 = " AND " + e24.l.f218053o + str3;
            }
            sb7.append(str3);
            Cursor cursorA = lVarI.f218065h.a(sb7.toString(), null, 2);
            while (cursorA.moveToNext()) {
                e24.j jVar2 = new e24.j();
                jVar2.convertFrom(cursorA);
                arrayList5.add(jVar2);
            }
            cursorA.close();
            ArrayList arrayList6 = new ArrayList();
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (arrayList3 != null ? arrayList3.contains(Long.valueOf(((e24.j) next).field_storyID)) : true) {
                    arrayList6.add(next);
                }
            }
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                e24.j jVar3 = (e24.j) it5.next();
                l26 l26VarG02 = jVar3.G0();
                o16 o16Var2 = l26VarG02.f403696h;
                if (o16Var2 != null && o16Var2.f406187e.size() != 0) {
                    arrayList4.add(new z14.f(jVar3, jVar3.G0(), z14.g.f441073e));
                    m2.j("MicroMsg.Gallery.GalleryController", "getGalleryItemsFromDbByStoryId story:" + jVar3 + ", content:" + ((x16) l26VarG02.f403696h.f406187e.get(0)).f413921h + " and " + ((x16) l26VarG02.f403696h.f406187e.get(0)).f413919f + ", id:" + jVar3.field_storyID + ", storyUsername:" + jVar3.field_userName, null);
                }
            }
            cVar.a();
            if (!arrayList4.isEmpty()) {
                m2.j(str, "LogStory: preload add sync item and local item, " + arrayList4.size(), null);
                arrayList.addAll(arrayList4);
            }
        } else if (x8.D0(v14.w.f377876t.e(), username)) {
            mVar.f19192b = 1;
            ArrayList arrayListA = kVar.a(username, z18);
            if (arrayListA.size() > 0) {
                m2.j(str, "LogStory: preload add sync item and local item, " + arrayListA.size(), null);
                arrayList.addAll(arrayListA);
            }
        } else {
            mVar.f19192b = 1;
            z14.f fVarC = kVar.c(username, z18);
            if (fVarC == null) {
                o(mVar, arrayList);
                return;
            }
            ArrayList arrayListA2 = kVar.a(username, z18);
            if (arrayListA2.size() > 0) {
                m2.j(str, "LogStory: preload add sync item and local item, " + arrayListA2.size(), null);
                if (((z14.f) arrayListA2.get(0)).f441068d != fVarC.f441068d) {
                    arrayList.add(fVarC);
                }
                arrayList.addAll(arrayListA2);
            } else {
                m2.j(str, "LogStory: preload add sync item", null);
                arrayList.add(fVarC);
            }
        }
        o(mVar, arrayList);
    }

    public b0(List users, String str, h groupCallback, Map storyFilterList, int i16) {
        kotlin.jvm.internal.o.g(users, "users");
        kotlin.jvm.internal.o.g(groupCallback, "groupCallback");
        kotlin.jvm.internal.o.g(storyFilterList, "storyFilterList");
        this.f19108e = groupCallback;
        this.f19109f = storyFilterList;
        this.f19110g = i16;
        this.f19111h = "MicroMsg.MultiUserGalleryPresenter";
        this.f19112i = 3;
        this.f19113m = 1;
        this.f19114n = Collections.synchronizedList(new ArrayList());
        this.f19115o = Collections.synchronizedList(new LinkedList());
        this.f19117q = -1;
        this.f19118r = -1;
        this.f19121u = ah0.v.y(i16, 4);
        this.f19122v = ah0.v.y(i16, 1);
        this.f19123w = ah0.v.y(i16, 2);
        this.f19125y = new a0(this);
        m2.j("MicroMsg.MultiUserGalleryPresenter", "TimeDiff: local: " + System.currentTimeMillis() + ", server: " + kc.a(), null);
        StringBuilder sb6 = new StringBuilder("chatRoom is ");
        sb6.append(str);
        m2.j("MicroMsg.MultiUserGalleryPresenter", sb6.toString(), null);
        Iterator it = users.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            m2.j(this.f19111h, "LogStory: " + str2, null);
            this.f19114n.add(new m(str2, 0, new ArrayList(), 0, 8, null));
        }
        ((j24.a1) this.f19108e).i(this.f19114n.size());
        rg0.j1.n().f345592b.a(x51.f.CTRL_INDEX, this);
        x14.l.f419421d.a(this.f19125y);
        this.f19124x = s14.f.f351463b.f();
    }
}
