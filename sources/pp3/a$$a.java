package pp3;

import android.content.Intent;
import com.tencent.mm.plugin.setting.ui.fixtools.FixSearchUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.rc;
import rd5.t0;
import rg0.j1;
import zn1.a;

/* loaded from: classes7.dex */
public final /* synthetic */ class a$$a implements rc {
    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        int i17 = FixSearchUI.f150690i;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("select_chatrooms");
            if (d3.E4(stringExtra)) {
                e2 e2VarG1 = ((a) ((ao1.f) j1.s(ao1.f.class))).a().g1(stringExtra);
                e2VarG1.c1(0);
                ((a) ((ao1.f) j1.s(ao1.f.class))).a().replace(e2VarG1);
                ((t0) t0.f344539d).B(new a$$b());
            }
        }
    }
}
