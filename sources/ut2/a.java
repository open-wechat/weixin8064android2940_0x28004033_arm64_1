package ut2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import dw2.a0;
import hw2.m;
import iw2.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.d0;

/* loaded from: classes6.dex */
public final class a extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final a f375632d = new a();

    public a() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List list = (List) obj2;
        o.g(list, "list");
        if (zBooleanValue) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                m mVar = ((i) obj3).F;
                if (mVar != null && mVar.field_accountType == 2) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((i) it.next()).field_sessionId);
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ((iw2.q) ((a0) n0.c(a0.class))).fa((String) it5.next());
            }
            m2.j("GameAccountManager", "gamelog.account, manage, delete gamelife conversation size = " + arrayList2.size(), null);
        }
        return f0.f319900a;
    }
}
