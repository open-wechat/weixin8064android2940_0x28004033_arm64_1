package uv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;

/* loaded from: classes9.dex */
public final class g implements qc {

    /* renamed from: d */
    public final /* synthetic */ i f376257d;

    /* renamed from: e */
    public final /* synthetic */ Context f376258e;

    public g(i iVar, Context context) {
        this.f376257d = iVar;
        this.f376258e = context;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1002) {
            i iVar = this.f376257d;
            if (i17 == -1) {
                a aVar = iVar.f376263c;
                if (aVar != null) {
                    aVar.onSuccess();
                }
                m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video ,shareToTimeline success", null);
            } else {
                a aVar2 = iVar.f376263c;
                if (aVar2 != null) {
                    aVar2.onCancel();
                }
                m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video , shareToTimeline cancel", null);
            }
            ((MMFragmentActivity) this.f376258e).setMMOnFragmentActivityResult(null);
        }
    }
}
