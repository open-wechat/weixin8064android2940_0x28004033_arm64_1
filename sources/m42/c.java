package m42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.qa0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final int f302229e;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f302230a;

    /* renamed from: b, reason: collision with root package name */
    public final String f302231b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f302232c;

    /* renamed from: d, reason: collision with root package name */
    public List f302233d;

    static {
        oc0 oc0Var = oc0.f120146a;
        f302229e = ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u7ea2\u70b9AI\u6a21\u578b\u884c\u4e3a\u5e8f\u5217\u9608\u503c", iw1.c0.clicfg_finder_reddot_mode_action_seq_threshold, 10, false, qa0.f120280d, 8, null)).intValue();
    }

    public c(ArrayList actionInfoSeq) {
        kotlin.jvm.internal.o.g(actionInfoSeq, "actionInfoSeq");
        this.f302230a = actionInfoSeq;
        this.f302231b = "FinderKaraInfoManager.ActionSeq";
        this.f302232c = oh5.h.a(b.f302226d);
    }

    public final void a(a actionInfo) {
        kotlin.jvm.internal.o.g(actionInfo, "actionInfo");
        synchronized (this.f302230a) {
            this.f302230a.add(actionInfo);
            int size = this.f302230a.size();
            int i16 = f302229e;
            if (size > i16) {
                int size2 = this.f302230a.size() - i16;
                if (((Boolean) ((oh5.n) this.f302232c).getValue()).booleanValue()) {
                    String str = this.f302231b;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("before drop action seq=");
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = this.f302230a.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((a) it.next()).a());
                    }
                    sb6.append(l1.d(jSONArray));
                    m2.s(str, sb6.toString(), null);
                }
                for (int i17 = 0; i17 < size2; i17++) {
                    this.f302230a.remove(i17);
                }
                if (((Boolean) ((oh5.n) this.f302232c).getValue()).booleanValue()) {
                    String str2 = this.f302231b;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("after drop action seq=");
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it5 = this.f302230a.iterator();
                    while (it5.hasNext()) {
                        jSONArray2.put(((a) it5.next()).a());
                    }
                    sb7.append(l1.d(jSONArray2));
                    m2.s(str2, sb7.toString(), null);
                }
            }
            this.f302233d = ph5.n0.J0(this.f302230a, f302229e);
        }
    }
}
