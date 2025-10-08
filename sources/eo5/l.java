package eo5;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.d0;

/* loaded from: classes2.dex */
public final class l extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f222555d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(List list) {
        super(1);
        this.f222555d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List remainTidList = (List) obj;
        List list = this.f222555d;
        kotlin.jvm.internal.o.g(remainTidList, "remainTidList");
        try {
            p pVar = p.f222559a;
            Table table = (Table) ((oh5.n) p.f222568j).getValue();
            Field field = ad0.c.f2471c;
            String[] strArr = (String[]) remainTidList.toArray(new String[0]);
            Collection<ad0.h> allObjects = table.getAllObjects(field.in((String[]) Arrays.copyOf(strArr, strArr.length)));
            kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
            ArrayList arrayList = new ArrayList(d0.q(allObjects, 10));
            for (ad0.h hVar : allObjects) {
                arrayList.add(Pair.create(hVar.f2496a, hVar));
            }
            p pVar2 = p.f222559a;
            m2.j("Finder.WCFinderWCDB", "getFinderFeedList success, tidList = " + list, null);
            return arrayList;
        } catch (Exception unused) {
            p pVar3 = p.f222559a;
            m2.s("Finder.WCFinderWCDB", "getFinderFeedList fail, tidList = " + list, null);
            return null;
        }
    }
}
