package wf1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.y;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.r6;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import kotlin.coroutines.Continuation;
import nt0.kc;
import nt0.w1;
import rg0.j1;
import rt.a0;
import rt.b0;
import wk5.n0;

@cv4.b
/* loaded from: classes13.dex */
public final class p extends bv4.w implements b0 {

    /* renamed from: d */
    public long f391577d;

    /* renamed from: e */
    public final oh5.g f391578e = oh5.h.a(d.f391548d);

    /* renamed from: f */
    public final oh5.g f391579f = oh5.h.a(e.f391549d);

    /* renamed from: g */
    public final oh5.g f391580g = oh5.h.a(h.f391553d);

    /* renamed from: h */
    public final oh5.g f391581h = oh5.h.a(g.f391552d);

    public final String Ba() {
        return "AvatarImageLoader@" + (System.currentTimeMillis() % 4);
    }

    public String Ca(String str, float f16) {
        pe0.k kVar = new pe0.k(156, 156);
        kVar.f326714d = f16;
        return ma(str, 0, kVar);
    }

    public r6 Fa(String str) throws NoSuchAlgorithmException {
        byte[] bytes;
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        String strG = rj.k.g(bytes);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((String) ((oh5.n) this.f391580g).getValue());
        kotlin.jvm.internal.o.d(strG);
        String strSubstring = strG.substring(0, 2);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append('/');
        String strSubstring2 = strG.substring(2, 4);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        sb6.append('/');
        sb6.append(strG);
        sb6.append('/');
        r6 r6Var = new r6(sb6.toString());
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var;
    }

    public boolean Ia(String str) {
        if (str == null || !eo.h.c(28) || kotlin.jvm.internal.o.b(str, w1.s())) {
            return false;
        }
        return !n0.y(str, "@", false) || d3.E4(str) || d3.d4(str) || d3.u4(str);
    }

