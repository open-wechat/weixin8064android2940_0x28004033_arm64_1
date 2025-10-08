package ap;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.winq.Expression;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class p0 {
    public static final List a(i iVar, String str, Boolean bool) {
        boolean z16;
        Iterable allObjects;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        eo5.p pVar = eo5.p.f222559a;
        if (str != null) {
            try {
                z16 = str.length() == 0;
            } catch (Exception unused) {
                m2.e("Finder.WCFinderWCDB", "getFinderAsyncAIGCDraftItemList fail", null);
                return ph5.p0.f327427d;
            }
        }
        Expression expressionEq = (z16 || bool == null) ? !(str == null || str.length() == 0) ? ad0.b.f2463c.eq(str) : bool != null ? ad0.b.f2468h.eq(bool.booleanValue()) : null : ad0.b.f2463c.eq(str).and(ad0.b.f2468h.eq(bool.booleanValue()));
        if (expressionEq == null || (allObjects = ((Table) ((oh5.n) eo5.p.f222573o).getValue()).getAllObjects(expressionEq)) == null) {
            allObjects = ((Table) ((oh5.n) eo5.p.f222573o).getValue()).getAllObjects();
        }
        kotlin.jvm.internal.o.d(allObjects);
        ArrayList arrayList = new ArrayList();
        for (Object obj : allObjects) {
            ad0.g gVar = (ad0.g) obj;
            boolean zK = w6.k(gVar.f2493d);
            if (!zK) {
                String taskId = gVar.f2490a;
                kotlin.jvm.internal.o.f(taskId, "taskId");
                try {
                    ((Table) ((oh5.n) eo5.p.f222573o).getValue()).deleteObjects(ad0.b.f2463c.eq(taskId));
                } catch (Exception unused2) {
                    m2.e("Finder.WCFinderWCDB", "deleteFinderAsyncAIGCDraftItem fail", null);
                }
            }
            if (zK) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void b(i iVar, ad0.g item) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(item, "item");
        eo5.p pVar = eo5.p.f222559a;
        try {
            ((Table) ((oh5.n) eo5.p.f222573o).getValue()).insertOrReplaceObject(item);
        } catch (Exception unused) {
            m2.e("Finder.WCFinderWCDB", "insertFinderAsyncAIGCDraftItem fail", null);
        }
    }
}
