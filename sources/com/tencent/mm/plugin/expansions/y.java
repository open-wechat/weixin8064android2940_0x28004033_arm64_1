package com.tencent.mm.plugin.expansions;

import android.util.Pair;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes8.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f94233a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final List f94234b = new ArrayList();

    public static void a(String str, String str2) {
        ((ArrayList) f94234b).add(new Pair(str, str2));
    }

    public static void b(int i16, int i17) {
        r4.G().putInt("expansions_error_reason", i17);
        if (j1.i().f345513a.f345603d) {
            ql3.f.INSTANCE.idkeyStat(i16, i17, 1L, false);
            return;
        }
        IDKey iDKey = new IDKey(i16, i17, 1);
        ArrayList arrayList = f94233a;
        synchronized (arrayList) {
            arrayList.add(iDKey);
        }
    }
}
