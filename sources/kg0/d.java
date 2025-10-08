package kg0;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public class d implements t6 {
    public d(String str) {
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return r6Var.getName().endsWith(".zst");
    }
}
