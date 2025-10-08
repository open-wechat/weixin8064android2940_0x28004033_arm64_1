package fo1;

import android.widget.ProgressBar;
import com.tencent.mm.plugin.choosemsgfile.logic.ui.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.Date;

/* loaded from: classes13.dex */
public class c extends a {

    /* renamed from: f, reason: collision with root package name */
    public final long f232280f;

    public c(w wVar, long j16) {
        super(wVar);
        this.f232280f = j16;
    }

    @Override // fo1.a
    public long g() {
        return this.f232280f;
    }

    @Override // fo1.a
    public int h() {
        return 0;
    }

    @Override // fo1.a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void j(l lVar, int i16, a aVar) {
        w wVar = this.f232273a;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.a aVar2 = (com.tencent.mm.plugin.choosemsgfile.logic.ui.a) wVar;
        if (i16 != aVar2.getItemCount() - 1) {
            long jG = aVar2.v(i16 + 1).g();
            u2 u2Var = go1.d.f254804a;
            long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(jG));
            long j16 = this.f232280f;
            if (jA == com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(j16))) {
                lVar.f232299e.setVisibility(0);
                lVar.f232299e.setText(com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(j16), a3.f181960a));
                boolean zN = wVar.n();
                ProgressBar progressBar = lVar.f232300f;
                if (zN) {
                    progressBar.setVisibility(0);
                    return;
                } else {
                    progressBar.setVisibility(8);
                    return;
                }
            }
        }
        lVar.f232299e.setVisibility(8);
    }
}
