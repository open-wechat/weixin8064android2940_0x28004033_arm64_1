package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;
import wq4.nk2;
import wq4.xb4;

/* loaded from: classes2.dex */
public final class u10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.j9 f127969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t40 f127970e;

    public u10(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var, t40 t40Var) {
        this.f127969d = j9Var;
        this.f127970e = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        nk2 nk2Var;
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f127970e;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = this.f127969d;
        if (j9Var != null && (raVar = j9Var.f99559c) != null && (nk2Var = raVar.N) != null && (byteString = nk2Var.getByteString(11)) != null) {
            xb4 xb4Var = new xb4();
            xb4Var.parseFrom(byteString.g());
            String string = xb4Var.getString(0);
            String string2 = xb4Var.getString(1);
            if (string != null && string2 != null) {
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Activity context = t40Var.getContext();
                int integer = xb4Var.getInteger(2);
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                j0Var.sh(context, string, string2, integer, "", (Boolean) ((q32.a) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.Q3).getValue()).p());
            }
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ke(5, 2, "");
        }
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreateFinderEntrance");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("CreateFinderEntrance");
        if (raVarI0 != null && kr2VarG0 != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context2 = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
