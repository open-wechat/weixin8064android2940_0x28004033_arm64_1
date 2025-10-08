package ol4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a */
    public static volatile boolean f320585a;

    public static void a() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().e());
        sb6.append("wenote/");
        r6 r6Var = new r6(sb6.toString());
        if (r6Var.m() && r6Var.w()) {
            return;
        }
        m2.j("MicroMsg.WNNoteInit", "record stg dir[%s] not exsit, create it", null);
        r6Var.H();
    }
}
