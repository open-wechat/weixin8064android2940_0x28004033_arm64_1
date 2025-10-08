package b32;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import wq4.qy4;

/* loaded from: classes2.dex */
public final class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f11538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qy4 f11539f;

    public c1(boolean z16, Context context, qy4 qy4Var) {
        this.f11537d = z16;
        this.f11538e = context;
        this.f11539f = qy4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        StringBuilder sb6 = new StringBuilder("dialog ok isInstall:");
        boolean z16 = this.f11537d;
        sb6.append(z16);
        m2.j("Finder.FinderSdkShareApi", sb6.toString(), null);
        qy4 qy4Var = this.f11539f;
        Context context = this.f11538e;
        if (z16) {
            e1 e1Var = e1.f11547a;
            String string = qy4Var.getString(7);
            if (string == null) {
                string = "";
            }
            String string2 = qy4Var.getString(9);
            e1Var.c(context, string, string2 != null ? string2 : "", 1);
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var, 1, "miaojian_post_tips", "{\"if_has_set\": 1}", jzVar != null ? jzVar.J3() : null, null, 16, null);
            return;
        }
        qc0.s sVar = (qc0.s) bv4.n0.c(qc0.s.class);
        String string3 = qy4Var.getString(8);
        String str = string3 != null ? string3 : "";
        String string4 = qy4Var.getString(4);
        kotlin.jvm.internal.o.d(string4);
        ((d80.j) sVar).da(context, str, string4);
        bv4.m mVarC2 = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        f3 f3Var2 = (f3) mVarC2;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var2, 1, "miaojian_post_tips", "{\"if_has_set\": 0}", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
