package qu1;

import android.content.Context;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;

/* loaded from: classes10.dex */
public class j implements y {

    /* renamed from: a */
    public final Context f340206a;

    /* renamed from: b */
    public final int f340207b;

    /* renamed from: c */
    public final int f340208c;

    public j(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f340206a = context;
        this.f340207b = i16;
        this.f340208c = i17;
    }

    @Override // qu1.y
    public void a(i item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        LinkedList linkedList = new LinkedList();
        if (item instanceof l) {
            LinkedList linkedList2 = ((l) item).f340211b;
            ArrayList arrayList = new ArrayList(d0.q(linkedList2, 10));
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((EmojiGroupInfo) it.next()).field_productID);
            }
            linkedList.addAll(arrayList);
        } else if (item instanceof k) {
            linkedList.add(((k) item).f340209a.field_productID);
        }
        com.tencent.mm.plugin.emoji.model.l lVar = new com.tencent.mm.plugin.emoji.model.l(this.f340206a, linkedList);
        kotlinx.coroutines.l.d(lVar.f92179d, null, null, new com.tencent.mm.plugin.emoji.model.k(lVar, null), 3, null);
    }
}
