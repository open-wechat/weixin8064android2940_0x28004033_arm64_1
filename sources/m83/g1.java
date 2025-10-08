package m83;

import android.os.Bundle;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public final class g1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ h1 f303435d;

    public g1(h1 h1Var) {
        this.f303435d = h1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        h1 h1Var = this.f303435d;
        synchronized (h1Var) {
            ArrayList arrayList = new ArrayList();
            Iterator it = h1Var.f303440c.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getKey());
            }
            HashMap map = new HashMap();
            ArrayList<String> arrayList2 = new ArrayList<>();
            List<String> listP = e3.sa().p();
            if (listP != null) {
                for (String str : listP) {
                    if (!arrayList.contains(str)) {
                        kotlin.jvm.internal.o.d(str);
                        map.put(str, 0);
                    }
                }
                Iterator it5 = arrayList.iterator();
                boolean z16 = false;
                while (it5.hasNext()) {
                    String str2 = (String) it5.next();
                    if (listP.contains(str2)) {
                        Integer num = (Integer) h1Var.f303440c.get(str2);
                        if (num == null) {
                            num = 0;
                        }
                        if (num.intValue() > 30) {
                            arrayList2.add(str2);
                            z16 = true;
                        } else {
                            map.put(str2, Integer.valueOf(num.intValue() + 1));
                        }
                    } else if (((Integer) h1Var.f303440c.get(str2)) != null) {
                        map.put(str2, 0);
                    }
                }
                h1Var.f303440c = map;
                if (z16 && !h1Var.f303438a.d()) {
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("avatar_available_speaker", arrayList2);
                    h1Var.f303438a.e(a.f303352i, bundle);
                }
            }
        }
        return true;
    }
}
