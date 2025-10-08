package p64;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes9.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f325477a;

    /* renamed from: b, reason: collision with root package name */
    public final long f325478b;

    /* renamed from: c, reason: collision with root package name */
    public final long f325479c;

    public x(String prefix, Map xmlMap) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        String str = (String) xmlMap.get(prefix.concat(".$styleId"));
        boolean z16 = x8.f182599a;
        this.f325477a = x8.D1(str == null ? "" : str, 0);
        this.f325478b = x8.E1((String) xmlMap.get(prefix.concat(".beginTime")));
        this.f325479c = x8.E1((String) xmlMap.get(prefix.concat(".endTime")));
    }
}
