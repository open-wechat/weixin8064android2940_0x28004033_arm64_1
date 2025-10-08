package com.tencent.mm.plugin.flash.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.flash.FaceFlashUI;
import com.tencent.mm.plugin.flash.action.FaceFlashActionUI;
import com.tencent.mm.plugin.flash.action.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import g70.f;
import gp.b;
import h70.j;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kq2.d;
import pp4.u;
import tw4.a;
import tw4.e1;

@a(3)
/* loaded from: classes.dex */
public class FaceFlashPermissionUI extends MMActivity {

    /* renamed from: m */
    public static final /* synthetic */ int f129046m = 0;

    /* renamed from: e */
    public g0 f129047e;

    /* renamed from: f */
    public boolean f129048f = false;

    /* renamed from: g */
    public boolean f129049g = false;

    /* renamed from: h */
    public boolean f129050h = false;

    /* renamed from: i */
    public boolean f129051i = false;

    public static void L6(Context context, Bundle bundle, int i16) {
        Intent intent = new Intent(context, (Class<?>) FaceFlashPermissionUI.class);
        intent.putExtras(bundle);
        Activity activity = (Activity) context;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/flash/permission/FaceFlashPermissionUI", "jumpToActivity", "(Landroid/content/Context;Landroid/os/Bundle;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void K6() {
        boolean z16;
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]gotoFaceFlashUI() hasStarted:%b", Integer.valueOf(hashCode()), Boolean.valueOf(this.f129049g));
        if (this.f129049g) {
            return;
        }
        if (!s0.a(this)) {
            m2.j("MicroMsg.FaceFlashManagerPermission", "no camera permission. check permission", null);
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerPermission", "check permission all success", null);
        boolean booleanExtra = getIntent().getBooleanExtra("face_permission_location_check", false);
        m2.j("MicroMsg.FaceFlashManagerPermission", "needCheckLocation: [%s]\uff0chasCheckLocation\uff1a[%s]", Boolean.valueOf(booleanExtra), Boolean.valueOf(this.f129050h));
        if (!booleanExtra || this.f129050h) {
            m2.j("MicroMsg.FaceFlashManagerPermission", "do not needCheckLocation", null);
            z16 = false;
        } else {
            ((f) ((j) n0.c(j.class))).getClass();
            boolean zA = u.a(this, "android.permission.ACCESS_FINE_LOCATION", 64, "", "");
            m2.j("MicroMsg.FaceFlashManagerPermission", "locationPermission: [%s] ", Boolean.valueOf(zA));
            z16 = !zA;
        }
        if (z16) {
            return;
        }
        boolean z17 = getIntent().getExtras().getBoolean("face_permission_check", false);
        m2.j("MicroMsg.FaceFlashManagerPermission", "use new face action openPlatformFlashPage:%b", Boolean.valueOf(z17));
        if (z17) {
            FaceFlashUI.O6(this, getIntent().getExtras(), 1);
        } else {
            Bundle extras = getIntent().getExtras();
            t0 t0Var = new t0(this);
            if (!b.h(this, true, t0Var) && !b.D(this, t0Var) && !b.w(this, t0Var) && !b.f(this, t0Var) && !b.k(this, t0Var)) {
                Intent intent = new Intent(this, (Class<?>) FaceFlashActionUI.class);
                if (extras != null) {
                    intent.putExtras(extras);
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(1);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(this, arrayList.toArray(), "com/tencent/mm/plugin/flash/action/FaceFlashActionUI", "jumpToFaceFlashUI", "(Landroid/app/Activity;Landroid/os/Bundle;I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        }
        this.f129049g = true;
    }

    public final Intent M6(int i16, int i17, String str) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("err_type", i16);
        bundle.putInt("err_code", i17);
        bundle.putString("err_msg", str);
        m2.j("MicroMsg.FaceFlashManagerPermission", "face result errorType:%s errorCode:%s errorMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        intent.putExtras(bundle);
        return intent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]onActivityResult()", Integer.valueOf(hashCode()));
        super.onActivityResult(i16, i17, intent);
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]onCreate()", Integer.valueOf(hashCode()));
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]onRequestPermissionsResult:%s", Integer.valueOf(hashCode()), Integer.valueOf(i16));
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.FaceFlashManagerPermission", "dont have any permission", null);
            setResult(1, M6(4, 90010, "fail"));
            finish();
            return;
        }
        if (i16 == 16) {
            if (iArr[0] == 0) {
                this.f129048f = true;
                K6();
                return;
            } else {
                this.f129048f = false;
                this.f129047e = e1.B(this, getString(R.string.c7j), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new kq2.a(this), new kq2.b(this));
                return;
            }
        }
        if (i16 != 18) {
            if (i16 == 64) {
                if (iArr[0] == 0) {
                    m2.j("MicroMsg.FaceFlashManagerPermission", "get location granted", null);
                } else {
                    m2.j("MicroMsg.FaceFlashManagerPermission", "do not get location granted", null);
                }
                this.f129050h = true;
                K6();
                return;
            }
            if (i16 != 80) {
                return;
            }
        }
        if (iArr[0] == 0) {
            this.f129048f = true;
            K6();
        } else {
            this.f129048f = false;
            this.f129047e = e1.B(this, getString(R.string.c7k), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new kq2.c(this), new d(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]onRestoreInstanceState()", Integer.valueOf(hashCode()));
        this.f129051i = true;
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%d]onResume()  restore:%b checkPermissionSuccess:%b", Integer.valueOf(hashCode()), Boolean.valueOf(this.f129051i), Boolean.valueOf(this.f129048f));
        if (this.f129048f || this.f129051i) {
            m2.e("MicroMsg.FaceFlashManagerPermission", "checkPermissionSuccess || restore, return", null);
            return;
        }
        g0 g0Var = this.f129047e;
        if (g0Var == null || !g0Var.isShowing()) {
            m2.j("MicroMsg.FaceFlashManagerPermission", "onResume goFaceFlash", null);
            K6();
        }
    }
}
