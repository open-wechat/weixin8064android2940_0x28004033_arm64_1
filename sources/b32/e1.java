package b32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import tw4.g4;
import wq4.qy4;
import wq4.ry4;

/* loaded from: classes2.dex */
public final class e1 {

    /* renamed from: a */
    public static final e1 f11547a = new e1();

    public com.tencent.mm.ui.widget.dialog.g0 a(Context context, qy4 qy4Var) {
        boolean zAa;
        kotlin.jvm.internal.o.g(context, "context");
        if (qy4Var == null || x8.K0(qy4Var.getString(9))) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var, 1, "post_actionsheet_miaojian", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
            return null;
        }
        if (x8.K0(qy4Var.getString(9))) {
            zAa = false;
        } else {
            qc0.s sVar = (qc0.s) bv4.n0.c(qc0.s.class);
            String string = qy4Var.getString(9);
            if (string == null) {
                string = "";
            }
            String string2 = qy4Var.getString(10);
            if (string2 == null) {
                string2 = "";
            }
            zAa = ((d80.j) sVar).aa(context, string, string2);
        }
        if (zAa) {
            bv4.m mVarC2 = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            f3 f3Var2 = (f3) mVarC2;
            String string3 = qy4Var.getString(7);
            String str = string3 == null ? "" : string3;
            jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var2, 1, "post_actionsheet_miaojian", str, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
            bv4.m mVarC3 = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            f3 f3Var3 = (f3) mVarC3;
            jz jzVar3 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var3, 0, "miaojian_post_tips", "{\"if_has_set\": 1}", jzVar3 != null ? jzVar3.J3() : null, null, 16, null);
        } else {
            bv4.m mVarC4 = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            f3 f3Var4 = (f3) mVarC4;
            jz jzVar4 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var4, 1, "post_actionsheet_miaojian", "", jzVar4 != null ? jzVar4.J3() : null, null, 16, null);
            bv4.m mVarC5 = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            f3 f3Var5 = (f3) mVarC5;
            jz jzVar5 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var5, 0, "miaojian_post_tips", "{\"if_has_set\": 0}", jzVar5 != null ? jzVar5.J3() : null, null, 16, null);
        }
        String strCa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(context, qy4Var.getString(4));
        String str2 = strCa != null ? strCa : "";
        return tw4.e1.z(context, zAa ? context.getString(R.string.f3a, str2) : context.getString(R.string.f3_, str2), "", context.getString(R.string.x1), context.getString(R.string.sg), new c1(zAa, context, qy4Var), d1.f11544d);
    }

    public void b(int i16, HashMap actionMap, g4 g4Var, Activity context) {
        LinkedList list;
        kotlin.jvm.internal.o.g(actionMap, "actionMap");
        kotlin.jvm.internal.o.g(context, "context");
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        ry4 ry4Var = bVarV2 != null ? (ry4) bVarV2.D0().getCustom(5) : null;
        if (ry4Var != null && (list = ry4Var.getList(0)) != null) {
            int i17 = 0;
            for (Object obj : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                qy4 qy4Var = (qy4) obj;
                int i19 = i16 + i17;
                actionMap.put(Integer.valueOf(i19), qy4Var);
                if (g4Var != null) {
                    g4Var.f(i19, qy4Var.getString(0));
                }
                i17 = i18;
            }
        }
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var, 0, "post_actionsheet_miaojian", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public void c(Context context, String uri, String packageName, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uri, "uri");
        kotlin.jvm.internal.o.g(packageName, "packageName");
        m2.j("Finder.FinderSdkShareApi", "startPostAction " + packageName + ", " + uri, null);
        Intent intent = new Intent();
        intent.setData(Uri.parse(uri + "&finderScene=" + i16));
        intent.setPackage(packageName);
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderSdkShareApi", "startPostAction", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/api/FinderSdkShareApi", "startPostAction", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            m2.e("Finder.FinderSdkShareApi", "startPostAction: error " + e16.getMessage(), null);
        }
    }
}
