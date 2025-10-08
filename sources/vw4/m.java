package vw4;

import android.os.Looper;
import android.widget.BaseAdapter;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class m extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f387044d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f387045e;

    /* renamed from: f, reason: collision with root package name */
    public final l f387046f;

    public m(l lVar) {
        this.f387044d = null;
        if (lVar == null) {
            throw new RuntimeException("ViewCreator can not be null.");
        }
        this.f387046f = lVar;
        this.f387044d = new ArrayList();
        this.f387045e = new HashMap();
    }

    public final void a(List list) {
        String str;
        List list2 = this.f387044d;
        if (list2 != list) {
            ((ArrayList) list2).clear();
            if (list != null) {
                ((ArrayList) list2).addAll(list);
            }
        }
        HashMap map = (HashMap) this.f387045e;
        map.clear();
        int i16 = 0;
        String str2 = null;
        while (true) {
            ArrayList arrayList = (ArrayList) list2;
            if (i16 >= arrayList.size()) {
                notifyDataSetChanged();
                return;
            }
            n nVar = (n) arrayList.get(i16);
            if (nVar == null || (str = nVar.f387047a) == null) {
                str = null;
            }
            if (str != null && !str.equalsIgnoreCase(str2)) {
                map.put(str, Integer.valueOf(i16));
                str2 = str;
            }
            i16++;
        }
    }

    public void c(List list) {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            x3.h(new k(this, list));
        } else {
            a(list);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f387044d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f387044d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r10, android.view.View r11, android.view.ViewGroup r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.getItem(r10)
            r2 = r0
            vw4.n r2 = (vw4.n) r2
            java.util.List r0 = r9.f387044d
            r1 = 0
            if (r10 < 0) goto L1f
            r3 = r0
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            if (r10 < r4) goto L16
            goto L1f
        L16:
            java.lang.Object r3 = r3.get(r10)
            vw4.n r3 = (vw4.n) r3
            java.lang.String r3 = r3.f387047a
            goto L20
        L1f:
            r3 = r1
        L20:
            int r4 = r10 + 1
            if (r4 < 0) goto L35
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r5 = r0.size()
            if (r4 < r5) goto L2d
            goto L35
        L2d:
            java.lang.Object r0 = r0.get(r4)
            vw4.n r0 = (vw4.n) r0
            java.lang.String r1 = r0.f387047a
        L35:
            java.util.Map r0 = r9.f387045e
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r4 = -1
            int r0 = com.tencent.mm.sdk.platformtools.x8.j1(r0, r4)
            r4 = 1
            r5 = 0
            if (r10 != r0) goto L4a
            r7 = r4
            goto L4b
        L4a:
            r7 = r5
        L4b:
            if (r3 == 0) goto L55
            boolean r0 = r3.equalsIgnoreCase(r1)
            if (r0 != 0) goto L55
            r8 = r4
            goto L56
        L55:
            r8 = r5
        L56:
            vw4.l r1 = r9.f387046f
            int r6 = r9.getCount()
            r3 = r11
            r4 = r12
            r5 = r10
            android.view.View r10 = r1.a(r2, r3, r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: vw4.m.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
