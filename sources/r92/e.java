package r92;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.finder.live.mic.custom.LiveCustomRoomLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.d0;
import wa2.m0;
import wa2.o0;
import wk5.n0;
import xd2.p;

/* loaded from: classes14.dex */
public abstract class e extends d {

    /* renamed from: b */
    public final Context f343553b;

    /* renamed from: c */
    public final m0 f343554c;

    /* renamed from: d */
    public final o0 f343555d;

    /* renamed from: e */
    public final HashMap f343556e;

    /* renamed from: f */
    public final LinkedList f343557f;

    public e(Context context, m0 pluginAbility, o0 service) {
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
        this.f343553b = context;
        this.f343554c = pluginAbility;
        this.f343555d = service;
        this.f343556e = new HashMap();
        this.f343557f = new LinkedList();
        new Rect();
    }

    public abstract View d(l92.a aVar, int i16);

    public l92.a e(int i16) {
        Object obj = this.f343557f.get(i16);
        o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    public final int f(l92.a aVar) {
        p pVar = aVar.f296806a;
        if (o.b(pVar != null ? pVar.f422719a : null, this.f343554c.Y().o())) {
            return 1;
        }
        p pVar2 = aVar.f296806a;
        if (pVar2 == null || aVar.f296807b.f296838h) {
            return (pVar2 == null && aVar.f296807b.f296838h) ? 3 : 0;
        }
        return 2;
    }

    public abstract String g();

    public final void h(LinkedList data, Rect viewRect) {
        LiveCustomRoomLayoutView liveCustomRoomLayoutView;
        d dVar;
        g gVarB;
        Object next;
        o.g(data, "data");
        o.g(viewRect, "viewRect");
        m2.j(g(), "updateData data: " + data, null);
        ArrayList arrayList = new ArrayList(d0.q(data, 10));
        Iterator it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(((l92.a) it.next()).b());
        }
        HashMap map = this.f343556e;
        Iterator it5 = map.entrySet().iterator();
        m2.j("FinderLiveMicBaseVoiceRoomAdapter", "checkRemoveCacheView before: " + map.size(), null);
        while (it5.hasNext()) {
            Object key = ((Map.Entry) it5.next()).getKey();
            o.f(key, "<get-key>(...)");
            List listB0 = n0.b0((String) key, new String[]{"@"}, false, 0, 6, null);
            String str = listB0.isEmpty() ^ true ? (String) listB0.get(0) : "";
            String str2 = str != null ? str : "";
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it6.next();
                    if (o.b((String) next, str2)) {
                        break;
                    }
                }
            }
            if (next == null) {
                it5.remove();
            }
        }
        m2.j("FinderLiveMicBaseVoiceRoomAdapter", "checkRemoveCacheView after: " + map.size(), null);
        LinkedList linkedList = this.f343557f;
        linkedList.clear();
        linkedList.addAll(data);
        f fVar = this.f343552a;
        if (fVar == null || (dVar = (liveCustomRoomLayoutView = (LiveCustomRoomLayoutView) fVar).f105819w) == null || (gVarB = dVar.b()) == null) {
            return;
        }
        gVarB.a(liveCustomRoomLayoutView);
        liveCustomRoomLayoutView.setTag(((c) gVarB).f343551a);
    }
}
