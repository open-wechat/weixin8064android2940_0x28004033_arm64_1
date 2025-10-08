package xy;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import java.util.List;
import wk5.n0;

/* loaded from: classes7.dex */
public final class l implements v9 {

    /* renamed from: d */
    public final /* synthetic */ q f428286d;

    public l(q qVar) {
        this.f428286d = qVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        q qVar = this.f428286d;
        if (i16 != 101 || i17 != -1 || intent == null) {
            qVar.b("Failed to get username after selection,requestCode fail");
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ArrayList arrayListP1 = x8.P1((String[]) n0.b0(stringExtra, new String[]{","}, false, 0, 6, null).toArray(new String[0]));
        boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
        if (arrayListP1 == null || arrayListP1.isEmpty()) {
            qVar.b("Failed to get username after selection");
            return;
        }
        qVar.f428300f = booleanExtra;
        List list = qVar.f428299e;
        kotlin.jvm.internal.o.d(arrayListP1);
        ((ArrayList) list).addAll(arrayListP1);
        kotlinx.coroutines.l.d(qVar.f428243c, null, null, new m(qVar, null), 3, null);
    }
}
