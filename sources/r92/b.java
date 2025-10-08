package r92;

import com.tencent.mm.plugin.finder.live.mic.custom.LiveCustomRoomLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LiveCustomRoomLayoutView f343549d;

    /* renamed from: e */
    public final /* synthetic */ c f343550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(LiveCustomRoomLayoutView liveCustomRoomLayoutView, c cVar) {
        super(0);
        this.f343549d = liveCustomRoomLayoutView;
        this.f343550e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        LiveCustomRoomLayoutView liveCustomRoomLayoutView = this.f343549d;
        d f105819w = liveCustomRoomLayoutView.getF105819w();
        f0 f0Var2 = f0.f319900a;
        c cVar = this.f343550e;
        if (f105819w != null) {
            LinkedList linkedList = ((e) f105819w).f343557f;
            int size = linkedList.size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < size; i16++) {
                Object obj = linkedList.get(i16);
                o.f(obj, "get(...)");
                l92.a aVar = (l92.a) obj;
                arrayList.add(f105819w.a(i16));
                arrayList2.add(aVar.f296807b);
                m2.j(cVar.f343551a, "addView index:" + i16 + " layoutInfo:" + aVar, null);
            }
            liveCustomRoomLayoutView.removeAllViews();
            if (arrayList.size() <= 0 || arrayList.size() != arrayList2.size()) {
                m2.j(cVar.f343551a, "viewList size:" + arrayList.size() + ", layoutInfoList size:" + arrayList2.size(), null);
            } else {
                cVar.c(arrayList);
                cVar.b(arrayList, f105819w, liveCustomRoomLayoutView);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(cVar.f343551a, "notifyUpdate layoutAdapter = null", null);
        }
        return f0Var2;
    }
}
