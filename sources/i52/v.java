package i52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.qc;
import fk2.x1;
import java.util.ArrayList;
import ph5.c1;

/* loaded from: classes3.dex */
public final class v implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f267120d;

    public v(Context context) {
        this.f267120d = context;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (i16 == 1014) {
            String str = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames")) == null) ? null : (String) ph5.n0.X(stringArrayListExtra);
            x1 x1Var = x1.f230685a;
            Context context = this.f267120d;
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("result", Integer.valueOf(i17 == -1 ? 0 : 1));
            lVarArr[1] = new oh5.l("share_to_username", str);
            lVarArr[2] = new oh5.l("share_dst_scene", Integer.valueOf(d3.E4(str) ? 3 : 2));
            x1.g(x1Var, context, "share_comment", false, c1.j(lVarArr), 4, null);
        }
    }
}
