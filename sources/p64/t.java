package p64;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a */
    public final String f325438a;

    /* renamed from: b */
    public final List f325439b;

    /* renamed from: c */
    public final Map f325440c;

    public t(String prefix, Map xmlMap) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        String str = (String) xmlMap.get(prefix.concat(".$categoryId"));
        boolean z16 = x8.f182599a;
        String strZ1 = x8.z1(str == null ? "" : str, "");
        kotlin.jvm.internal.o.f(strZ1, "safeFormatString(...)");
        this.f325438a = strZ1;
        this.f325439b = new LinkedList();
        this.f325440c = new HashMap();
        String strConcat = prefix.concat(".iconArray.iconItem");
        String str2 = strConcat;
        int i16 = 1;
        while (xmlMap.get(str2) != null) {
            u uVar = new u(str2, xmlMap);
            str2 = strConcat + i16;
            i16++;
            this.f325439b.add(uVar);
            y yVar = y.f325504a;
            y.f325505b.put(uVar.f325446a, uVar);
        }
        y.f325504a.a0(this.f325440c, xmlMap, prefix.concat(".description"));
    }
}
