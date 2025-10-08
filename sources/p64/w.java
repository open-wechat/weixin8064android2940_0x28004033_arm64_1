package p64;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final List f325474a;

    public w(String prefix, Map xmlMap) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        this.f325474a = new LinkedList();
        String strConcat = prefix.concat(".styleItem");
        int i16 = 1;
        while (xmlMap.get(strConcat) != null) {
            x xVar = new x(strConcat, xmlMap);
            strConcat = prefix + i16;
            i16++;
            this.f325474a.add(xVar);
        }
    }
}
