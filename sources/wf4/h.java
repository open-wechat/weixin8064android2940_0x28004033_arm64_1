package wf4;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class h extends z1 {

    /* renamed from: d */
    public final /* synthetic */ i f391654d;

    /* renamed from: e */
    public final /* synthetic */ j f391655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, j jVar) {
        super(false);
        this.f391654d = iVar;
        this.f391655e = jVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        a aVar = this.f391654d.f391665n;
        if (aVar != null) {
            aVar.c(this.f391655e);
        }
    }
}
