package nk4;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import lf0.g;
import oh5.f0;
import pp2.f5;
import rj2.e;
import wq4.gm6;

/* loaded from: classes2.dex */
public final class b extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e8i;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("KEY_JSON_STRING");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((f5) n0.c(f5.class)).getClass();
        Activity context = getContext();
        o.g(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            g gVar = new g(stringExtra);
            try {
            } catch (Exception e16) {
                m2.m("safeGetInt", "", e16);
            }
            int i16 = gVar.has("enterScene") ? gVar.getInt("enterScene") : 18;
            g gVarB = gVar.b("templateInfo");
            String strOptString = gVarB != null ? gVarB.optString(d4.COL_ID) : null;
            e eVar = new e(1, i16, 19);
            if (strOptString != null) {
                gm6 gm6Var = new gm6();
                gm6Var.f400051d = strOptString;
                gm6Var.f400052e = 3;
                eVar.f346553g = gm6Var;
            }
            m mVarC = n0.c(w00.e.class);
            o.f(mVarC, "getService(...)");
            w00.e.Hc((w00.e) mVarC, context, eVar, null, 4, null);
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.finish();
        }
    }
}
