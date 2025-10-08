package kh0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a */
    public final i f289434a;

    /* renamed from: b */
    public final List f289435b;

    /* renamed from: c */
    public final LinkedHashSet f289436c;

    /* renamed from: d */
    public final HashMap f289437d;

    public e(i manager) {
        o.g(manager, "manager");
        this.f289434a = manager;
        ArrayList arrayList = new ArrayList();
        int i16 = manager.f289452c.f289438a;
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new ArrayList());
        }
        this.f289435b = arrayList;
        this.f289436c = new LinkedHashSet();
        this.f289437d = new HashMap();
    }
}
