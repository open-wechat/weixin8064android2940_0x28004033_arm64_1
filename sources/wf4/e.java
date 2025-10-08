package wf4;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class e extends z1 {

    /* renamed from: d */
    public final /* synthetic */ i f391640d;

    /* renamed from: e */
    public final /* synthetic */ j f391641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, j jVar) {
        super(false);
        this.f391640d = iVar;
        this.f391641e = jVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        a aVar = this.f391640d.f391665n;
        if (aVar != null) {
            aVar.a(this.f391641e);
        }
    }
}
