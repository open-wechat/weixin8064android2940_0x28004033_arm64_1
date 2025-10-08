package com.tencent.mm.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.TalkRoomUitlEvent;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import tw4.u7;

@cv4.b
/* loaded from: classes7.dex */
public final class f7 extends bv4.w implements qo4.q1, com.tencent.mm.modelbase.d1, vj.r6, qo4.p1 {
    public Bitmap Ba(Activity activity, int i16, int i17, Intent intent) {
        if (i17 != -1) {
            return null;
        }
        if (i16 == 2) {
            if (intent == null) {
                return null;
            }
            Intent intent2 = new Intent(activity, (Class<?>) ImageCropUI.class);
            intent2.putExtra("CropImageMode", 1);
            intent2.putExtra("CropImage_Filter", true);
            intent2.putExtra("CropImage_OutputPath", vj0.b.j() + "temp.avatar");
            intent2.putExtra("CropImage_ImgPath", (String) null);
            intent2.putExtra("CropImage_from_scene", 3);
            com.tencent.mm.ui.tools.p0.a(activity, intent, intent2, vj0.b.j(), 4, null);
            return null;
        }
        if (i16 != 3) {
            if (i16 != 4 || intent == null) {
                return null;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            if (stringExtra == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerModelCallback", "crop picture failed", null);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerModelCallback", "crop picture path %s ", stringExtra);
            return com.tencent.mm.sdk.platformtools.x.d0(stringExtra);
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        Context applicationContext = activity.getApplicationContext();
        String strJ = vj0.b.j();
        ((i70.e) oVar).getClass();
        String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strJ);
        if (strB == null) {
            return null;
        }
        Intent intent3 = new Intent(activity, (Class<?>) ImageCropUI.class);
        intent3.putExtra("CropImageMode", 1);
        intent3.putExtra("CropImage_OutputPath", vj0.b.j() + "temp.avatar");
        intent3.putExtra("CropImage_ImgPath", strB);
        intent3.putExtra("CropImage_from_scene", 3);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        arrayList.add(intent3);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/app/WorkerModelCallbackImpl", "setAvatarResult", "(Landroid/app/Activity;IILandroid/content/Intent;)Landroid/graphics/Bitmap;", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return null;
    }

    public void Ca() {
        dv0.y1.aa().h(7);
    }

    public com.tencent.mm.modelbase.n1 aa(int i16, boolean z16) {
        if (z16) {
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.r0.fa().q0(i16);
        }
        mv0.g0 g0Var = new mv0.g0(i16);
        n8.e().g(g0Var);
        return g0Var;
    }

    public String da(String str, boolean z16) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        if (com.tencent.mm.pluginsdk.model.app.w.i(str, z16, false) == null) {
            return "";
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        return com.tencent.mm.pluginsdk.model.app.w.i(str, z16, false).field_packageName;
    }

    public boolean fa(Context context, String str) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        return com.tencent.mm.pluginsdk.model.app.w.q(context, str);
    }

    public boolean ga(String str) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        return com.tencent.mm.pluginsdk.model.app.w.s(str);
    }

    public void ma(Context context, String str, String str2, String str3, int i16, int i17, int i18, String str4, long j16, String str5) {
        if (vt2.a1.a() != null) {
            ((com.tencent.mm.game.report.c) td0.a.a()).d(context, str, str2, str3, i16, i17, i18, str4, j16, str5, "", 0);
        }
    }

    public void sa() {
        TalkRoomUitlEvent talkRoomUitlEvent = new TalkRoomUitlEvent();
        talkRoomUitlEvent.f52224g.getClass();
        talkRoomUitlEvent.e();
    }

    public boolean ya(Activity activity) {
        if (eo.i.b()) {
            com.tencent.mm.pluginsdk.ui.tools.g7.d(activity, 2, 1, 5, null);
            return true;
        }
        u7.k(activity, null);
        return false;
    }
}
