package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import dz0.w6;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.c9;
import pp2.f5;
import wq4.kr2;
import wq4.nk2;
import wq4.xb4;

/* loaded from: classes2.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f117765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f117766e;

    public m2(j9 j9Var, o2 o2Var) {
        this.f117765d = j9Var;
        this.f117766e = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ra raVar;
        nk2 nk2Var;
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderRedPackWidget$refreshRedPack$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j9 j9Var = this.f117765d;
        if (j9Var != null && (raVar = j9Var.f99559c) != null && (nk2Var = raVar.N) != null && (byteString = nk2Var.getByteString(11)) != null) {
            xb4 xb4Var = new xb4();
            xb4Var.parseFrom(byteString.g());
            String string = xb4Var.getString(0);
            String string2 = xb4Var.getString(1);
            o2 o2Var = this.f117766e;
            if (string != null && string2 != null) {
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                AppCompatActivity appCompatActivity = o2Var.f117788a;
                int integer = xb4Var.getInteger(2);
                a20 a20Var = a20.f118939a;
                j0Var.sh(appCompatActivity, string, string2, integer, "", (Boolean) ((q32.a) ((oh5.n) a20.Q3).getValue()).p());
            }
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ke(5, 2, "");
            kr2 kr2VarB0 = ((w6) bv4.n0.c(w6.class)).ke().b0("FinderProfileBanner", np2.c.e(o2Var.f117788a));
            ra raVarR = c9.r(((w6) bv4.n0.c(w6.class)).ke(), "FinderProfileBanner", np2.c.e(o2Var.f117788a), false, false, 12, null);
            if (raVarR != null && kr2VarB0 != null) {
                fk2.q2.i(fk2.q2.f230565a, "3", raVarR, kr2VarB0, 2, o2Var.f117789b, 0, null, 0, 0, 480, null);
            }
            o2.a(o2Var, 1);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q("FinderMyTab");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderRedPackWidget$refreshRedPack$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
