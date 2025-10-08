package ox0;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import com.tencent.mm.ui.v9;

/* loaded from: classes7.dex */
public final class x1 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v9 f322988d;

    public x1(v9 v9Var) {
        this.f322988d = v9Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        v9 v9Var = this.f322988d;
        if (v9Var != null) {
            v9Var.mmOnActivityResult(i16, i17, intent);
        }
    }
}
