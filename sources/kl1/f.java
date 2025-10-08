package kl1;

import com.tencent.mm.sdk.platformtools.d3;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.o;
import sj1.b0;
import sj1.d0;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f291317a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final d3 f291318b = new d3();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentSkipListSet f291319c = new ConcurrentSkipListSet();

    public final void a(b bVar, boolean z16, List list, int i16) {
        if (z16 || list == null) {
            return;
        }
        list.add(b(bVar, i16));
    }

    public final d0 b(b bVar, int i16) {
        o.g(bVar, "<this>");
        b0 b0Var = new b0();
        b0Var.f356750a = bVar.f291302a;
        b0Var.f356751b = bVar.f291311j;
        b0Var.f356752c = bVar.f291307f;
        b0Var.f356753d = bVar.f291306e;
        b0Var.f356754e = bVar.f291303b;
        b0Var.f356755f = bVar.f291304c;
        b0Var.f356756g = bVar.f291305d;
        b0Var.f356758i = bVar.f291310i;
        b0Var.f356759j = bVar.f291308g;
        return new d0(b0Var, i16);
    }
}
