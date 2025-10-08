package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class vc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc f117419a;

    public vc(zc zcVar) {
        this.f117419a = zcVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[2];
        Activity context = this.f117419a.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = 0;
        lVarArr[0] = new oh5.l("parententerscene", jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(8)) : null);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("ProfilePublish");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("ProfilePublish");
        if (kr2VarG0 != null && raVarI0 != null && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) {
            i16 = 1;
        }
        lVarArr[1] = new oh5.l("is_red_dot", Integer.valueOf(i16));
        return ph5.c1.j(lVarArr);
    }
}
