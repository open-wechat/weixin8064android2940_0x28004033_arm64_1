package qn3;

import com.tencent.mm.plugin.report.service.g0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class o implements ym3.d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f338257a = new HashMap();

    public void a(int i16, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(',');
        sb6.append(i17);
        String string = sb6.toString();
        HashMap map = this.f338257a;
        map.get(string);
        Object obj = map.get(string);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(obj, bool)) {
            return;
        }
        map.put(string, bool);
        g0.INSTANCE.c(22143, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18));
    }
}
