package hv2;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.ipcinvoker.r;
import vt2.e1;
import vt2.f1;

/* loaded from: classes9.dex */
public final class l implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f265331d;

    public l(f1 f1Var) {
        this.f265331d = f1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        f1 f1Var = this.f265331d;
        if (bundle == null) {
            if (f1Var != null) {
                f1Var.a(null);
                return;
            }
            return;
        }
        String string = bundle.getString("appid");
        String string2 = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
        bundle.getString("wepkg_id");
        if (f1Var != null) {
            e1 e1Var = new e1();
            e1Var.f386063a = string;
            e1Var.f386064b = string2;
            f1Var.a(e1Var);
        }
    }
}
