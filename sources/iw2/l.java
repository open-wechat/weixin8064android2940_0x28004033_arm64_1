package iw2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class l implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f274806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f274807b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f274808c;

    public l(di5.p pVar, List list, HashMap map) {
        this.f274806a = pVar;
        this.f274807b = list;
        this.f274808c = map;
    }

    @Override // dw2.x
    public final void a(Map map) {
        kotlin.jvm.internal.o.d(map);
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            di5.p pVar = this.f274806a;
            List list = this.f274807b;
            if (!zHasNext) {
                pVar.invoke(Boolean.TRUE, list);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!((hw2.m) ((dw2.u) entry.getValue())).B) {
                m2.e("GameLife.ConversationLogic", "invalid contact, bind conversation failed!", null);
                pVar.invoke(Boolean.FALSE, list);
                return;
            }
            List<i> list2 = (List) this.f274808c.get(entry.getKey());
            if (list2 != null) {
                for (i iVar : list2) {
                    Object value = entry.getValue();
                    kotlin.jvm.internal.o.e(value, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.contact.GameLifeContact");
                    hw2.m mVar = (hw2.m) value;
                    iVar.getClass();
                    iVar.F = mVar;
                    d3 d3VarE0 = mVar.E0();
                    iVar.H = d3VarE0.l2();
                    CharSequence charSequenceBa = d3VarE0.C2;
                    if (charSequenceBa == null) {
                        charSequenceBa = ((w90.e) ((x90.x) n0.c(x90.x.class))).Ba(a3.f181960a, iVar.H);
                    }
                    iVar.G = charSequenceBa;
                }
            }
        }
    }
}
