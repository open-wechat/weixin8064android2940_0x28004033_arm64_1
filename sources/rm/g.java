package rm;

import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.Comparator;

/* loaded from: classes7.dex */
public class g implements Comparator {
    public g(h hVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((GroupToolItem) obj2).f60758f, ((GroupToolItem) obj).f60758f);
    }
}
