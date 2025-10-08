package mt1;

import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wk5.n0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f306553a = new a();

    /* renamed from: b */
    public static final LinkedList f306554b;

    static {
        LinkedList linkedList = new LinkedList();
        f306554b = linkedList;
        Object objM = j1.u().d().m(y2.USERINFO_EMOJI_EASTER_EGG_BLOCK_LIST_STRING, null);
        String str = objM instanceof String ? (String) objM : null;
        if (str != null) {
            List listB0 = n0.b0(str, new String[]{"#"}, false, 0, 6, null);
            synchronized (linkedList) {
                linkedList.addAll(listB0);
            }
        }
    }

    public final void a() {
        j1.u().d().x(y2.USERINFO_EMOJI_EASTER_EGG_BLOCK_LIST_STRING, ph5.n0.e0(f306554b, "#", null, null, 0, null, null, 62, null));
    }
}
