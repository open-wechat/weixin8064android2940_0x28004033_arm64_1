package cr;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public class y implements qc {

    /* renamed from: d */
    public final /* synthetic */ z f205461d;

    public y(z zVar) {
        this.f205461d = zVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f205461d.f205464e.onActivityResult(i16, i17, intent);
    }
}
