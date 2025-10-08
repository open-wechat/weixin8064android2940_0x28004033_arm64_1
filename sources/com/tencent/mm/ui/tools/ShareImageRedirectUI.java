package com.tencent.mm.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(7)
/* loaded from: classes.dex */
public class ShareImageRedirectUI extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public String f196907f;

    public final void F6() {
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        String strM = vj0.b.m();
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.k(this, strM, str, 0);
        getWindow().getDecorView().setOnTouchListener(new r7(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        getWindow().getDecorView().setOnTouchListener(null);
        if (i17 != -1) {
            finish();
            return;
        }
        if (i16 == 0) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            this.f196907f = strB;
            if (strB == null) {
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) ShareImageSelectorUI.class);
            intent2.putExtra("intent_extra_image_path", this.f196907f);
            startActivityForResult(intent2, 2);
            return;
        }
        if (i16 != 2) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("Select_Contact") : null;
        if (stringArrayListExtra == null || stringArrayListExtra.size() != 1) {
            if (stringArrayListExtra != null && stringArrayListExtra.size() > 1) {
                finish();
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("Ksnsupload_type", 0);
            intent3.putExtra("sns_kemdia_path", this.f196907f);
            oq4.l.j(this, "sns", ".ui.SnsUploadUI", intent3, null);
            finish();
            return;
        }
        Intent intent4 = new Intent(this, (Class<?>) ChattingUI.class);
        intent4.putExtra("Chat_User", stringArrayListExtra.get(0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent4);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/tools/ShareImageRedirectUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/tools/ShareImageRedirectUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImageRedirectUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), this);
        if (zA) {
            F6();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImageRedirectUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImageRedirectUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            return;
        }
        if (iArr[0] == 0) {
            F6();
        } else {
            tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new s7(this), new t7(this));
        }
    }
}
