package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class da extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f116690a;

    public da(lb lbVar) {
        this.f116690a = lbVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5 p5Var = fk2.p5.f230556a;
            Activity context = this.f116690a.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "icon_avatar", 0, null, false, 24, null);
        }
    }
}
