package cr;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public class q implements qc {

    /* renamed from: d */
    public final /* synthetic */ r f205441d;

    public q(r rVar) {
        this.f205441d = rVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f205441d.f205445f.onActivityResult(i16, i17, intent);
    }
}
