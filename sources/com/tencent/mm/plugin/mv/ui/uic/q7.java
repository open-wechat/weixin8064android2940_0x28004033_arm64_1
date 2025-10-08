package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import wq4.i72;

/* loaded from: classes9.dex */
public final class q7 extends UIComponent {

    /* renamed from: d */
    public g8 f142573d;

    /* renamed from: e */
    public boolean f142574e;

    /* renamed from: f */
    public long f142575f;

    /* renamed from: g */
    public String f142576g;

    /* renamed from: h */
    public final m8 f142577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142577h = new m8();
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(c75.s0 r20, xa3.u r21, int r22) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.q7.B3(c75.s0, xa3.u, int):void");
    }

    public final String C3(xa3.u uVar) {
        boolean zE = xa3.u.A.e(uVar);
        da3.i1 i1Var = da3.i1.f209471a;
        if (!zE) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            String string = ((n0) c1VarA).f142495i.getString(8);
            if (string != null) {
                if (!(string.length() > 0)) {
                    string = null;
                }
                if (string != null) {
                    StringBuilder sb6 = new StringBuilder("thumb_");
                    byte[] bytes = string.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    sb6.append(rj.k.g(bytes));
                    String strO = new com.tencent.mm.vfs.r6(i1Var.b(sb6.toString())).o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    if (com.tencent.mm.vfs.w6.k(strO)) {
                        return strO;
                    }
                }
            }
        }
        String str = uVar.f421965b;
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null && com.tencent.mm.vfs.w6.k(str)) {
                return str;
            }
        }
        String str2 = uVar.f421968e;
        if (str2 != null) {
            if (!(str2.length() > 0)) {
                str2 = null;
            }
            if (str2 != null) {
                StringBuilder sb7 = new StringBuilder("thumb_");
                byte[] bytes2 = str2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                sb7.append(rj.k.g(bytes2));
                String strO2 = new com.tencent.mm.vfs.r6(i1Var.b(sb7.toString())).o();
                kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                if (com.tencent.mm.vfs.w6.k(strO2)) {
                    return strO2;
                }
            }
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(activity2).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        n0 n0Var = (n0) c1VarA2;
        String str3 = n0Var.f142500q.f408275d;
        if (str3 != null) {
            if (!(str3.length() > 0)) {
                str3 = null;
            }
            if (str3 != null && com.tencent.mm.vfs.w6.k(str3)) {
                return str3;
            }
        }
        String string2 = n0Var.f142495i.getString(8);
        if (string2 != null) {
            if (!(string2.length() > 0)) {
                string2 = null;
            }
            if (string2 != null) {
                StringBuilder sb8 = new StringBuilder("thumb_");
                byte[] bytes3 = string2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
                sb8.append(rj.k.g(bytes3));
                String strO3 = new com.tencent.mm.vfs.r6(i1Var.b(sb8.toString())).o();
                kotlin.jvm.internal.o.f(strO3, "getAbsolutePath(...)");
                if (com.tencent.mm.vfs.w6.k(strO3)) {
                    return strO3;
                }
            }
        }
        return null;
    }

    public final void D3(xa3.u uVar, boolean z16, int i16) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        i72 i72Var = n0Var.f142495i;
        String str = n0Var.f142499p;
        if (i72Var == null || uVar == null || str == null) {
            return;
        }
        String string = i72Var.getString(8);
        if (string == null || string.length() == 0) {
            try {
                da3.i1 i1Var = da3.i1.f209471a;
                StringBuilder sb6 = new StringBuilder("thumb_");
                byte[] bytes = "DEFAULT_TEXT_STATUS_MUSIC_THUMB_PATH".getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                sb6.append(rj.k.g(bytes));
                String strO = new com.tencent.mm.vfs.r6(i1Var.b(sb6.toString())).o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                if (!com.tencent.mm.vfs.w6.k(strO)) {
                    Resources resources = getContext().getResources();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(R.drawable.cjn));
                    arrayList.add(resources);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "setTextStatus", "(Lcom/tencent/mm/plugin/mv/model/MusicMv;ZI)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "setTextStatus", "(Lcom/tencent/mm/plugin/mv/model/MusicMv;ZI)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapDecodeResource, 100, Bitmap.CompressFormat.PNG, strO, true);
                    string = strO;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMvShareUIC", "save default text status thumb fail! " + e16.getLocalizedMessage(), null);
            }
        }
        ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
        Activity context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        s44.c1 c1Var = new s44.c1();
        c1Var.b("1016");
        c1Var.f351811a.f218981e = string;
        c1Var.f("music_player@inner");
        c1Var.g(i72Var.getString(0));
        c1Var.e("http://wxapp.tc.qq.com/258/20304/stodownload?m=2009416463c227ad5a09b4fcf23bf985&filekey=30340201010420301e020201020402534804102009416463c227ad5a09b4fcf23bf9850202042e040d00000004627466730000000131&hy=SH&storeid=32303231303331383139353931363030306366646534303030303030303037636638353130393030303030313032&bizid=1023");
        int i17 = 5;
        c1Var.d(i72Var.getString(5));
        c1Var.h(str);
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "1";
        j0Var.f219191f = db3.c0.a(i72Var, uVar);
        c1Var.c(ph5.b0.c(j0Var));
        s44.d1 d1Var = c1Var.f351811a;
        d1Var.f218983g = false;
        ((StatusThirdShareFeatureService) g0Var).ma(context2, 1, d1Var);
        Activity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context3).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        n0 n0Var2 = (n0) c1VarA2;
        xa3.j0 j0Var2 = xa3.j0.f421921a;
        Activity context4 = getContext();
        if (i16 != 3) {
            i17 = z16 ? 4 : 3;
        }
        j0Var2.f(context4, i72Var, uVar, 3, 0, i17, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var2.D3(), (576 & 256) != 0 ? 1 : n0Var2.B3(), (576 & 512) != 0 ? "" : null, (576 & 1024) != 0 ? 2 : n0Var2.E);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f142575f = System.currentTimeMillis();
        ((s02.i) ((vz1.v3) bv4.n0.c(vz1.v3.class))).getClass();
        String strA = z02.a.a();
        kotlin.jvm.internal.o.f(strA, "getSearchId(...)");
        this.f142576g = strA;
    }
}
