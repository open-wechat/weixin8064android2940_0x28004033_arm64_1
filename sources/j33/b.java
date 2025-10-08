package j33;

import android.app.Dialog;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;

/* loaded from: classes8.dex */
public final class b extends d0 {
    @Override // l23.c0
    public String f() {
        return "hideLoading";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        o.g(data, "data");
        m2.j("MBJsApiHideLoading", "invoke", null);
        Dialog dialog = a.f276521a;
        if (dialog != null) {
            dialog.dismiss();
        }
        a.f276521a = null;
        return k();
    }
}
