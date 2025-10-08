package e32;

import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import sf2.r1;
import wq4.al2;

/* loaded from: classes14.dex */
public final class l0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: t */
    public static final d0 f218204t = new d0(null);

    /* renamed from: d */
    public final View f218205d;

    /* renamed from: e */
    public r1 f218206e;

    /* renamed from: f */
    public to.p f218207f;

    /* renamed from: g */
    public long f218208g;

    /* renamed from: h */
    public long f218209h;

    /* renamed from: i */
    public ve2.f f218210i;

    /* renamed from: m */
    public boolean f218211m;

    /* renamed from: n */
    public to.o f218212n;

    /* renamed from: o */
    public long f218213o;

    /* renamed from: p */
    public float f218214p;

    /* renamed from: q */
    public boolean f218215q;

    /* renamed from: r */
    public LinkedList f218216r;

    /* renamed from: s */
    public final e0 f218217s;

    static {
        vo.i iVarD = vo.d.d();
        iVarD.f385243c = 3;
        iVarD.f385248h = true;
        a20 a20Var = a20.f118939a;
        iVarD.f385241a = ((Number) ((o32.g) ((oh5.n) a20.f119185q6).getValue()).p()).intValue();
        iVarD.f385242b = vo.i.a(0);
        iVarD.f385254n = vo.i.a(0.0f);
        iVarD.f385255o = vo.i.a(0.0f);
        iVarD.f385244d = vo.i.a(6.0f);
        iVarD.f385245e = vo.i.a(24);
        iVarD.b(true);
    }

    public l0(View bulletView) {
        kotlin.jvm.internal.o.g(bulletView, "bulletView");
        this.f218205d = bulletView;
        vo.c cVar = new vo.c(null);
        cVar.f385220a = new f0(this);
        cVar.f385223d = g0.f218176a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((ArrayList) cVar.f385222c).add(new d1(context));
        cVar.f385221b = new h0(this, bulletView);
        cVar.f385224e = "FinderBullet";
        this.f218207f = new to.p(bulletView, new vo.d(cVar, null));
        this.f218208g = -1L;
        this.f218209h = -1L;
        this.f218214p = 1.0f;
        this.f218217s = new e0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(e32.l0 r30, java.lang.String r31, boolean r32, int r33, long r34, long r36, int r38, java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.l0.i(e32.l0, java.lang.String, boolean, int, long, long, int, java.lang.Object):void");
    }

    public final void a(List list, String str) {
        m2.j("FinderBulletManager", "addDanmaku: size = " + list.size() + ", source = " + str, null);
        to.p pVarC = c();
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                pVarC.a(arrayList, false);
                return;
            }
            c cVar = (c) it.next();
            uo.a aVarC = c().c(0, cVar);
            aVarC.f374538p = 3000;
            aVarC.f374528f = cVar.f218146a.getLong(3);
            LinkedList linkedList = this.f218216r;
            if (linkedList != null && linkedList.contains(Long.valueOf(cVar.f218146a.getLong(0)))) {
                z16 = true;
            }
            if (z16) {
                aVarC.f374541s = true;
            }
            arrayList.add(aVarC);
        }
    }

    public final void b(float f16, boolean z16) {
        this.f218214p = f16;
        int iA = d0.a(f218204t, !z16, f16);
        vo.d.d().f385241a = iA;
        m2.j("FinderBulletManager", "changeSpeed: duration=" + iA + ", ratio=" + f16 + ", isLandscape=" + z16, null);
        c().g();
    }

    public final to.p c() {
        to.p pVar = this.f218207f;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.o.o("danmakuManager");
        throw null;
    }

    public final r1 d() {
        r1 r1Var = this.f218206e;
        if (r1Var != null) {
            return r1Var;
        }
        kotlin.jvm.internal.o.o("feedObject");
        throw null;
    }

    public final boolean e() {
        return this.f218211m && this.f218206e != null;
    }

    public final void f(r1 feed, boolean z16, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(feed, "feed");
        al2 al2VarJ3 = null;
        m2.j("FinderBulletManager", "onAttach: id = " + ah0.v.t(feed.getItemId()) + "\uff0c this=" + hashCode(), null);
        g();
        this.f218211m = true;
        this.f218215q = z16;
        ve2.f fVar = new ve2.f();
        this.f218210i = fVar;
        this.f218206e = feed;
        this.f218216r = linkedList;
        e0 listener = this.f218217s;
        Context context = this.f218205d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.g(listener, "listener");
        fVar.f381296n = context;
        fVar.f381289d = feed;
        fVar.f381291f = listener;
        fVar.f381298p = linkedList;
        m2.j("FinderBulletLoader", "onAttach " + feed + ' ' + listener.hashCode() + ' ' + linkedList, null);
        j1.d().a(8560, fVar);
        int length = fVar.f381297o.length;
        for (int i16 = 0; i16 < length; i16++) {
            fVar.f381297o[i16] = 0;
        }
        ve2.f fVar2 = this.f218210i;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("bulletLoader");
            throw null;
        }
        if (fVar2.c().K1()) {
            fVar2.f381295m = true;
            FinderItem feedObject = fVar2.c().getFeedObject();
            Context context2 = fVar2.f381296n;
            if (context2 != null) {
                jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                if (jzVar != null) {
                    al2VarJ3 = jzVar.J3();
                }
            }
            j1.d().g(new f32.c(feedObject, 0L, null, al2VarJ3, 0, fVar2.f381298p, 6, null));
        }
        to.o oVar = this.f218212n;
        if (oVar != null) {
            c().f366092d.K = oVar;
        }
        c().f366092d.f366079u = false;
        if (feed.M1(this.f218215q)) {
            if (this.f218208g >= 0) {
                c().j(0L);
            }
            if (!((ArrayList) d().f355563h).isEmpty()) {
                a(d().f355563h, "onAttach");
            }
        }
        this.f218214p = 1.0f;
        j1.d().a(7143, this);
    }

    public final void g() {
        if (e()) {
            this.f218211m = false;
            this.f218208g = -1L;
            m2.j("FinderBulletManager", "onDetach: id = " + ah0.v.t(d().getFeedObject().getId()) + "\uff0c this=" + hashCode(), null);
            c().i();
            ve2.f fVar = this.f218210i;
            if (fVar == null) {
                kotlin.jvm.internal.o.o("bulletLoader");
                throw null;
            }
            fVar.f381296n = null;
            StringBuilder sb6 = new StringBuilder("onDetach ");
            sb6.append(fVar.c());
            sb6.append(' ');
            ve2.a aVar = fVar.f381291f;
            sb6.append(aVar != null ? aVar.hashCode() : 0);
            m2.j("FinderBulletLoader", sb6.toString(), null);
            j1.d().s(8560, fVar);
            j1.d().s(7143, this);
            this.f218213o = 0L;
        }
    }

    public final void h() {
        if (e()) {
            m2.j("FinderBulletManager", "pause: id = ".concat(ah0.v.t(d().getItemId())), null);
            if (c().f()) {
                c().h(false);
            }
        }
    }

    public final void j(long j16, boolean z16) {
        if (e() && !c().f() && d().M1(this.f218215q)) {
            m2.j("FinderBulletManager", "restart: timeStamp = " + j16 + ", id = " + ah0.v.t(d().getItemId()), null);
            a(d().f355563h, "restart");
            c().j(j16);
            if (z16) {
                c().h(false);
            }
        }
    }

    public final void k() {
        if (e()) {
            m2.j("FinderBulletManager", "resume: id = ".concat(ah0.v.t(d().getItemId())), null);
            if (c().f()) {
                return;
            }
            c().f366092d.L.b(2);
        }
    }

    public final void l(int i16) {
        long j16 = i16 * 1000;
        if (!e()) {
            m2.j("FinderBulletManager", "no attach seek seek: timeStamp = " + i16, null);
            this.f218208g = j16;
            return;
        }
        m2.j("FinderBulletManager", "seek: timeStamp = " + i16 + ", isAttached=" + this.f218211m + ", id = " + ah0.v.t(d().getItemId()), null);
        to.w wVar = c().f366092d.L;
        Long lValueOf = Long.valueOf(j16);
        wVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.obj = lValueOf;
        if (wVar.a()) {
            wVar.f366104a.sendMessage(messageObtain);
        }
        if (j16 < this.f218208g) {
            this.f218208g = j16;
            to.l lVar = c().f366092d.f366070i;
            if (lVar != null) {
                lVar.b();
            }
            a(d().f355563h, "seek");
        }
    }

    public final void m(int i16, boolean z16) {
        vo.i iVarD = vo.d.d();
        iVarD.f385243c = i16;
        iVarD.b(z16);
        iVarD.f385241a = d0.a(f218204t, z16, this.f218214p);
        m2.j("FinderBulletManager", "setDanmakuRow: rowCount=" + iVarD.f385243c + ", isVertical=" + z16 + ", duration=" + iVarD.f385241a + ", playSpeedRatio=" + this.f218214p, null);
        c().g();
    }

    public final void n(long j16, long j17) {
        if (e()) {
            ah0.v.t(d().getItemId());
            if (this.f218208g == -1 && d().M1(this.f218215q)) {
                c().j(j16);
            }
            this.f218208g = j16;
            this.f218209h = j17;
            ve2.f fVar = this.f218210i;
            if (fVar != null) {
                ah0.v.T(0L, new ve2.b(fVar, j17, j16));
            } else {
                kotlin.jvm.internal.o.o("bulletLoader");
                throw null;
            }
        }
    }

    public final void o() {
        if (e()) {
            m2.j("FinderBulletManager", "stop: id = ".concat(ah0.v.t(d().getItemId())), null);
            to.j jVar = c().f366092d;
            m2.j(jVar.f366065d, "clearDrawingCache()", null);
            jVar.L.b(11);
            to.j jVar2 = c().f366092d;
            jVar2.L.b(9);
            to.l lVar = jVar2.f366070i;
            if (lVar != null) {
                lVar.b();
            }
            c().f366092d.n();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r8, int r9, java.lang.String r10, com.tencent.mm.modelbase.n1 r11) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.l0.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
