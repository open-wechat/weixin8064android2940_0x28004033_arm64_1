package p64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class v {

    /* renamed from: a */
    public final int f325469a;

    /* renamed from: b */
    public final List f325470b;

    /* renamed from: c */
    public final List f325471c;

    public v(Map xmlMap) {
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        this.f325469a = x8.D1((String) xmlMap.get(".textStateResource.version"), 0);
        this.f325470b = new LinkedList();
        String str = ".textStateResource.categoryArray.categoryItem";
        int i16 = 1;
        while (xmlMap.get(str) != null) {
            t tVar = new t(str, xmlMap);
            str = ".textStateResource.categoryArray.categoryItem" + i16;
            i16++;
            this.f325470b.add(tVar);
        }
        this.f325471c = new LinkedList();
        String str2 = ".textStateResource.otherIcons.iconArray.iconItem";
        int i17 = 1;
        while (xmlMap.get(str2) != null) {
            u uVar = new u(str2, xmlMap);
            str2 = ".textStateResource.otherIcons.iconArray.iconItem" + i17;
            i17++;
            this.f325471c.add(uVar);
            y yVar = y.f325504a;
            y.f325505b.put(uVar.f325446a, uVar);
        }
        StringBuilder sb6 = new StringBuilder("InitStatusResItem categories:");
        sb6.append(this.f325470b.size());
        sb6.append(" iconItemMap:");
        y yVar2 = y.f325504a;
        sb6.append(y.f325505b.size());
        sb6.append(" hideItems:");
        sb6.append(this.f325471c.size());
        m2.j("MicroMsg.TextStatus.StatusIconHelper", sb6.toString(), null);
    }
}
