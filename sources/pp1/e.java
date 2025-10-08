package pp1;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import qp1.n;
import tw4.e1;
import yp1.q;

/* loaded from: classes13.dex */
public class e extends q3 {

    /* renamed from: a */
    public final /* synthetic */ g f329377a;

    public e(g gVar) {
        this.f329377a = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        g gVar = this.f329377a;
        if (gVar.f329392m.f338736x.booleanValue()) {
            q qVar = (q) gVar.f329391l;
            WeImageButton weImageButton = qVar.f438330c;
            e1.G(weImageButton.getContext(), weImageButton.getContext().getString(R.string.hub), "", true, new yp1.e(qVar), new yp1.f(qVar));
            gVar.f329392m.f338736x = Boolean.FALSE;
        }
        n nVar = gVar.f329392m;
        long j16 = gVar.f329381b;
        long jElapsedRealtime = 0;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        }
        nVar.f338729t = (int) t1.j(jElapsedRealtime);
        sendEmptyMessageDelayed(4096, 250L);
    }
}