    public void Ka(String str, Map map) {
        LifecycleScope lifecycleScope;
        if (Ia(str)) {
            m2.j("MicroMsg.AvatarImageLoaderFeatureService", "javaTriggerUpdate " + str, null);
            rg0.b bVar = j1.b().f345549g;
            if (bVar == null || (lifecycleScope = bVar.f345451e) == null) {
                return;
            }
            us4.i.d(lifecycleScope, null, new i(str, map, null), 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ma(java.lang.String r9, kotlin.coroutines.Continuation r10) throws java.security.NoSuchAlgorithmException {
        /*
            r8 = this;
            boolean r0 = r10 instanceof wf1.j
            if (r0 == 0) goto L13
            r0 = r10
            wf1.j r0 = (wf1.j) r0
            int r1 = r0.f391559f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f391559f = r1
            goto L18
        L13:
            wf1.j r0 = new wf1.j
            r0.<init>(r8, r10)
        L18:
            r7 = r0
            java.lang.Object r10 = r7.f391557d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f391559f
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb8
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 0
            if (r9 == 0) goto L40
            boolean r1 = wk5.n0.K(r9)
            if (r1 == 0) goto L3e
            goto L40
        L3e:
            r1 = r10
            goto L41
        L40:
            r1 = r2
        L41:
            if (r1 == 0) goto L45
            r9 = 0
            return r9
        L45:
            r1 = 7
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.Class<yf1.h> r3 = yf1.h.class
            r1[r10] = r3
            java.lang.Class<yf1.a> r10 = yf1.a.class
            r1[r2] = r10
            r10 = 2
            java.lang.Class<yf1.a0> r3 = yf1.a0.class
            r1[r10] = r3
            r10 = 3
            java.lang.Class<yf1.j> r3 = yf1.j.class
            r1[r10] = r3
            r10 = 4
            java.lang.Class<yf1.u> r3 = yf1.u.class
            r1[r10] = r3
            r10 = 5
            java.lang.Class<yf1.d0> r3 = yf1.d0.class
            r1[r10] = r3
            r10 = 6
            java.lang.Class<yf1.w> r3 = yf1.w.class
            r1[r10] = r3
            java.util.List r10 = ph5.c0.k(r1)
            pe0.k r1 = new pe0.k
            r3 = 1080(0x438, float:1.513E-42)
            r1.<init>(r3, r3)
            java.lang.String r1 = r8.ma(r9, r2, r1)
            java.lang.Class<rt.b0> r3 = rt.b0.class
            bv4.m r3 = bv4.n0.c(r3)
            rt.b0 r3 = (rt.b0) r3
            wf1.p r3 = (wf1.p) r3
            com.tencent.mm.vfs.r6 r3 = r3.Fa(r9)
            ct4.z r4 = new ct4.z
            r4.<init>()
            java.lang.String r5 = "Common_ImageKey"
            r4.l(r5, r1)
            java.lang.String r1 = "Common_TempFolder"
            r4.l(r1, r3)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r2)
            java.lang.String r3 = "Avatar_HdFlag"
            r4.l(r3, r1)
            java.lang.String r1 = "Avatar_Username"
            r4.l(r1, r9)
            ct4.k r1 = ct4.r.f205992o
            java.lang.String r9 = r8.Ba()
            r5 = 30000(0x7530, double:1.4822E-319)
            r7.f391559f = r2
            r2 = r10
            r3 = r4
            r4 = r9
            java.lang.Object r10 = r1.a(r2, r3, r4, r5, r7)
            if (r10 != r0) goto Lb8
            return r0
        Lb8:
            ct4.x r10 = (ct4.x) r10
            ct4.z r9 = r10.f206005b
            java.lang.String r10 = "Avatar_HdImgPath"
            java.lang.String r0 = ""
            java.lang.String r9 = r9.j(r10, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wf1.p.Ma(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object Na(String str, Continuation continuation) {
        ((com.tencent.mm.feature.avatar.w) ((a0) bv4.n0.c(a0.class))).getClass();
        q0 q0VarQ0 = b1.ma().q0(str);
        if (q0VarQ0 != null) {
            return q0VarQ0.c();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Pa(java.lang.String r11, java.lang.String r12, float r13, kotlin.coroutines.Continuation r14) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wf1.p.Pa(java.lang.String, java.lang.String, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ra(java.lang.String r11, java.lang.String r12, float r13, java.util.Map r14, kotlin.coroutines.Continuation r15) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wf1.p.Ra(java.lang.String, java.lang.String, float, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object Sa(String str, Continuation continuation) {
        ((com.tencent.mm.feature.avatar.w) ((a0) bv4.n0.c(a0.class))).getClass();
        q0 q0VarQ0 = b1.ma().q0(str);
        if (q0VarQ0 != null) {
            return q0VarQ0.d();
        }
        return null;
    }

    public void Ta(String str) {
        if (str == null || n0.K(str)) {
            return;
        }
        b1.da().getClass();
        rj.j jVar = y.f66467d.f66316a;
        if (jVar != null) {
            ((on0.f) jVar).remove(str);
        } else {
            ul.n.d(ul.n.b("avatar_cache"), str);
        }
    }

    public void aa(w callbackApi) {
        kotlin.jvm.internal.o.g(callbackApi, "callbackApi");
        ah0.v.N("notifyAvatarCallback", new f(this, callbackApi));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object cb(java.lang.String r11, java.lang.String r12, float r13, java.util.Map r14, kotlin.coroutines.Continuation r15) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wf1.p.cb(java.lang.String, java.lang.String, float, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void da(ImageView imageView, String str) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        fa(imageView, str, null, 0.1f);
    }

    public void fa(ImageView imageView, String str, String str2, float f16) {
        LifecycleScope lifecycleScope;
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if ((str == null || n0.K(str)) || (lifecycleScope = j1.b().f345549g.f345451e) == null) {
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof xf1.e) {
            xf1.e.c((xf1.e) drawable, lifecycleScope, str, f16, false, str2, 8, null);
            imageView.invalidate();
        } else {
            xf1.e eVar = new xf1.e(lifecycleScope, str, f16, false, str2, 8, null);
            aa(eVar);
            imageView.setImageDrawable(eVar);
        }
    }

    public void ga(ImageView imageView, String str) {
        LifecycleScope lifecycleScope;
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if ((str == null || n0.K(str)) || (lifecycleScope = j1.b().f345549g.f345451e) == null) {
            return;
        }
        if (this.f391577d == 0) {
            this.f391577d = kc.c();
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof xf1.e) {
            if (kc.c() - this.f391577d > 30000) {
                xf1.e.c((xf1.e) drawable, lifecycleScope, str, 0.1f, false, null, 24, null);
            } else {
                xf1.e.c((xf1.e) drawable, lifecycleScope, str, 0.1f, true, null, 16, null);
            }
            imageView.invalidate();
            return;
        }
        if (kc.c() - this.f391577d > 30000) {
            xf1.e eVar = new xf1.e(lifecycleScope, str, 0.1f, false, null, 24, null);
            aa(eVar);
            imageView.setImageDrawable(eVar);
        } else {
            xf1.e eVar2 = new xf1.e(lifecycleScope, str, 0.1f, true, null, 16, null);
            aa(eVar2);
            imageView.setImageDrawable(eVar2);
        }
    }

    public void hb(String str, Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        if (str == null || n0.K(str)) {
            return;
        }
        b1.da().p(str, bitmap);
    }

    public String ma(String str, int i16, pe0.k options) {
        kotlin.jvm.internal.o.g(options, "options");
        return "key_" + str + '_' + i16 + '_' + options.f326714d + '_' + options.f326713c;
    }

    public Bitmap sa(float f16) {
        boolean z16 = f16 == 0.1f;
        oh5.g gVar = this.f391578e;
        if (z16) {
            Bitmap bitmap = (Bitmap) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(bitmap, "<get-_defaultAvatarBitmap>(...)");
            return bitmap;
        }
        if (f16 == 0.5f) {
            Bitmap bitmap2 = (Bitmap) ((oh5.n) this.f391579f).getValue();
            kotlin.jvm.internal.o.f(bitmap2, "<get-_defaultRoundAvatarBitmap>(...)");
            return bitmap2;
        }
        Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0((Bitmap) ((oh5.n) gVar).getValue(), false, f16 * ((Bitmap) ((oh5.n) gVar).getValue()).getWidth());
        kotlin.jvm.internal.o.f(bitmapO0, "getRoundedCornerBitmap(...)");
        return bitmapO0;
    }

    public Bitmap ya(String str) {
        if (str == null || n0.K(str)) {
            return null;
        }
        return b1.da().i(str);
    }
}
