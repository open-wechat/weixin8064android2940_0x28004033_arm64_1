package cr;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public class t implements qc {

    /* renamed from: d */
    public final /* synthetic */ u f205449d;

    public t(u uVar) {
        this.f205449d = uVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f205449d.f205452f.onActivityResult(i16, i17, intent);
    }
}
