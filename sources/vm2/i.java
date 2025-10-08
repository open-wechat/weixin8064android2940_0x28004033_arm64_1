package vm2;

import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;

/* loaded from: classes.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.m implements di5.a {
    public i(Object obj) {
        super(0, obj, m.class, "onClickModify", "onClickModify()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        Button button;
        m mVar = (m) this.receiver;
        String str = mVar.f384656h;
        if (str == null) {
            str = "";
        }
        i80.v vVar = new i80.v(str, 0, q3.e(str, o3.MODE_CHINESE_AS_2) + 1, new h(mVar));
        AppCompatActivity appCompatActivity = mVar.f384639d;
        vVar.f268238h = appCompatActivity.getResources().getString(R.string.evs);
        vVar.f268239i = 1;
        vVar.f268236f = mVar.f384658m;
        vVar.f268237g = mVar.f384659n;
        vVar.f268241k = new e(mVar);
        vVar.f268242l = new d(mVar);
        mVar.f384657i = vVar;
        i80.q qVar = (i80.q) n0.c(i80.q.class);
        i80.v vVar2 = mVar.f384657i;
        ((h80.m) qVar).getClass();
        ok3.a.a(appCompatActivity, vVar2);
        i80.v vVar3 = mVar.f384657i;
        if (vVar3 != null && (button = vVar3.f268240j) != null) {
            mVar.m(button, "product_title_finish_button", 8);
        }
        return oh5.f0.f319900a;
    }
}
