package w64;

import java.util.Map;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i f389424d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(entry, "<name for destructuring parameter 0>");
        return String.valueOf((String) entry.getKey());
    }
}
