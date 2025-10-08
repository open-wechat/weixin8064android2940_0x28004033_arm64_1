package hp2;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import oe2.a4;
import oe2.l1;
import oe2.o1;
import oe2.p1;
import wq4.bb2;
import wq4.q04;

/* loaded from: classes2.dex */
public abstract class e implements n {

    /* renamed from: d */
    public final Context f264162d;

    /* renamed from: e */
    public Bundle f264163e;

    /* renamed from: f */
    public bb2 f264164f;

    /* renamed from: g */
    public int f264165g;

    /* renamed from: h */
    public int f264166h;

    /* renamed from: i */
    public final oh5.g f264167i;

    /* renamed from: m */
    public final ArrayList f264168m;

    /* renamed from: n */
    public boolean f264169n;

    /* renamed from: o */
    public boolean f264170o;

    public e(Context activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f264162d = activity;
        this.f264167i = oh5.h.a(new d(activity));
        this.f264168m = new ArrayList();
    }

    public abstract boolean c();

    public void d() {
        i();
    }

    public List e(boolean z16) {
        return new LinkedList();
    }

    public final o f() {
        return (o) ((oh5.n) this.f264167i).getValue();
    }

    public abstract oh5.l g();

    public void h(q04 mediaObj) {
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        Object l1Var = (mediaObj.getInteger(2) != 4 || x8.K0(mediaObj.getString(16))) ? new l1(mediaObj, f40.f119622f, null, null, 12, null) : new a4(mediaObj, f40.f119621e, null, 4, null);
        p1 p1Var = p1.f319052a;
        gj0.c cVarA = p1Var.e().a(l1Var);
        cVarA.h(p1Var.h(o1.f319025d));
        cVarA.f247285d = new b(this);
        cVarA.a();
    }

    public void i() {
        qm2.m mVar = qm2.m.f338112a;
        if (mVar.b() || mVar.a()) {
            ArrayList arrayList = this.f264168m;
            if (!arrayList.isEmpty()) {
                if (mVar.b() || mVar.a()) {
                    m2.j("LogPost.FinderPostSpeedUpManager", "[cancelSpeedUp]", null);
                    qm2.e.f338087a.d(arrayList);
                    qm2.j.f338101a.e(arrayList, true);
                }
                arrayList.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            r11 = this;
            qm2.m r0 = qm2.m.f338112a
            boolean r1 = r0.b()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L13
            boolean r1 = r0.a()
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = r2
            goto L14
        L13:
            r1 = r3
        L14:
            if (r1 == 0) goto Le4
            java.util.ArrayList r5 = r11.f264168m
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto Le4
            java.util.List r1 = r11.e(r3)
            boolean r4 = r1.isEmpty()
            r4 = r4 ^ r3
            if (r4 == 0) goto Le4
            r5.addAll(r1)
            java.lang.String r1 = "context"
            android.content.Context r4 = r11.f264162d
            kotlin.jvm.internal.o.g(r4, r1)
            d05.z r1 = d05.z.f207384a
            boolean r6 = r4 instanceof androidx.appcompat.app.AppCompatActivity
            if (r6 == 0) goto Ld8
            androidx.appcompat.app.AppCompatActivity r4 = (androidx.appcompat.app.AppCompatActivity) r4
            d05.v r1 = r1.a(r4)
            java.lang.Class<vi2.a5> r4 = vi2.a5.class
            androidx.lifecycle.c1 r1 = r1.a(r4)
            vi2.a5 r1 = (vi2.a5) r1
            java.lang.String r1 = r1.f382190m
            qm2.j r4 = qm2.j.f338101a
            wq4.bb2 r4 = r11.f264164f
            r10 = 0
            if (r4 == 0) goto L56
            r6 = 5
            java.lang.String r4 = r4.getString(r6)
            goto L57
        L56:
            r4 = r10
        L57:
            if (r4 == 0) goto L66
            java.lang.String r6 = "http"
            boolean r6 = wk5.i0.w(r4, r6, r3)
            r6 = r6 ^ r3
            if (r6 == 0) goto L63
            goto L64
        L63:
            r4 = r10
        L64:
            if (r4 != 0) goto L68
        L66:
            java.lang.String r4 = ""
        L68:
            r9 = r4
            int r1 = r1.length()
            if (r1 <= 0) goto L71
            r7 = r3
            goto L72
        L71:
            r7 = r2
        L72:
            hp2.o r1 = r11.f()
            boolean r8 = r1.f264215p
            hp2.o r1 = r11.f()
            wq4.vt2 r6 = r1.P
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[startSpeedUp] isAdvancedProcess:"
            r1.<init>(r3)
            boolean r3 = r0.b()
            r1.append(r3)
            java.lang.String r3 = " isAdvancedCdnUpload:"
            r1.append(r3)
            boolean r3 = r0.a()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "LogPost.FinderPostSpeedUpManager"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r10)
            boolean r1 = r0.b()
            if (r1 != 0) goto Lb3
            boolean r0 = r0.a()
            if (r0 != 0) goto Lb3
            java.lang.String r0 = "[startSpeedUp] disable"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r10)
            goto Le4
        Lb3:
            java.lang.Class<zj0.h0> r0 = zj0.h0.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r1 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            zj0.h0 r0 = (zj0.h0) r0
            js0.m0 r0 = (js0.m0) r0
            boolean r0 = r0.Ca(r2)
            if (r0 != 0) goto Lce
            java.lang.String r0 = "[startSpeedUp] old publisher not support"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r10)
            goto Le4
        Lce:
            qm2.l r0 = new qm2.l
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            ah0.v.J(r10, r0)
            goto Le4
        Ld8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.e.j():void");
    }

    public abstract void k();

    public void l(Bitmap thumb) {
        kotlin.jvm.internal.o.g(thumb, "thumb");
    }
}
