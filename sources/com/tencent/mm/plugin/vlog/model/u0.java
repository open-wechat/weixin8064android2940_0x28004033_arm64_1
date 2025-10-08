package com.tencent.mm.plugin.vlog.model;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class u0 implements c65.a {

    /* renamed from: h, reason: collision with root package name */
    public boolean f165662h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f165663i;

    /* renamed from: m, reason: collision with root package name */
    public int f165664m;

    /* renamed from: n, reason: collision with root package name */
    public int f165665n;

    /* renamed from: r, reason: collision with root package name */
    public long f165669r;

    /* renamed from: x, reason: collision with root package name */
    public i1 f165675x;

    /* renamed from: y, reason: collision with root package name */
    public long f165676y;

    /* renamed from: z, reason: collision with root package name */
    public long f165677z;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f165658d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f165659e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f165660f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f165661g = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public float f165666o = vc4.c.f380935a.c();

    /* renamed from: p, reason: collision with root package name */
    public final RectF f165667p = new RectF();

    /* renamed from: q, reason: collision with root package name */
    public final RectF f165668q = new RectF();

    /* renamed from: s, reason: collision with root package name */
    public final k1 f165670s = new k1();

    /* renamed from: t, reason: collision with root package name */
    public h1 f165671t = new h1(ph5.p0.f327427d);

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f165672u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public int f165673v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f165674w = -1;
    public float A = 1.0f;
    public final w0 B = new w0(0, 0);

    public final void a(h1 refComposition, boolean z16) {
        kotlin.jvm.internal.o.g(refComposition, "refComposition");
        ArrayList arrayList = refComposition.f165526c;
        l65.i iVar = l65.j.f296185v;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int i16 = ((i1) obj).f165546b;
            boolean z17 = true;
            if (i16 != 2 && i16 != 1) {
                z17 = false;
            }
            if (z17) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((i1) it.next()).f165556l);
        }
        iVar.a(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        h1 h1Var = new h1(arrayList4);
        this.f165671t = h1Var;
        if (z16) {
            h1Var.r(this.f165669r);
        }
        h1 h1Var2 = this.f165671t;
        kb4.g gVar = kb4.g.f288272a;
        h1Var2.q(kb4.g.f288277f);
        this.f165671t.u(this.f165664m, this.f165665n);
    }

    public final void b() {
        this.f165673v = -1;
        LinkedList linkedList = this.f165672u;
        linkedList.clear();
        linkedList.addAll(this.f165661g);
        h1 h1Var = new h1(linkedList);
        this.f165671t = h1Var;
        h1Var.r(this.f165669r);
        h1 h1Var2 = this.f165671t;
        kb4.g gVar = kb4.g.f288272a;
        h1Var2.q(kb4.g.f288277f);
        this.f165671t.u(this.f165664m, this.f165665n);
    }

    public final void c(List trackList, List list) {
        Object next;
        kotlin.jvm.internal.o.g(trackList, "trackList");
        l65.i iVar = l65.j.f296185v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : trackList) {
            int i16 = ((i1) obj).f165546b;
            boolean z16 = true;
            if (i16 != 2 && i16 != 1) {
                z16 = false;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((i1) it.next()).f165556l);
        }
        iVar.a(arrayList2);
        Iterator it5 = trackList.iterator();
        ArrayList arrayList3 = null;
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                long j16 = ((i1) next).f165556l.f296190e;
                do {
                    Object next2 = it5.next();
                    long j17 = ((i1) next2).f165556l.f296190e;
                    if (j16 < j17) {
                        next = next2;
                        j16 = j17;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        i1 i1Var = (i1) next;
        long j18 = i1Var != null ? i1Var.f165556l.f296190e : Database.DictDefaultMatchValue;
        if (list != null) {
            arrayList3 = new ArrayList(ph5.d0.q(list, 10));
            for (Iterator it6 = list.iterator(); it6.hasNext(); it6 = it6) {
                oh5.o oVar = (oh5.o) it6.next();
                String str = (String) oVar.f319915d;
                long jLongValue = ((Number) oVar.f319916e).longValue();
                long jLongValue2 = ((Number) oVar.f319917f).longValue();
                i1 i1Var2 = new i1(str, 3, 0, 4, null);
                l65.j jVar = i1Var2.f165556l;
                jVar.c(jLongValue);
                i1Var2.a(Math.min(jLongValue2, j18));
                i1Var2.d(0L);
                i1Var2.c(jLongValue2 - jLongValue);
                jVar.f(3.0f);
                arrayList3.add(i1Var2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(trackList);
        if (arrayList3 != null) {
            arrayList4.addAll(arrayList3);
        }
        h1 h1Var = new h1(arrayList4);
        this.f165671t = h1Var;
        h1Var.r(this.f165669r);
        this.f165671t.q(kb4.g.f288277f);
        this.f165671t.u(this.f165664m, this.f165665n);
    }

    public final i1 d() {
        return this.f165675x;
    }

    @Override // c65.a
    public void dead() {
        k1 k1Var = this.f165670s;
        k1Var.getClass();
        rg0.j1.d().s(1469, k1Var);
        rg0.j1.d().s(2972, k1Var);
    }

    public final void e(int i16) {
        m2.j("MicroMsg.MultiMediaModel", "editTrack index:" + i16, null);
        this.f165674w = i16;
        long j16 = this.f165671t.j();
        w0 w0Var = this.B;
        w0Var.f165706a = j16;
        w0Var.f165707b = this.f165671t.h();
        int i17 = this.f165674w;
        if (i17 >= 0) {
            LinkedList linkedList = this.f165672u;
            if (i17 < linkedList.size()) {
                Object obj = linkedList.get(this.f165674w);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                i1 i1Var = (i1) obj;
                this.f165675x = i1Var;
                l65.j jVar = i1Var.f165556l;
                this.f165676y = jVar.f296191f;
                this.f165677z = jVar.f296192g;
                this.A = jVar.f296193h;
                i1 i1Var2 = new i1(i1Var.f165545a, i1Var.f165546b, 0, 4, null);
                l65.j jVar2 = i1Var.f165556l;
                i1Var2.c(jVar2.f296195j);
                i1Var2.a((long) (jVar2.f296195j / jVar2.f296193h));
                i1Var2.b(jVar2.f296193h);
                i1Var2.f165550f = i1Var.f165550f;
                i1Var2.f165551g = i1Var.f165551g;
                y yVar = i1Var2.f165553i;
                Rect rect = yVar.f165713b;
                y yVar2 = i1Var.f165553i;
                rect.set(yVar2.f165713b);
                yVar.f165715d.set(yVar2.f165715d);
                yVar.f165714c.set(yVar2.f165714c);
                yVar.f165712a.set(yVar2.f165712a);
                l65.j jVar3 = i1Var2.f165556l;
                jVar3.f296199n.set(jVar2.f296199n);
                jVar3.g();
                h1 h1Var = new h1(ph5.b0.c(i1Var2));
                this.f165671t = h1Var;
                h1Var.u(this.f165664m, this.f165665n);
                this.f165671t.q(kb4.g.f288277f);
                h1 h1Var2 = this.f165671t;
                float f16 = this.f165676y;
                float f17 = this.A;
                h1Var2.s((long) (f16 / f17), (long) (this.f165677z / f17));
            }
        }
    }

    public final void g(int i16, long j16, long j17) {
        m2.j("MicroMsg.MultiMediaModel", "editTrack editIndex:" + i16 + ", start:" + j16 + ", end:" + j17, null);
        LinkedList linkedList = this.f165672u;
        if (i16 >= 0 && i16 < linkedList.size()) {
            Object obj = linkedList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            i1 i1Var = (i1) obj;
            if (j16 >= 0 && j17 >= 0) {
                i1Var.d(j16);
                i1Var.c(j17);
            }
            l65.i iVar = l65.j.f296185v;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((i1) it.next()).f165556l);
            }
            iVar.a(arrayList);
        }
        h1 h1Var = new h1(linkedList);
        this.f165671t = h1Var;
        h1Var.r(this.f165669r);
        this.f165671t.q(kb4.g.f288277f);
        this.f165671t.u(this.f165664m, this.f165665n);
    }

    public final void j(boolean z16, long j16, long j17, int i16, int i17, boolean z17) {
        m2.j("MicroMsg.MultiMediaModel", "endEditTrack editIndex:" + this.f165674w + ", confirm:" + z16 + ", start:" + j16 + ", end:" + j17, null);
        int i18 = this.f165674w;
        LinkedList linkedList = this.f165672u;
        if (i18 >= 0 && i18 < linkedList.size()) {
            Object obj = linkedList.get(this.f165674w);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            i1 i1Var = (i1) obj;
            MediaEditReportInfo.EditItem editItem = i1Var.f165555k;
            editItem.clickEditCount++;
            editItem.durationCutCount += i16;
            editItem.durationScrollCount += i17;
            l65.j jVar = i1Var.f165556l;
            if (!z16 || j16 < 0 || j17 < 0) {
                i1Var.d(this.f165676y);
                i1Var.c(this.f165677z);
            } else {
                i1Var.d((long) (j16 * jVar.f296193h));
                i1Var.c((long) (j17 * jVar.f296193h));
            }
            i1Var.f165555k.targetDuration = (long) ((jVar.f296192g - jVar.f296191f) / jVar.f296193h);
            if (z17) {
                this.f165675x = null;
                this.f165674w = -1;
            }
            l65.i iVar = l65.j.f296185v;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((i1) it.next()).f165556l);
            }
            iVar.a(arrayList);
        }
        h1 h1Var = new h1(linkedList);
        this.f165671t = h1Var;
        h1Var.r(this.f165669r);
        this.f165671t.q(kb4.g.f288277f);
        this.f165671t.u(this.f165664m, this.f165665n);
    }

    public final boolean p() {
        return this.f165673v >= 0;
    }

    public final Rect q() {
        return ((i1) this.f165661g.getFirst()).f165553i.f165715d;
    }

    public final void r(float f16) {
        i1 i1Var = this.f165675x;
        if (i1Var != null) {
            i1Var.b(f16);
            i1Var.f165556l.g();
        }
        i1 i1Var2 = (i1) ph5.n0.X(this.f165671t.f165526c);
        if (i1Var2 != null) {
            i1Var2.b(f16);
            l65.j jVar = i1Var2.f165556l;
            jVar.g();
            this.f165671t.s(jVar.f296189d, jVar.f296190e);
        }
    }

    public final void v(RectF maxVisibleRect, boolean z16) {
        kotlin.jvm.internal.o.g(maxVisibleRect, "maxVisibleRect");
        this.f165668q.set(maxVisibleRect);
        RectF rectF = this.f165667p;
        rectF.set(maxVisibleRect);
        if (z16) {
            rectF.inset(0.0f, (maxVisibleRect.height() - (maxVisibleRect.width() * this.f165666o)) / 2);
        }
    }

    public final void w(int i16, int i17) {
        k1 k1Var = this.f165670s;
        k1Var.getClass();
        m2.j("MicroMsg.VLogDataManager", "setPreviewSize, width:" + i16 + ", " + i17, null);
        k1Var.getClass();
        k1Var.getClass();
    }

    public final void x(boolean z16, Size screenSize) {
        int iWidth;
        int iHeight;
        kotlin.jvm.internal.o.g(screenSize, "screenSize");
        Rect rect = new Rect();
        int i16 = 0;
        for (Object obj : this.f165661g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            i1 i1Var = (i1) obj;
            y yVar = i1Var.f165553i;
            float f16 = i1Var.f165551g / i1Var.f165550f;
            if (i16 == 0) {
                iWidth = screenSize.getWidth();
                iHeight = screenSize.getHeight();
            } else {
                iWidth = rect.width();
                iHeight = rect.height();
            }
            float f17 = iHeight;
            float f18 = iWidth;
            float f19 = f17 / f18;
            if (!(i16 == 0 && z16) && (i16 == 0 || f16 <= f19)) {
                float f26 = f17 / f16;
                float f27 = (f18 - f26) / 2;
                yVar.f165715d.set((int) f27, 0, (int) (f26 + f27), iHeight);
            } else {
                float f28 = f18 * f16;
                float f29 = (f17 - f28) / 2;
                yVar.f165715d.set(0, (int) f29, iWidth, (int) (f28 + f29));
            }
            if (i16 == 0) {
                Rect rect2 = yVar.f165715d;
                if (screenSize.getWidth() * screenSize.getHeight() < rect2.width() * rect2.height()) {
                    rect.set(0, 0, screenSize.getWidth(), screenSize.getHeight());
                } else {
                    rect.set(rect2);
                }
            }
            q0.b(yVar.f165712a, new RectF(0.0f, 0.0f, i1Var.f165550f, i1Var.f165551g), new RectF(rect));
            float fA = q0.a(yVar.f165712a);
            yVar.f165716e = fA;
            yVar.f165717f = 5.0f * fA;
            yVar.f165718g = fA * 0.25f;
            i1Var.f165556l.f296201p = true;
            i16 = i17;
        }
    }

    public final void y() {
        for (i1 i1Var : this.f165661g) {
            y yVar = i1Var.f165553i;
            boolean zIsIdentity = yVar.f165712a.isIdentity();
            l65.j jVar = i1Var.f165556l;
            if (zIsIdentity) {
                float f16 = (i1Var.f165551g * 1.0f) / i1Var.f165550f;
                RectF rectF = this.f165667p;
                Rect rect = yVar.f165715d;
                rectF.round(rect);
                if (f16 > rectF.height() / rectF.width()) {
                    float fWidth = ((i1Var.f165551g * ((rectF.width() * 1.0f) / i1Var.f165550f)) - rectF.height()) / 2;
                    rect.top = (int) (rectF.top - fWidth);
                    rect.bottom = (int) (rectF.bottom + fWidth);
                } else {
                    float fHeight = ((i1Var.f165550f * ((rectF.height() * 1.0f) / i1Var.f165551g)) - rectF.width()) / 2;
                    rect.left = (int) (rectF.left - fHeight);
                    rect.right = (int) (rectF.right + fHeight);
                }
                rectF.round(yVar.f165713b);
                Matrix matrix = yVar.f165712a;
                q0.b(matrix, new RectF(0.0f, 0.0f, i1Var.f165550f, i1Var.f165551g), new RectF(rect));
                RectF rectF2 = this.f165668q;
                rect.offset(-((int) rectF2.left), -((int) rectF2.top));
                jVar.f296199n.set(rect);
                float fA = q0.a(matrix);
                yVar.f165716e = fA;
                yVar.f165717f = 5.0f * fA;
                yVar.f165718g = fA * 0.25f;
            }
            jVar.f296201p = true;
        }
    }
}
