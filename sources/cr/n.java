package cr;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public class n implements qc {

    /* renamed from: d */
    public final /* synthetic */ o f205434d;

    public n(o oVar) {
        this.f205434d = oVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f205434d.f205437f.onActivityResult(i16, i17, intent);
    }
}
