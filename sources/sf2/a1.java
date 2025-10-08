package sf2;

import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.wcdb.core.Database;

/* loaded from: classes2.dex */
public class a1 extends y0 {
    public a1() {
        ld0 ld0Var = new ld0();
        ld0Var.D0().setDisplayid(Database.DictDefaultMatchValue);
        super(ld0Var);
    }

    @Override // sf2.y0, c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // sf2.y0, c75.c
    public int h() {
        return 4;
    }
}
