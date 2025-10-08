package tl1;

import android.content.Context;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.d0;
import ph5.p0;
import wq4.fc5;

@cv4.b
/* loaded from: classes4.dex */
public final class s extends bv4.w implements ol1.w {

    /* renamed from: d */
    public final oh5.g f365417d = oh5.h.a(r.f365416d);

    /* renamed from: e */
    public final oh5.g f365418e = oh5.h.a(o.f365409d);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.StringBuilder] */
    public final void aa(int i16) {
        ?? arrayList;
        List list = ul1.g.f373982a;
        List list2 = ul1.g.f373982a;
        if (i16 == 1) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (((ul1.a) obj).e()) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ul1.a) it.next()).a()));
            }
        } else if (i16 != 8) {
            arrayList = p0.f327427d;
        } else {
            ArrayList arrayList3 = new ArrayList(d0.q(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((ul1.a) it5.next()).a()));
            }
            arrayList = arrayList3;
        }
        m2.j("MicroMsg.ReliableSync.ConfigManager", "getNeedAuthSyncBizTypes() called syncTypes:" + arrayList, null);
        m2.j("MicroMsg.ReliableSync.Service", "doLoopCallSync() called syncScene:" + i16 + " localBizTypes:" + arrayList, null);
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            int iIntValue = ((Number) it6.next()).intValue();
            fc5 fc5Var = new fc5();
            fc5Var.f398968d = KeyboardMap.kValueMask;
            da(fc5Var.toByteArray(), iIntValue, i16);
        }
    }

    public void da(byte[] bArr, int i16, int i17) {
        z zVar = new z(bArr, i16, i17);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.ReliableSync.Service", "addSyncTask() called with: task = " + zVar + " session:" + jCurrentTimeMillis, null);
        us4.i.d((LifecycleScope) ((oh5.n) this.f365418e).getValue(), null, new p(this, zVar, jCurrentTimeMillis, null), 1, null);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("MicroMsg.ReliableSync.Service", "@" + hashCode() + " onCreate() called isMainProcess:" + a3.q(), null);
    }
}
