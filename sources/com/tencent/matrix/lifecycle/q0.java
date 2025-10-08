package com.tencent.matrix.lifecycle;

import android.os.Handler;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class q0 {

    /* renamed from: a */
    public static p f34193a;

    /* renamed from: b */
    public static final oh5.g f34194b;

    /* renamed from: c */
    public static final ArrayList f34195c;

    /* renamed from: d */
    public static final oh5.g f34196d;

    /* renamed from: e */
    public static final ConcurrentHashMap f34197e;

    /* renamed from: f */
    public static final q0 f34198f;

    static {
        q0 q0Var = new q0();
        f34198f = q0Var;
        f34193a = new p(null, 0, 0L, null, null, 31, null);
        f34194b = oh5.h.b(oh5.i.f319903d, o0.f34119d);
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < 5; i16++) {
            arrayList.add("matrix_x_" + i16);
        }
        f34195c = arrayList;
        f34196d = oh5.h.b(oh5.i.f319903d, new n0(q0Var));
        f34197e = new ConcurrentHashMap();
    }

    public final Handler a() {
        return (Handler) f34194b.getValue();
    }
}
