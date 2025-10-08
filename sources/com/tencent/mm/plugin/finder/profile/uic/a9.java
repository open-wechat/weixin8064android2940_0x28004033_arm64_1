package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(lb lbVar) {
        super(0);
        this.f116593d = lbVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        lb lbVar = this.f116593d;
        boolean z16 = lbVar.Q3().f123045r;
        fk2.p5 p5Var = fk2.p5.f230556a;
        if (z16) {
            Activity context = lbVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "description_fold", 1, null, false, 24, null);
        } else {
            Activity context2 = lbVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar2 != null ? jzVar2.J3() : null, "description_unfold", 1, null, false, 24, null);
        }
        return oh5.f0.f319900a;
    }
}
