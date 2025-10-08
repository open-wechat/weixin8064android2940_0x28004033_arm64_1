package ew4;

import android.app.Activity;
import android.view.MenuItem;
import android.view.ViewGroup;
import l0.f0;
import l0.p;
import l0.r;

/* loaded from: classes12.dex */
public class e extends b implements f0, p {

    /* renamed from: h, reason: collision with root package name */
    public r f224410h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f224411i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f224412m;

    /* renamed from: n, reason: collision with root package name */
    public final d f224413n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f224414o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f224415p;

    public e(Activity activity, d dVar) {
        super(activity);
        this.f224415p = new c(this);
        this.f224413n = dVar;
    }

    @Override // l0.f0
    public void a(r rVar, boolean z16) {
        d dVar = this.f224413n;
        if (dVar != null) {
            dVar.a(rVar, z16);
        }
    }

    @Override // l0.p
    public boolean b(r rVar, MenuItem menuItem) {
        d dVar = this.f224413n;
        if (dVar != null) {
            return dVar.b(rVar, menuItem);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    @Override // l0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(l0.r r6) {
        /*
            r5 = this;
            androidx.appcompat.app.b r0 = r5.f224406e
            r1 = 1
            if (r0 == 0) goto L52
            ew4.k r0 = (ew4.k) r0
            androidx.appcompat.widget.x0 r0 = r0.f224431e
            if (r0 == 0) goto L52
            androidx.appcompat.widget.z2 r0 = (androidx.appcompat.widget.z2) r0
            androidx.appcompat.widget.Toolbar r2 = r0.f5606a
            int r3 = r2.getVisibility()
            r4 = 0
            if (r3 != 0) goto L20
            androidx.appcompat.widget.ActionMenuView r2 = r2.f5337d
            if (r2 == 0) goto L20
            boolean r2 = r2.f5192y
            if (r2 == 0) goto L20
            r2 = r1
            goto L21
        L20:
            r2 = r4
        L21:
            if (r2 == 0) goto L52
            androidx.appcompat.widget.Toolbar r6 = r0.f5606a
            androidx.appcompat.widget.ActionMenuView r2 = r6.f5337d
            if (r2 == 0) goto L39
            androidx.appcompat.widget.q r2 = r2.f5193z
            if (r2 == 0) goto L35
            boolean r2 = r2.m()
            if (r2 == 0) goto L35
            r2 = r1
            goto L36
        L35:
            r2 = r4
        L36:
            if (r2 == 0) goto L39
            goto L3a
        L39:
            r1 = r4
        L3a:
            if (r1 == 0) goto L40
            r0.b()
            goto L55
        L40:
            int r0 = r6.getVisibility()
            if (r0 != 0) goto L55
            androidx.appcompat.widget.ActionMenuView r6 = r6.f5337d
            if (r6 == 0) goto L55
            androidx.appcompat.widget.q r6 = r6.f5193z
            if (r6 == 0) goto L55
            r6.o()
            goto L55
        L52:
            r6.c(r1)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ew4.e.c(l0.r):void");
    }

    @Override // l0.f0
    public boolean d(r rVar) {
        return false;
    }

    @Override // ew4.b
    public androidx.appcompat.app.b e() {
        if (!this.f224412m) {
            this.f224412m = true;
            if (!this.f224414o) {
                this.f224414o = true;
                ((c) this.f224415p).run();
            }
        }
        if (this.f224406e == null) {
            this.f224406e = new k(this.f224405d, this.f224411i, null);
        }
        return this.f224406e;
    }
}
