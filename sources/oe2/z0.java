package oe2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class z0 implements y00.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f319167a = "FinderDownloader@" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f319168b = new ConcurrentHashMap();

    public static final void a(y00.t0 t0Var, FinderItem finderItem, z0 z0Var, String str, int i16) {
        ((zj3.d) t0Var).a(finderItem.getId(), i16, "");
        z0Var.f319168b.remove(str);
    }
}
