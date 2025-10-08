package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.qy4;

/* loaded from: classes2.dex */
public final class p4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f96976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f96977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f96978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qy4 f96979g;

    public p4(boolean z16, Activity activity, String str, qy4 qy4Var) {
        this.f96976d = z16;
        this.f96977e = activity;
        this.f96978f = str;
        this.f96979g = qy4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        StringBuilder sb6 = new StringBuilder("dialog ok isInstall:");
        boolean z16 = this.f96976d;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", sb6.toString(), null);
        qy4 qy4Var = this.f96979g;
        Activity context = this.f96977e;
        if (z16) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.e1 e1Var = b32.e1.f11547a;
            String string = qy4Var.getString(9);
            e1Var.c(context, this.f96978f, string != null ? string : "", 3);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var, 1, "miaojian_createsame_tips", "{\"if_has_set\": 1}", jzVar != null ? jzVar.J3() : null, null, 16, null);
            return;
        }
        qc0.s sVar = (qc0.s) bv4.n0.c(qc0.s.class);
        String string2 = qy4Var.getString(8);
        String str = string2 != null ? string2 : "";
        String string3 = qy4Var.getString(4);
        kotlin.jvm.internal.o.d(string3);
        ((d80.j) sVar).da(context, str, string3);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        fk2.f3 f3Var2 = (fk2.f3) mVarC2;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.f3.Ma(f3Var2, 1, "miaojian_createsame_tips", "{\"if_has_set\": 0}", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
