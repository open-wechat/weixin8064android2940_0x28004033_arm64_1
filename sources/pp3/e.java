package pp3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.setting.ui.fixtools.FixSearchUI;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import com.tencent.mm.vfs.w6;
import mh4.e3;
import ur.b1;

/* loaded from: classes9.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixSearchUI f329655d;

    public e(FixSearchUI fixSearchUI) {
        this.f329655d = fixSearchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FixSearchUI", "delete topstory template, and kill process", null);
        w6.f(o1.f(1).l());
        e3.e(31);
        FixSearchUI fixSearchUI = this.f329655d;
        fixSearchUI.finish();
        qp4.o oVar = qp4.p.f338844a;
        if (oVar != null) {
            AppCompatActivity context = fixSearchUI.getContext();
            ((b1) oVar).getClass();
            nb.c(context);
        }
    }
}
