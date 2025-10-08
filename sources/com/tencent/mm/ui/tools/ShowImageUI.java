package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.Display;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.chatting.gallery.ActivityPullDownCloseLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes3.dex */
public class ShowImageUI extends MMActivity {

    /* renamed from: u */
    public static final /* synthetic */ int f196944u = 0;

    /* renamed from: e */
    public boolean f196945e;

    /* renamed from: f */
    public MMViewPager f196946f;

    /* renamed from: g */
    public w9 f196947g;

    /* renamed from: h */
    public boolean f196948h;

    /* renamed from: i */
    public int f196949i;

    /* renamed from: m */
    public String f196950m;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n */
    public com.tencent.mm.storage.i8 f196951n;

    /* renamed from: o */
    public String f196952o;

    /* renamed from: p */
    public long f196953p;

    /* renamed from: q */
    public boolean f196954q = true;

    /* renamed from: r */
    public ActivityPullDownCloseLayout f196955r = null;

    /* renamed from: s */
    public RelativeLayout f196956s = null;

    /* renamed from: t */
    public int f196957t = 0;

    public static void K6(ShowImageUI showImageUI) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        showImageUI.getClass();
        int iF = is4.a.f(showImageUI, R.dimen.cn);
        if (showImageUI.f196949i != 1 || (frameLayout = (FrameLayout) showImageUI.f196956s.findViewById(R.id.hbf)) == null) {
            return;
        }
        frameLayout.setPadding(iF, 0, iF, 0);
    }

    public final void L6(Window window, boolean z16, boolean z17) {
        int i16;
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        if (z16) {
            int i17 = systemUiVisibility | 1024 | 256;
            i16 = (z17 ? i17 | 4 : i17 & (-5)) | 4096;
        } else {
            int i18 = systemUiVisibility & (-1025) & (-257);
            i16 = (z17 ? i18 | 4 : i18 & (-5)) & (-4097);
        }
        window.getDecorView().setSystemUiVisibility(i16);
    }

    public Bitmap M6(String str) throws IOException {
        Bitmap bitmapC;
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        if (optionsJ0 == null) {
            Vector vector = yy0.w0.f440505a;
            bitmapC = yy0.v0.b(str);
        } else {
            double dMin = Math.min(1.0E7d, (((Runtime.getRuntime().maxMemory() * 0.95d) - Runtime.getRuntime().totalMemory()) + Runtime.getRuntime().freeMemory()) / 4.0d);
            int i16 = optionsJ0.outWidth;
            int i17 = optionsJ0.outHeight;
            double d16 = dMin / (i16 * i17);
            if (d16 > 1.0d) {
                bitmapC = yy0.w0.c(str);
            } else {
                int i18 = (int) (i16 * d16);
                int i19 = (int) (i17 * d16);
                Vector vector2 = yy0.w0.f440505a;
                bitmapC = yy0.v0.c(str, i18, i19);
            }
        }
        return com.tencent.mm.sdk.platformtools.x.s0(bitmapC, Exif.fromFile(str).getOrientationInDegree());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6() {
        /*
            r8 = this;
            java.lang.Class<qr.s0> r0 = qr.s0.class
            bv4.m r1 = bv4.n0.c(r0)
            qr.s0 r1 = (qr.s0) r1
            com.tencent.mm.storage.i8 r2 = r8.f196951n
            t30.b r1 = (t30.b) r1
            oh5.l r1 = r1.Na(r2)
            bv4.m r0 = bv4.n0.c(r0)
            qr.s0 r0 = (qr.s0) r0
            r0.getClass()
            java.lang.Class<v40.w> r0 = v40.w.class
            bv4.m r2 = bv4.n0.c(r0)
            v40.w r2 = (v40.w) r2
            com.tencent.mm.storage.i8 r3 = r8.f196951n
            v40.a[] r4 = v40.a.f378199d
            u40.u r2 = (u40.u) r2
            r4 = 1
            int r2 = r2.fa(r3, r4)
            java.lang.Class<v40.v> r3 = v40.v.class
            r5 = 4
            r6 = 3
            if (r2 != r6) goto L42
            bv4.m r2 = bv4.n0.c(r0)
            v40.w r2 = (v40.w) r2
            com.tencent.mm.storage.i8 r7 = r8.f196951n
            u40.u r2 = (u40.u) r2
            int r2 = r2.da(r7, r4)
            if (r2 == r5) goto L5e
        L42:
            bv4.m r0 = bv4.n0.c(r0)
            v40.w r0 = (v40.w) r0
            com.tencent.mm.storage.i8 r2 = r8.f196951n
            v40.a[] r7 = v40.a.f378199d
            u40.u r0 = (u40.u) r0
            int r0 = r0.fa(r2, r5)
            if (r0 != r6) goto L9b
            java.lang.Object r0 = r1.f319907d
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 == r6) goto L9b
        L5e:
            com.tencent.mm.ui.widget.dialog.i1 r0 = new com.tencent.mm.ui.widget.dialog.i1
            androidx.appcompat.app.AppCompatActivity r1 = r8.getContext()
            r0.<init>(r1, r4, r4)
            r1 = 2131759763(0x7f101293, float:1.9150527E38)
            java.lang.String r1 = r8.getString(r1)
            r2 = 0
            r6 = 17
            r0.q(r1, r6, r2)
            com.tencent.mm.ui.tools.g9 r1 = new com.tencent.mm.ui.tools.g9
            r1.<init>(r8)
            r0.f198461i = r1
            com.tencent.mm.ui.tools.h9 r1 = new com.tencent.mm.ui.tools.h9
            r1.<init>(r8)
            r0.A = r1
            com.tencent.mm.ui.tools.i9 r1 = new com.tencent.mm.ui.tools.i9
            r1.<init>(r8)
            r0.f198469q = r1
            r0.u()
            bv4.m r0 = bv4.n0.c(r3)
            v40.v r0 = (v40.v) r0
            com.tencent.mm.storage.i8 r1 = r8.f196951n
            r2 = 2
            u40.s r0 = (u40.s) r0
            r0.Sa(r8, r1, r5, r2)
            goto La0
        L9b:
            com.tencent.mm.storage.i8 r0 = r8.f196951n
            r8.O6(r0)
        La0:
            int r0 = r8.f196949i
            if (r0 != r4) goto Lb8
            bv4.m r0 = bv4.n0.c(r3)
            v40.v r0 = (v40.v) r0
            com.tencent.mm.storage.i8 r3 = r8.f196951n
            int r4 = r8.f196957t
            r5 = 2
            r6 = 4
            r7 = 4
            r1 = r0
            u40.s r1 = (u40.s) r1
            r2 = r8
            r1.Ca(r2, r3, r4, r5, r6, r7)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShowImageUI.N6():void");
    }

    public final void O6(com.tencent.mm.storage.i8 i8Var) {
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        String str = this.f196950m;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.a(str, this);
        if (getIntent().hasExtra("jumpChat")) {
            ql3.f.INSTANCE.c(25464, 27, 0, 4);
            return;
        }
        if (this.f196949i == 1) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).cb(3);
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            String strV0 = i8Var.V0();
            long msgId = i8Var.getMsgId();
            v40.a[] aVarArr = v40.a.f378199d;
            ((u40.u) wVar).Ca(strV0, msgId, 1);
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ta(i8Var, 3, 4, 2);
        }
    }

    public final boolean P6(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        boolean z16 = defaultDisplay.getWidth() < defaultDisplay.getHeight();
        hashCode();
        return z16;
    }

    public final void Q6() {
        ArrayList arrayList = new ArrayList();
        final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 0, false);
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        final com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
        i1Var.f198464n = new tw4.o4() { // from class: com.tencent.mm.ui.tools.ShowImageUI$$a
            @Override // tw4.o4
            public final void onCreateMMMenu(tw4.g4 g4Var) {
                int i16 = ShowImageUI.f196944u;
                ((com.tencent.mm.pluginsdk.forward.m) mVar).aa(this.f196958d.getContext(), g4Var, i1Var);
            }
        };
        i1Var.f198477u = new tw4.t4() { // from class: com.tencent.mm.ui.tools.ShowImageUI$$b
            @Override // tw4.t4
            public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                int i17 = ShowImageUI.f196944u;
                final ShowImageUI showImageUI = this.f196961d;
                showImageUI.getClass();
                di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.tools.ShowImageUI$$g
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        String str = (String) obj;
                        ShowImageUI showImageUI2 = showImageUI;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(showImageUI2.f196950m)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShowImageUI", "doRestransmitMsg fail, imgPath is null", null);
                        } else {
                            z8 z8Var = new z8(showImageUI2, str);
                            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                            ey4.a aVar = new ey4.a();
                            aVar.s(showImageUI2.f196950m);
                            ds2.t tVar = new ds2.t();
                            tVar.f215825a = z8Var;
                            tVar.f215829e.f215830a = 9;
                            ((b45.b0) bv4.n0.c(b45.b0.class)).aa(showImageUI2.getContext(), aVar, str, tVar);
                            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ca(showImageUI2, showImageUI2.f196951n, showImageUI2.f196957t, 2, 4, 1);
                        }
                        return null;
                    }
                };
                ((com.tencent.mm.pluginsdk.forward.m) mVar).Fa((tw4.h4) menuItem, lVar);
            }
        };
        i1Var.f198461i = new b9(this, arrayList);
        i1Var.f198463m = new c9(this, arrayList);
        i1Var.f198475t = new d9(this);
        i1Var.f198469q = new e9(this);
        i1Var.A = new f9(this);
        i1Var.u();
        if (this.f196949i == 1) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).hb();
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Fa(this, this.f196951n, this.f196957t, 2, 4, arrayList);
        }
    }

    public final void R6(boolean z16) {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Na(this, this.f196951n, 2, z16 ? 2 : 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add("pic_video_close");
        arrayList.add("pic_video_three_dot");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z16) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).ya(this, this.f196951n, 2, str);
            } else {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ba(this, this.f196951n, 2, str);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cnc;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f196949i == 1) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Pa(this, this.f196951n, 2, 3, 4, new HashMap());
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = configuration.orientation;
        if (i16 == 1) {
            hashCode();
            View decorView = getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(new x8(this, decorView));
        } else if (i16 == 2) {
            hashCode();
            View decorView2 = getWindow().getDecorView();
            decorView2.getViewTreeObserver().addOnGlobalLayoutListener(new y8(this, decorView2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x003f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShowImageUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        R6(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f196949i != 1) {
            getWindow().setFlags(2048, 2048);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f196949i != 1) {
            getWindow().clearFlags(2048);
        }
    }
}
