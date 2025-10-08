package pp3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.setting.ui.fixtools.FixSearchUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import com.tencent.mm.vfs.w6;
import rg0.j1;
import ur.b1;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixSearchUI f329653d;

    public c(FixSearchUI fixSearchUI) {
        this.f329653d = fixSearchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FixSearchUI", "delete fts db, and kill process", null);
        es2.p.d(24);
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().h());
        sb6.append("FTS5IndexMicroMsg_encrypt.db");
        String string = sb6.toString();
        String[] strArr = {"", "-journal", "-wal", "-shm"};
        for (int i17 = 0; i17 < 4; i17++) {
            String str = string + strArr[i17];
            m2.j("MicroMsg.FixSearchUI", "deleteIndexDB %s %s", str, Boolean.valueOf(w6.k(str)));
            w6.h(str);
        }
        FixSearchUI fixSearchUI = this.f329653d;
        fixSearchUI.finish();
        qp4.o oVar = qp4.p.f338844a;
        if (oVar != null) {
            AppCompatActivity context = fixSearchUI.getContext();
            ((b1) oVar).getClass();
            nb.c(context);
        }
    }
}
