package i92;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import ph5.c0;
import wq4.tx3;
import wq4.ux3;
import yc2.h0;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f268578a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final List f268579b = new ArrayList();

    public final void a(List list) {
        tx3 tx3Var;
        tx3 tx3Var2;
        tx3 tx3Var3;
        StringBuilder sb6 = new StringBuilder("#updateElements size=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("FinderLiveElementManager", sb6.toString(), null);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String string = ((ux3) it.next()).getString(0);
                if (string != null) {
                    arrayList.add(string);
                }
            }
        }
        ((h0) n0.c(h0.class)).getClass();
        h0.f433913i.a("accessories_id_list", TextUtils.join("#", arrayList));
        List list2 = f268579b;
        ((ArrayList) list2).clear();
        if (list == null) {
            return;
        }
        ((ArrayList) list2).addAll(list);
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ux3 ux3Var = (ux3) obj;
            StringBuilder sb7 = new StringBuilder("#updateElements index=");
            sb7.append(i16);
            sb7.append(" id=");
            sb7.append(ux3Var.getString(0));
            sb7.append(" name=");
            sb7.append(ux3Var.getString(1));
            sb7.append(" media.type=");
            LinkedList list3 = ux3Var.getList(4);
            sb7.append((list3 == null || (tx3Var3 = (tx3) ph5.n0.X(list3)) == null) ? null : Integer.valueOf(tx3Var3.getInteger(0)));
            sb7.append(" media.url=");
            LinkedList list4 = ux3Var.getList(4);
            sb7.append((list4 == null || (tx3Var2 = (tx3) ph5.n0.X(list4)) == null) ? null : tx3Var2.getString(1));
            sb7.append(" media.md5=");
            LinkedList list5 = ux3Var.getList(4);
            sb7.append((list5 == null || (tx3Var = (tx3) ph5.n0.X(list5)) == null) ? null : tx3Var.getString(2));
            sb7.append(' ');
            m2.j("FinderLiveElementManager", sb7.toString(), null);
            i16 = i17;
        }
        l.d(y0.b(), null, null, new b(null), 3, null);
    }
}
