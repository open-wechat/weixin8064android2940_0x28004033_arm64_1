package cr;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public class w implements qc {

    /* renamed from: d */
    public final /* synthetic */ x f205455d;

    public w(x xVar) {
        this.f205455d = xVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f205455d.f205460f.onActivityResult(i16, i17, intent);
    }
}
