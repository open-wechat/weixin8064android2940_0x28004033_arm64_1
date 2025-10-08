package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.pluginsdk.ui.otherway.t;
import kotlin.jvm.internal.o;
import ob3.n;

/* loaded from: classes6.dex */
public final class l extends n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        return new k();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        ft4.f fVarD3 = D3();
        if (fVarD3 == null || ((k) fVarD3.getState()) == null) {
            return;
        }
        Object objA = m45.d.a(getIntent(), "KEY_ENHANCER");
        t tVar = objA instanceof t ? (t) objA : null;
        if (tVar != null) {
            fVarD3.v(new j(tVar));
        }
    }
}
