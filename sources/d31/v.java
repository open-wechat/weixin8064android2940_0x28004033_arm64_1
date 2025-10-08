package d31;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import iw1.d0;
import wk5.h0;

/* loaded from: classes8.dex */
public abstract class v {

    /* renamed from: b */
    public static final oh5.g f207736b = oh5.h.a(t.f207734d);

    /* renamed from: a */
    public Object f207737a;

    public final void a(Context context, String str) {
        new AlertDialog.Builder(context).setTitle("").setMessage(str).setNegativeButton("cancel", (DialogInterface.OnClickListener) null).setPositiveButton("restart", u.f207735d).show();
    }

    public d0 b() {
        return null;
    }

    public boolean c() {
        return true;
    }

    public String d() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f207737a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = r6.d()
            r1 = 0
            java.lang.String r2 = "WAGameDynamicConfig"
            if (r0 == 0) goto L36
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.String r4 = r6.d()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = r0.t(r3, r1)
            if (r0 != 0) goto L2a
            r0 = r1
            goto L2e
        L2a:
            java.lang.Object r0 = r6.g(r0)
        L2e:
            if (r0 == 0) goto L36
            java.lang.String r3 = "hit localstorage"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            goto L63
        L36:
            iw1.d0 r0 = r6.b()
            if (r0 == 0) goto L5f
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = r6.b()
            oy1.e r0 = (oy1.e) r0
            r4 = 1
            java.lang.String r5 = ""
            java.lang.String r0 = r0.Fa(r3, r5, r4)
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r6.g(r0)
            if (r0 == 0) goto L5f
            java.lang.String r3 = "hit ABTest"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            goto L63
        L5f:
            java.lang.Object r0 = r6.f()
        L63:
            r6.f207737a = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d31.v.e():java.lang.Object");
    }

    public abstract Object f();

    public abstract Object g(String str);

    public final Boolean h(String str) {
        if (str == null) {
            return null;
        }
        if ("true".contentEquals(str)) {
            return Boolean.TRUE;
        }
        if ("false".contentEquals(str)) {
            return Boolean.FALSE;
        }
        Integer numG = h0.g(str);
        if (numG == null) {
            return null;
        }
        if (numG.intValue() > 0) {
            return Boolean.TRUE;
        }
        if (numG.intValue() == 0 || numG.intValue() == -1) {
            return Boolean.FALSE;
        }
        throw new IllegalStateException("Ambiguity name");
    }
}
