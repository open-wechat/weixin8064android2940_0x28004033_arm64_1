package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r;
import dv0.l0;
import h45.a;
import h45.b;
import h45.j;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nt0.n8;
import nt0.w1;
import tw4.e1;
import x24.a0;
import x24.c0;
import x24.d0;
import x24.e0;
import x24.g0;
import x24.h0;
import x24.x;
import x24.z;
import x61.r0;
import xp4.i1;

/* loaded from: classes10.dex */
public class InviteFriendsBy3rdUI extends MMPreference implements u0, b, a {

    /* renamed from: e */
    public int f162526e;

    /* renamed from: i */
    public View f162530i;

    /* renamed from: f */
    public int f162527f = 0;

    /* renamed from: g */
    public ProgressDialog f162528g = null;

    /* renamed from: h */
    public ProgressDialog f162529h = null;

    /* renamed from: m */
    public ImageView f162531m = null;

    /* renamed from: n */
    public ProgressBar f162532n = null;

    /* renamed from: o */
    public EditText f162533o = null;

    /* renamed from: p */
    public final j f162534p = new j();

    /* renamed from: q */
    public boolean f162535q = false;

    /* renamed from: r */
    public boolean f162536r = false;

    public final void M6(int i16) {
        l0 l0Var = new l0(i16);
        this.f162528g = e1.P(this, getString(R.string.yv), getString(R.string.ggc), true, true, new e0(this, l0Var));
        n8.e().g(l0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap N6() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = nt0.w1.s()
            java.lang.String r1 = py2.a.a()
            java.lang.String r2 = py2.a.b()
            java.lang.String r3 = "qr_"
            byte[] r0 = r0.getBytes()
            java.lang.String r4 = rj.k.g(r0)
            java.lang.String r5 = ".png"
            r6 = 1
            r7 = 1
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.h1.a(r1, r2, r3, r4, r5, r6, r7)
            r1 = 0
            r2 = 0
            java.io.RandomAccessFile r0 = com.tencent.mm.vfs.w6.C(r0, r2)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            long r3 = r0.length()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r0.read(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r0.close()     // Catch: java.lang.Exception -> L4a
            goto L4a
        L33:
            r1 = move-exception
            goto L52
        L35:
            r3 = move-exception
            goto L3b
        L37:
            r0 = move-exception
            goto L55
        L39:
            r3 = move-exception
            r0 = r1
        L3b:
            java.lang.String r4 = "MicroMsg.InviteFriendsBy3rdUI"
            java.lang.String r5 = ""
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L33
            com.tencent.mm.sdk.platformtools.m2.n(r4, r3, r5, r2)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L49
            r0.close()     // Catch: java.lang.Exception -> L49
        L49:
            r3 = r1
        L4a:
            if (r3 != 0) goto L4d
            return r1
        L4d:
            android.graphics.Bitmap r0 = com.tencent.mm.sdk.platformtools.x.C(r3)
            return r0
        L52:
            r8 = r1
            r1 = r0
            r0 = r8
        L55:
            if (r1 == 0) goto L5a
            r1.close()     // Catch: java.lang.Exception -> L5a
        L5a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI.N6():android.graphics.Bitmap");
    }

    public final void O6(int i16, String str, String str2) throws Throwable {
        View viewInflate = View.inflate(getContext(), R.layout.a02, null);
        this.f162530i = viewInflate;
        this.f162533o = (EditText) viewInflate.findViewById(R.id.c_l);
        this.f162531m = (ImageView) this.f162530i.findViewById(R.id.c_i);
        this.f162532n = (ProgressBar) this.f162530i.findViewById(R.id.imb);
        View view = (View) this.f162531m.getParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/InviteFriendsBy3rdUI", "showConfirmDialog", "(ILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/subapp/ui/pluginapp/InviteFriendsBy3rdUI", "showConfirmDialog", "(ILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f162533o.setText(str);
        Bitmap bitmapN6 = N6();
        if (bitmapN6 == null) {
            n8.e().g(new nv0.a(w1.s(), x8.q1((Integer) n8.b().q().l(66561, null)), 0));
            ((ProgressBar) this.f162530i.findViewById(R.id.imb)).setVisibility(0);
        } else {
            ImageView imageView = this.f162531m;
            if (imageView != null) {
                imageView.setImageBitmap(bitmapN6);
            }
        }
        i1.i(this.mController, str2, this.f162530i, getResources().getString(R.string.ya), new x(this, str, i16));
    }

    @Override // h45.a
    public void c0(h45.c cVar) {
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.aw;
    }

    @Override // h45.b
    public void h4(h45.c cVar) {
        ProgressDialog progressDialog = this.f162529h;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            e1.n(getContext(), R.string.k25, R.string.yv, new g0(this), new h0(this));
        } else {
            if (iOrdinal != 1) {
                return;
            }
            e1.n(getContext(), R.string.k24, R.string.yv, new g0(this), new h0(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0070  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r7) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r6 = this;
            super.onCreate(r7)
            r7 = 2131761474(0x7f101942, float:1.9153998E38)
            r6.setMMTitle(r7)
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r0 = "Invite_friends"
            r1 = 4
            int r7 = r7.getIntExtra(r0, r1)
            r6.f162526e = r7
            java.lang.Class<eo4.e> r7 = eo4.e.class
            wg0.a r7 = rg0.j1.s(r7)
            eo4.e r7 = (eo4.e) r7
            com.tencent.mm.plugin.zero.a r7 = (com.tencent.mm.plugin.zero.a) r7
            ho.j r7 = r7.b()
            java.lang.String r0 = "InviteFriendsInviteFlags"
            java.lang.String r7 = r7.d(r0)
            r0 = 0
            int r7 = com.tencent.mm.sdk.platformtools.x8.O(r7, r0)
            com.tencent.mm.ui.base.preference.r r1 = r6.getPreferenceScreen()
            r2 = r7 & 2
            if (r2 > 0) goto L3f
            java.lang.String r2 = "invite_friends_by_message"
            r3 = r1
            com.tencent.mm.ui.base.preference.h0 r3 = (com.tencent.mm.ui.base.preference.h0) r3
            r3.w(r2)
        L3f:
            r2 = r7 & 1
            if (r2 > 0) goto L4b
            java.lang.String r2 = "invite_friends_by_mail"
            r3 = r1
            com.tencent.mm.ui.base.preference.h0 r3 = (com.tencent.mm.ui.base.preference.h0) r3
            r3.w(r2)
        L4b:
            com.tencent.mm.sdk.platformtools.i9 r2 = com.tencent.mm.sdk.platformtools.i9.Global3rdSrv
            boolean r3 = r2.h()
            if (r3 != 0) goto L70
            r3 = r7 & 4
            if (r3 <= 0) goto L70
            androidx.appcompat.app.AppCompatActivity r3 = r6.getContext()
            java.lang.String r4 = "com.whatsapp"
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 == 0) goto L64
            goto L6e
        L64:
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6e
            r5 = 8192(0x2000, float:1.148E-41)
            r3.getApplicationInfo(r4, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6e
            r0 = 1
        L6e:
            if (r0 != 0) goto L78
        L70:
            java.lang.String r0 = "invite_friends_by_whatsapp"
            r3 = r1
            com.tencent.mm.ui.base.preference.h0 r3 = (com.tencent.mm.ui.base.preference.h0) r3
            r3.w(r0)
        L78:
            boolean r0 = r2.h()
            java.lang.String r3 = "invite_friends_by_facebook"
            if (r0 != 0) goto L8a
            r0 = r7 & 8
            if (r0 <= 0) goto L8a
            boolean r0 = nt0.w1.D()
            if (r0 != 0) goto L90
        L8a:
            r0 = r1
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.w(r3)
        L90:
            com.tencent.mm.ui.base.preference.h0 r1 = (com.tencent.mm.ui.base.preference.h0) r1
            r1.w(r3)
            boolean r0 = r2.h()
            if (r0 != 0) goto L9f
            r7 = r7 & 16
            if (r7 > 0) goto La4
        L9f:
            java.lang.String r7 = "invite_friends_by_twitter"
            r1.w(r7)
        La4:
            r1.notifyDataSetChanged()
            com.tencent.mm.modelbase.s1 r7 = nt0.n8.e()
            r0 = 1803(0x70b, float:2.527E-42)
            r7.a(r0, r6)
            com.tencent.mm.modelbase.s1 r7 = nt0.n8.e()
            r0 = 1804(0x70c, float:2.528E-42)
            r7.a(r0, r6)
            com.tencent.mm.modelbase.s1 r7 = nt0.n8.e()
            r0 = 168(0xa8, float:2.35E-43)
            r7.a(r0, r6)
            x24.y r7 = new x24.y
            r7.<init>(r6)
            r6.setBackBtn(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(1803, this);
        n8.e().s(1804, this);
        n8.e().s(r0.CTRL_INDEX, this);
        int i16 = this.f162527f;
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14035, Integer.valueOf(i16), 0, Integer.valueOf(this.f162526e));
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if ("invite_friends_by_message".equals(preference.f186190q)) {
            this.f162527f = 2;
            M6(2);
            return true;
        }
        if ("invite_friends_by_mail".equals(preference.f186190q)) {
            this.f162527f = 1;
            M6(1);
            return true;
        }
        if ("invite_friends_by_whatsapp".equals(preference.f186190q)) {
            this.f162527f = 3;
            M6(4);
            return true;
        }
        if ("invite_friends_by_facebook".equals(preference.f186190q)) {
            this.f162527f = 4;
            if (w1.v()) {
                this.f162536r = true;
                M6(8);
            } else {
                e1.n(getContext(), R.string.iqx, R.string.yv, new z(this), new a0(this));
            }
            return true;
        }
        if (!"invite_friends_by_twitter".equals(preference.f186190q)) {
            return false;
        }
        this.f162527f = 5;
        if (this.f162534p.f259081b != null) {
            this.f162535q = true;
            M6(16);
        } else {
            e1.n(getContext(), R.string.j0_, R.string.yv, new c0(this), new d0(this));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0359  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r26, int r27, java.lang.String r28, com.tencent.mm.modelbase.n1 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
