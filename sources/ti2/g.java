package ti2;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.j0;

/* loaded from: classes2.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public static void a(g gVar, ArrayList feeds, WxRecyclerAdapter adapter, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        gVar.getClass();
        o.g(feeds, "feeds");
        o.g(adapter, "adapter");
        if (z16 && !(!((ArrayList) j0.G(feeds, i.class)).isEmpty())) {
            feeds.add(0, new i());
            if (z17) {
                adapter.notifyItemInserted(0);
            }
        }
    }
}
