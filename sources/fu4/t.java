package fu4;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.v1;
import fu4.t;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.f0;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes8.dex */
public final class t {

    /* renamed from: a */
    public static final t f233727a = new t();

    /* renamed from: b */
    public static final HashMap f233728b = new HashMap();

    /* renamed from: c */
    public static final String[] f233729c = {"LauncherUI", "ComposeUI", "AlbumPreviewUI", "MultiStageCitySelectUI", "FinderPostUI"};

    /* renamed from: d */
    public static final String f233730d = "MMKV_KEY_EXPT_PERMISSION_DIALOG";

    /* renamed from: e */
    public static final r4 f233731e = r4.H("MMKV_KEY_EXPT_VALUE");

    /* renamed from: f */
    public static final IListener f233732f;

    static {
        final b0 b0Var = b0.f50648d;
        f233732f = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.sensitive.ui.PermissionSwitchCheckUtil$listener$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExptChangeEvent event = (ExptChangeEvent) iEvent;
                o.g(event, "event");
                t.f233727a.g();
                return false;
            }
        };
    }

    public static final void a(t tVar, Activity activity, h0 h0Var, g0 g0Var, di5.a aVar) {
        tVar.getClass();
        v1 v1Var = new v1(activity);
        v1Var.i(false);
        View viewInflate = View.inflate(activity, R.layout.c9f, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        View viewFindViewById = roundedCornerFrameLayout.findViewById(R.id.aa1);
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.cu2);
        oj.o0(((TextView) roundedCornerFrameLayout.findViewById(R.id.obc)).getPaint(), 0.8f);
        if (g0Var != null) {
            g0 g0Var2 = g0.P;
            h0 h0Var2 = h0.IMAGE_LOCATION_DATA;
            if (g0Var == g0Var2 && (h0Var == h0Var2 || h0Var == h0.IMAGE_CONTENT_DATA)) {
                textView.setText(activity.getString(R.string.lnz));
            } else if (g0Var == g0.f439603n && h0Var == h0Var2) {
                textView.setText(activity.getString(R.string.n1b));
            } else {
                Object obj = zt4.i.f447426c.get(h0Var.f439632d);
                Object obj2 = zt4.i.f447427d.get(g0Var.f439616d);
                if (obj != null && obj2 != null) {
                    textView.setText(activity.getString(R.string.ivv, (String) obj, (String) obj2));
                }
            }
        } else {
            String str = (String) zt4.i.f447426c.get(h0Var.f439632d);
            if (str != null) {
                textView.setText(activity.getString(R.string.ivw, str));
            }
        }
        viewFindViewById.setOnClickListener(new m(v1Var));
        v1Var.f198628s = new n(aVar);
        v1Var.k(roundedCornerFrameLayout);
        v1Var.d(true);
        v1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(fu4.t r8, java.lang.String r9, di5.l r10, int r11, java.lang.Object r12) {
        /*
            r11 = r11 & 2
            r12 = 0
            if (r11 == 0) goto L6
            r10 = r12
        L6:
            r8.getClass()
            java.lang.String r8 = "methodName"
            kotlin.jvm.internal.o.g(r9, r8)
            boolean r8 = com.tencent.mm.sdk.platformtools.a3.m()
            r11 = 0
            if (r8 == 0) goto L17
            goto La7
        L17:
            java.util.HashMap r8 = yt4.p0.f439670a
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto La7
            zt4.b r0 = com.tencent.mm.sensitive.business.BusinessStackRecorder.f182699f
            java.lang.String r0 = r0.c()
            if (r0 == 0) goto La7
            r1 = 1
            yt4.h0[] r2 = yt4.h0.values()     // Catch: java.lang.IllegalArgumentException -> L40
            int r3 = r2.length     // Catch: java.lang.IllegalArgumentException -> L40
            r4 = r11
        L30:
            if (r4 >= r3) goto L40
            r5 = r2[r4]     // Catch: java.lang.IllegalArgumentException -> L40
            java.lang.String r6 = r5.f439632d     // Catch: java.lang.IllegalArgumentException -> L40
            boolean r6 = wk5.i0.n(r6, r8, r1)     // Catch: java.lang.IllegalArgumentException -> L40
            if (r6 == 0) goto L3d
            goto L41
        L3d:
            int r4 = r4 + 1
            goto L30
        L40:
            r5 = r12
        L41:
            yt4.g0[] r2 = yt4.g0.values()     // Catch: java.lang.IllegalArgumentException -> L57
            int r3 = r2.length     // Catch: java.lang.IllegalArgumentException -> L57
            r4 = r11
        L47:
            if (r4 >= r3) goto L57
            r6 = r2[r4]     // Catch: java.lang.IllegalArgumentException -> L57
            java.lang.String r7 = r6.f439616d     // Catch: java.lang.IllegalArgumentException -> L57
            boolean r7 = wk5.i0.n(r7, r0, r1)     // Catch: java.lang.IllegalArgumentException -> L57
            if (r7 == 0) goto L54
            goto L58
        L54:
            int r4 = r4 + 1
            goto L47
        L57:
            r6 = r12
        L58:
            if (r5 == 0) goto L78
            if (r6 == 0) goto L78
            fu4.t r2 = fu4.t.f233727a
            java.lang.Boolean r3 = r2.e(r5)
            if (r3 == 0) goto L73
            boolean r4 = r3.booleanValue()
            r1 = r1 ^ r4
            if (r1 == 0) goto L6c
            goto L6d
        L6c:
            r3 = r12
        L6d:
            if (r3 == 0) goto L73
            r3.booleanValue()
            goto La7
        L73:
            boolean r10 = r2.d(r5, r6, r10)
            r11 = r10
        L78:
            if (r11 != 0) goto La7
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "method:"
            r10.<init>(r1)
            r10.append(r9)
            java.lang.String r9 = " return default value\uff0c asking permission:"
            r10.append(r9)
            r10.append(r8)
            java.lang.String r8 = " in business:"
            r10.append(r8)
            r10.append(r0)
            java.lang.String r8 = ",process:"
            r10.append(r8)
            java.lang.String r8 = com.tencent.mm.app.z.f51272c
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            java.lang.String r9 = "Kenneth-methodCall"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r12)
        La7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: fu4.t.b(fu4.t, java.lang.String, di5.l, int, java.lang.Object):boolean");
    }

    public final boolean c(Activity activity, h0 permission, g0 business, di5.l lVar) {
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        if (!f(permission, business)) {
            return false;
        }
        Boolean boolE = e(permission);
        f0 f0Var = null;
        if (boolE != null) {
            if (!(!boolE.booleanValue())) {
                boolE = null;
            }
            if (boolE != null) {
                boolE.booleanValue();
                return false;
            }
        }
        eu4.g.f224072a.c(permission, business, null);
        r4 r4VarCa = ((e1) ((n0) bv4.n0.c(n0.class))).Ca(permission.f439632d);
        if (r4VarCa != null) {
            Boolean boolValueOf = Boolean.valueOf(r4VarCa.getBoolean(business.f439616d, !business.f439618f.booleanValue()));
            if (!(!boolValueOf.booleanValue())) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                boolValueOf.booleanValue();
                t tVar = f233727a;
                if (activity != null) {
                    tVar.i(activity, permission, business, lVar);
                    f0Var = f0.f319900a;
                }
                if (f0Var == null) {
                    ah0.v.T(0L, new h(lVar, permission, business));
                }
                return true;
            }
        }
        return false;
    }

    public final boolean d(h0 permission, g0 business, di5.l lVar) {
        zt4.h hVar;
        HashMap map;
        zt4.g gVar;
        List list;
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        f0 f0Var = null;
        if (!f(permission, business)) {
            m2.j("PermissionSwitchCheckUtil", "[checkManually] 2", null);
            return false;
        }
        Boolean boolE = e(permission);
        if (boolE != null) {
            if (!(!boolE.booleanValue())) {
                boolE = null;
            }
            if (boolE != null) {
                boolE.booleanValue();
                m2.j("PermissionSwitchCheckUtil", "[checkManually] 3", null);
                return false;
            }
        }
        eu4.g.f224072a.c(permission, business, null);
        StringBuilder sb6 = new StringBuilder("[checkManually] permission:");
        String str = permission.f439632d;
        sb6.append(str);
        sb6.append(", business:");
        String str2 = business.f439616d;
        sb6.append(str2);
        sb6.append(", value:");
        r4 r4VarCa = ((e1) ((n0) bv4.n0.c(n0.class))).Ca(str);
        Boolean bool = business.f439618f;
        sb6.append(r4VarCa != null ? Boolean.valueOf(r4VarCa.getBoolean(str2, !bool.booleanValue())) : null);
        m2.j("PermissionSwitchCheckUtil", sb6.toString(), null);
        r4 r4VarCa2 = ((e1) ((n0) bv4.n0.c(n0.class))).Ca(str);
        if (r4VarCa2 != null) {
            Boolean boolValueOf = Boolean.valueOf(r4VarCa2.getBoolean(str2, !bool.booleanValue()));
            if (!(!boolValueOf.booleanValue())) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                boolValueOf.booleanValue();
                m2.j("PermissionSwitchCheckUtil", "[checkManually] 5", null);
                zt4.b bVar = BusinessStackRecorder.f182699f;
                zt4.c cVar = (zt4.c) ph5.n0.i0(BusinessStackRecorder.f182702i);
                String str3 = cVar != null ? cVar.f447408b : null;
                Boolean boolValueOf2 = (str3 == null || (hVar = (zt4.h) zt4.i.f447424a.get(permission)) == null || (map = hVar.f447423c) == null || (gVar = (zt4.g) map.get(business)) == null || (list = gVar.f447420d) == null) ? null : Boolean.valueOf(list.contains(str3));
                if (boolValueOf2 != null && !kotlin.jvm.internal.o.b(boolValueOf2, Boolean.FALSE)) {
                    return true;
                }
                WeakReference weakReferenceI = x.INSTANCE.i();
                Activity activity = weakReferenceI != null ? (Activity) weakReferenceI.get() : null;
                t tVar = f233727a;
                if (activity != null) {
                    tVar.i(activity, permission, business, lVar);
                    f0Var = f0.f319900a;
                }
                if (f0Var == null) {
                    ah0.v.T(0L, new h(lVar, permission, business));
                }
                return true;
            }
        }
        m2.j("PermissionSwitchCheckUtil", "[checkManually] 4", null);
        return false;
    }

    public final Boolean e(h0 h0Var) {
        Map map = e1.f439585f;
        String[] strArr = (String[]) ((LinkedHashMap) e1.f439585f).get(h0Var);
        if (strArr == null) {
            return null;
        }
        Context context = a3.f181960a;
        HashMap map2 = pp4.u.f329728a;
        boolean z16 = true;
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            StringBuilder sb6 = new StringBuilder("[checkPermission] sdkInt = ");
            int i16 = Build.VERSION.SDK_INT;
            sb6.append(i16);
            sb6.append(", targetSdkVersion = ");
            sb6.append(context.getApplicationInfo().targetSdkVersion);
            m2.j("MicroMsg.MPermissionUtil", sb6.toString(), null);
            if ((arrayList.contains("android.permission.READ_EXTERNAL_STORAGE") || arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE")) && i16 >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
                arrayList.removeAll(Arrays.asList("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
                if (i16 >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            char c16 = 0;
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                m2.j("MicroMsg.MPermissionUtil", "[checkPermission] permission = " + ((String) arrayList.get(i17)), null);
                if (((String) arrayList.get(i17)).equals("android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT > 30) {
                    arrayList.set(i17, "android.permission.READ_EXTERNAL_STORAGE");
                }
                c16 = !pp4.u.e(context, (String) arrayList.get(i17)) ? '\uffff' : (char) 0;
                if (c16 != 0) {
                    break;
                }
            }
            if (c16 != 0) {
                z16 = false;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MPermissionUtil", "check mpermission exception:%s.", e16);
        }
        m2.j("PermissionSwitchCheckUtil", "[hasSysPermission] per = " + strArr + ", checkResult = " + z16, null);
        return Boolean.valueOf(z16);
    }

    public final boolean f(h0 h0Var, g0 g0Var) {
        HashMap map;
        zt4.g gVar;
        HashMap map2 = zt4.i.f447424a;
        zt4.h hVar = (zt4.h) zt4.i.f447424a.get(h0Var);
        if (hVar == null || (map = hVar.f447423c) == null || (gVar = (zt4.g) map.get(g0Var)) == null) {
            return false;
        }
        return gVar.f447419c;
    }

    public final void g() {
        r4 r4Var = f233731e;
        String str = f233730d;
        r4Var.putBoolean(str, ((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_use_new_permission_dialog, !r4Var.getBoolean(str, true) ? 1 : 0) == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l h(android.app.Activity r19, yt4.h0 r20, yt4.g0 r21, di5.l r22, di5.l r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fu4.t.h(android.app.Activity, yt4.h0, yt4.g0, di5.l, di5.l, java.lang.String):oh5.l");
    }

    public final void i(Activity topActivity, h0 permission, g0 business, di5.l lVar) {
        kotlin.jvm.internal.o.g(topActivity, "topActivity");
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        ah0.v.V(new l(topActivity, permission, business, lVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(android.app.Activity r20, yt4.h0 r21, yt4.g0 r22, di5.l r23) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fu4.t.j(android.app.Activity, yt4.h0, yt4.g0, di5.l):void");
    }
}
