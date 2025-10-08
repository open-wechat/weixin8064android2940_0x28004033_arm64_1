package com.tencent.mm.pluginsdk.permission;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.booter.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.c2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import de5.c;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import pp4.b0;
import pp4.g0;
import pp4.u;
import pp4.v;
import pp4.w;
import pp4.x;
import pp4.y;
import pp4.z;
import ql3.f;
import qo4.l1;
import rd5.t0;
import rd5.u0;
import s3.h;
import yt4.e1;
import yt4.h0;
import yt4.n0;
import zt4.i;

@c2
/* loaded from: classes8.dex */
public class PermissionActivity extends MMBaseActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f179214t = 0;

    /* renamed from: f, reason: collision with root package name */
    public String[] f179215f;

    /* renamed from: g, reason: collision with root package name */
    public String f179216g;

    /* renamed from: h, reason: collision with root package name */
    public int f179217h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f179218i;

    /* renamed from: m, reason: collision with root package name */
    public int f179219m;

    /* renamed from: n, reason: collision with root package name */
    public Intent f179220n;

    /* renamed from: o, reason: collision with root package name */
    public String f179221o;

    /* renamed from: p, reason: collision with root package name */
    public String f179222p;

    /* renamed from: q, reason: collision with root package name */
    public String f179223q;

    /* renamed from: r, reason: collision with root package name */
    public String f179224r;

    /* renamed from: s, reason: collision with root package name */
    public c f179225s;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.PermissionActivity", "onActivityResult(),  scene=%d, requestCode=%d, resultCode=%d", Integer.valueOf(this.f179219m), Integer.valueOf(i16), Integer.valueOf(i17));
        int i18 = this.f179219m;
        if (i18 == 2) {
            g0 g0Var = (g0) u.f329729b.remove(this.f179216g);
            if (g0Var != null) {
                g0Var.a(i16, i17, intent);
            }
            finish();
            return;
        }
        if (i18 == 3) {
            if (i17 == -1) {
                Intent intent2 = this.f179220n;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                a.d(this, arrayList.toArray(), "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                a.f(this, "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                co.a.makeText(a3.f181960a, R.string.h9z, 1).show();
            }
            finish();
            return;
        }
        if (i18 != 4) {
            finish();
            return;
        }
        boolean zB = o.b(this);
        if (zB) {
            if (o.a().getBoolean("954_84_first", true)) {
                f.INSTANCE.idkeyStat(954L, 84L, 1L, false);
                r4 r4VarA = o.a();
                r4VarA.getClass();
                r4VarA.putBoolean("954_84_first", false);
            }
            o.h(true);
        }
        m2.j("MicroMsg.PermissionActivity", "onActivityResult ADD_IGNORING_BATTERY_OPTIMIZATIONS result=%s", Boolean.valueOf(zB));
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        l1.e(this);
        super.onCreate(bundle);
        oj.h0(getWindow());
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        if (getIntent() == null || !getIntent().hasExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            finish();
            return;
        }
        this.f179218i = true;
        this.f179219m = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        this.f179221o = getIntent().getStringExtra("reasonTitle");
        this.f179222p = getIntent().getStringExtra("reasonMsg");
        this.f179223q = getIntent().getStringExtra("forceReasonMsg");
        this.f179224r = getIntent().getStringExtra("forceBusiness");
        if (!x8.K0(this.f179221o) && !x8.K0(this.f179222p)) {
            m2.j("MicroMsg.PermissionActivity", "scene: %d, reasonTitle: %s, reasonMsg: %s", Integer.valueOf(this.f179219m), this.f179221o, this.f179222p);
        }
        this.f179216g = getIntent().getStringExtra("key");
        int i16 = this.f179219m;
        if (i16 != 1) {
            if (i16 == 2) {
                this.f179220n = getIntent().getSelector();
                return;
            }
            if (i16 != 3) {
                if (i16 == 4) {
                    m2.j("MicroMsg.PermissionActivity", "scene: %d", Integer.valueOf(i16));
                    return;
                }
                return;
            } else {
                Intent selector = getIntent().getSelector();
                this.f179220n = selector;
                if (selector != null) {
                    m2.j("MicroMsg.PermissionActivity", "scene: %d, intent: %s", Integer.valueOf(this.f179219m), this.f179220n.toString());
                    return;
                }
                return;
            }
        }
        overridePendingTransition(0, 0);
        this.f179215f = getIntent().getStringArrayExtra("permission");
        this.f179217h = getIntent().getIntExtra("requestCode", 0);
        if (!x8.N0(this.f179215f)) {
            m2.j("MicroMsg.PermissionActivity", "scene: %d, permission: %s, requestCode: %d", Integer.valueOf(this.f179219m), this.f179215f.toString(), Integer.valueOf(this.f179217h));
        }
        setContentView(R.layout.c9g);
        u0 u0Var = t0.f344539d;
        v vVar = new v(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f179225s = t0Var.z(vVar, 500L, false);
        String[] strArr = this.f179215f;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        if (getResources().getConfiguration().orientation == 2) {
            ImageView imageView = (ImageView) findViewById(R.id.h5n);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.topMargin = is4.a.b(a3.f181960a, 8);
            imageView.setLayoutParams(layoutParams);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.h5n);
        Resources resources = getResources();
        String str = this.f179215f[0];
        boolean zEquals = "android.permission.ACCESS_FINE_LOCATION".equals(str);
        int i17 = R.raw.icons_filled_location;
        if (!zEquals && !"android.permission.ACCESS_COARSE_LOCATION".equals(str)) {
            if ("android.permission.READ_EXTERNAL_STORAGE".equals(str) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(str) || "android.permission.READ_MEDIA_IMAGES".equals(str) || "android.permission.READ_MEDIA_VIDEO".equals(str) || "android.permission.READ_MEDIA_VISUAL_USER_SELECTED".equals(str)) {
                i17 = R.raw.icons_filled_folder;
            } else if ("android.permission.RECORD_AUDIO".equals(str)) {
                i17 = R.raw.icons_filled_mike;
            } else if ("android.permission.CAMERA".equals(str)) {
                i17 = R.raw.icons_filled_camera;
            } else if ("android.permission.READ_CONTACTS".equals(str)) {
                i17 = R.raw.icons_filled_contacts;
            } else if ("android.permission.ACTIVITY_RECOGNITION".equals(str)) {
                i17 = R.raw.icons_outlined_sports;
            } else if ("android.permission.BLUETOOTH_CONNECT".equals(str) || "android.permission.BLUETOOTH_SCAN".equals(str)) {
                i17 = R.raw.icons_filled_bluetooth;
            } else if ("android.permission.POST_NOTIFICATIONS".equals(str)) {
                i17 = R.raw.icons_filled_bell_ring_on;
            }
        }
        Drawable drawable = resources.getDrawable(i17);
        gk.f(drawable, R.color.f35393an);
        imageView2.setImageDrawable(drawable);
        TextView textView = (TextView) findViewById(R.id.obc);
        Object[] objArr = new Object[2];
        String string = "";
        objArr[0] = x8.K0(this.f179223q) ? getString(R.string.f46901ba3) : "";
        String str2 = this.f179215f[0];
        objArr[1] = ("android.permission.ACCESS_FINE_LOCATION".equals(str2) || "android.permission.ACCESS_COARSE_LOCATION".equals(str2)) ? getString(R.string.ba_) : ("android.permission.READ_EXTERNAL_STORAGE".equals(str2) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(str2) || "android.permission.READ_MEDIA_IMAGES".equals(str2) || "android.permission.READ_MEDIA_VIDEO".equals(str2) || "android.permission.READ_MEDIA_VISUAL_USER_SELECTED".equals(str2)) ? getString(R.string.bai) : "android.permission.RECORD_AUDIO".equals(str2) ? getString(R.string.baf) : "android.permission.CAMERA".equals(str2) ? getString(R.string.ba8) : "android.permission.READ_CONTACTS".equals(str2) ? getString(R.string.ba9) : "android.permission.ACTIVITY_RECOGNITION".equals(str2) ? getString(R.string.bag) : ("android.permission.BLUETOOTH_CONNECT".equals(str2) || "android.permission.BLUETOOTH_SCAN".equals(str2)) ? !k2.j() ? "Bluetooth" : getString(R.string.f46908mf3) : "android.permission.POST_NOTIFICATIONS".equals(str2) ? getString(R.string.f46909mf4) : this.f179221o;
        textView.setText(getString(R.string.baj, objArr));
        TextView textView2 = (TextView) findViewById(R.id.f40666cu2);
        String str3 = this.f179215f[0];
        String str4 = this.f179222p;
        String str5 = this.f179223q;
        if (str5 == null || str5.isEmpty()) {
            String string2 = getString(R.string.il9);
            if ("android.permission.ACCESS_FINE_LOCATION".equals(str3) || "android.permission.ACCESS_COARSE_LOCATION".equals(str3)) {
                String strIa = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.LOCAION.f439632d, null);
                string = strIa.isEmpty() ? getString(R.string.bab) : string2 + strIa;
            }
            if ("android.permission.READ_EXTERNAL_STORAGE".equals(str3) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(str3) || "android.permission.READ_MEDIA_IMAGES".equals(str3) || "android.permission.READ_MEDIA_VIDEO".equals(str3) || "android.permission.READ_MEDIA_VISUAL_USER_SELECTED".equals(str3)) {
                String strIa2 = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.STORAGE.f439632d, null);
                string = strIa2.isEmpty() ? getString(R.string.bah) : string2 + strIa2;
            }
            if ("android.permission.RECORD_AUDIO".equals(str3)) {
                String strIa3 = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.MICRO_PHONE.f439632d, null);
                string = strIa3.isEmpty() ? getString(R.string.bac) : string2 + strIa3;
            }
            if ("android.permission.CAMERA".equals(str3)) {
                String strIa4 = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.CAMERA.f439632d, null);
                string = strIa4.isEmpty() ? getString(R.string.baa) : string2 + strIa4;
            }
            if ("android.permission.READ_CONTACTS".equals(str3)) {
                String strIa5 = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.CONTRACT.f439632d, null);
                string = strIa5.isEmpty() ? getString(R.string.bad) : string2 + strIa5;
            }
            if ("android.permission.ACTIVITY_RECOGNITION".equals(str3)) {
                String strIa6 = ((e1) ((n0) bv4.n0.c(n0.class))).Ia(h0.HEALTHY.f439632d, null);
                string = strIa6.isEmpty() ? getString(R.string.bae) : string2 + strIa6;
            }
            if ("android.permission.BLUETOOTH_CONNECT".equals(str3)) {
                string = !k2.j() ? "After tapping \"Allow\" in the pop-up window below, you can use Bluetooth device to send voice messages, make audio/video calls in chats." : getString(R.string.f46910mf5);
            }
            if ("android.permission.POST_NOTIFICATIONS".equals(str3)) {
                string = getString(R.string.mf6);
            }
            str5 = string.isEmpty() ? str4 : string;
        }
        textView2.setText(str5);
        n0 n0Var = (n0) bv4.n0.c(n0.class);
        String[] permission = this.f179215f;
        Long l16 = 151L;
        String str6 = this.f179224r;
        e1 e1Var = (e1) n0Var;
        e1Var.getClass();
        long jLongValue = l16.longValue();
        kotlin.jvm.internal.o.g(permission, "permission");
        LinkedList linkedList = new LinkedList();
        for (String str7 : permission) {
            h0 h0Var = (h0) i.f447425b.get(str7);
            if (h0Var != null && !linkedList.contains(h0Var)) {
                linkedList.add(h0Var);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            e1Var.sb((h0) it.next(), jLongValue, str6);
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.PermissionActivity", "onDestroy(), scene=%d", Integer.valueOf(this.f179219m));
        int i16 = this.f179219m;
        if (i16 == 1) {
        } else if (i16 == 2) {
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        c cVar;
        m2.j("MicroMsg.PermissionActivity", "onRequestPermissionsResult(),  scene=%d, requestCode=%d, permissions=%s, grantResults=%s", Integer.valueOf(this.f179219m), Integer.valueOf(i16), Arrays.toString(strArr), Arrays.toString(iArr));
        HashMap map = new HashMap();
        for (int i17 = 0; i17 < strArr.length; i17++) {
            String str = strArr[i17];
            int i18 = iArr[i17];
            ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
            h0 h0Var = (h0) i.f447425b.get(str);
            if (h0Var != null) {
                map.put(h0Var, i18 == -1 ? h.e(this, str) ? 163L : 164L : 162L);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            h0 h0Var2 = (h0) entry.getKey();
            Long l16 = (Long) entry.getValue();
            n0 n0Var = (n0) bv4.n0.c(n0.class);
            String str2 = this.f179224r;
            e1 e1Var = (e1) n0Var;
            e1Var.getClass();
            e1Var.sb(h0Var2, l16.longValue(), str2);
        }
        boolean z16 = true;
        if (this.f179219m == 1) {
            b0 b0Var = (b0) u.f329728a.remove(this.f179216g);
            if (b0Var != null) {
                b0Var.onRequestPermissionsResult(i16, strArr, iArr);
            }
        }
        for (int i19 = 0; i19 < strArr.length; i19++) {
            if (iArr[i19] != -1 || h.e(this, strArr[i19])) {
                z16 = false;
                break;
            }
        }
        if (z16 && (cVar = this.f179225s) != null) {
            cVar.cancel(false);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.PermissionActivity", "onResume(), scene=%d", Integer.valueOf(this.f179219m));
        super.onResume();
        if (!this.f179218i) {
            this.f179218i = true;
            return;
        }
        int i16 = this.f179219m;
        if (i16 == 1) {
            u.l(this, this.f179215f, this.f179217h);
        } else if (i16 == 2) {
            if (x8.K0(this.f179222p) && x8.K0(this.f179221o)) {
                try {
                    startActivityForResult(this.f179220n, 1);
                } catch (Exception e16) {
                    m2.e("MicroMsg.PermissionActivity", "onResume scene = %d startActivityForResult() Exception = %s ", Integer.valueOf(this.f179219m), e16.getMessage());
                }
            } else {
                tw4.e1.J(this, false, this.f179222p, this.f179221o, a3.f181960a.getString(R.string.g6z), a3.f181960a.getString(R.string.f46319sg), new w(this), new x(this));
            }
        } else if (i16 == 3) {
            if (Build.VERSION.SDK_INT < 26) {
                Intent intent = this.f179220n;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                a.d(this, arrayList.toArray(), "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                a.f(this, "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (getPackageManager().canRequestPackageInstalls()) {
                Intent intent2 = this.f179220n;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                a.d(this, arrayList2.toArray(), "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                a.f(this, "com/tencent/mm/pluginsdk/permission/PermissionActivity", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                try {
                    startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + getPackageName())), 1);
                } catch (Exception e17) {
                    m2.e("MicroMsg.PermissionActivity", "onResume scene = %d startActivityForResult() Exception = %s ", Integer.valueOf(this.f179219m), e17.getMessage());
                }
            }
        } else if (i16 == 4) {
            if (o.a().getBoolean("954_95_first", true)) {
                f.INSTANCE.idkeyStat(954L, 95L, 1L, false);
                r4 r4VarA = o.a();
                r4VarA.getClass();
                r4VarA.putBoolean("954_95_first", false);
            }
            f.INSTANCE.idkeyStat(954L, 96L, 1L, false);
            tw4.e1.J(this, false, a3.f181960a.getString(R.string.hhj), a3.f181960a.getString(R.string.hht), a3.f181960a.getString(R.string.g6z), a3.f181960a.getString(R.string.f46319sg), new y(this), new z(this));
        }
        this.f179218i = false;
    }
}
