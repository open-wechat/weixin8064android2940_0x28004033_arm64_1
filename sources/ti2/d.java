package ti2;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.j0;

/* loaded from: classes2.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public static void a(d dVar, ArrayList feeds, WxRecyclerAdapter adapter, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        dVar.getClass();
        o.g(feeds, "feeds");
        o.g(adapter, "adapter");
        if (z16 && !(!((ArrayList) j0.G(feeds, f.class)).isEmpty())) {
            feeds.add(new f());
            if (z17) {
                adapter.notifyItemInserted(feeds.size() - 1);
            }
        }
    }
}
