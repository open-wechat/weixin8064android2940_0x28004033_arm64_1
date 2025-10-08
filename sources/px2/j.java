package px2;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.eg4;

/* loaded from: classes6.dex */
public final class j extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f331729a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Looper looper, k kVar) {
        super(looper);
        this.f331729a = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        Map map;
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 1) {
            k kVar = this.f331729a;
            Map map2 = kVar.f331748b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = kVar.f331749c;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (kotlin.jvm.internal.o.b(((LinkedHashMap) map).get((String) entry.getKey()), Boolean.TRUE)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            try {
                Iterator it5 = linkedHashMap.values().iterator();
                while (it5.hasNext()) {
                    HandOff handOffKa = ((mx2.i) bv4.n0.c(mx2.i.class)).ka(((HandOff) it5.next()).getId());
                    if (handOffKa != null) {
                        MultiTaskInfo multiTaskInfoIa = ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).Ia(handOffKa.getKey(), kVar.a(handOffKa));
                        if (multiTaskInfoIa != null) {
                            m2.j("HandOff.RequestProcessor", "processDelRequest multiTask", null);
                            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            com.tencent.mm.plugin.multitask.j0.Bd((com.tencent.mm.plugin.multitask.j0) mVarC, multiTaskInfoIa.field_id, multiTaskInfoIa.field_type, false, 4, null);
                            ((mx2.i) bv4.n0.c(mx2.i.class)).x7();
                        }
                    }
                }
            } catch (Exception e16) {
                e16.getLocalizedMessage();
            }
            Map map3 = kVar.f331747a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = (LinkedHashMap) map3;
            for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                if (kotlin.jvm.internal.o.b(((LinkedHashMap) map).get((String) entry2.getKey()), Boolean.FALSE)) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
            }
            try {
                for (HandOff handOff : linkedHashMap3.values()) {
                    oh5.l lVarCreateMultiTaskInfo = handOff.createMultiTaskInfo();
                    if (lVarCreateMultiTaskInfo != null) {
                        int iA = kVar.a(handOff);
                        m2.j("HandOff.RequestProcessor", "processAddRequest multiTask", null);
                        ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).aa(handOff.getKey(), iA, (eg4) lVarCreateMultiTaskInfo.f319907d, (byte[]) lVarCreateMultiTaskInfo.f319908e, new e93.a(null, false, false, 7, null));
                        ((mx2.i) bv4.n0.c(mx2.i.class)).x7();
                    }
                }
            } catch (Exception e17) {
                e17.getLocalizedMessage();
            }
            linkedHashMap4.clear();
            linkedHashMap2.clear();
            ((LinkedHashMap) map).clear();
        }
    }
}
