package do4;

import com.tencent.mm.app.q2;
import rg0.j1;

/* loaded from: classes10.dex */
public class j extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        j1.i().c(new i(this, str));
    }
}
