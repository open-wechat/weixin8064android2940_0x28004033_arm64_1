package tg;

import java.util.LinkedHashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes8.dex */
public final class f extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f364299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f364300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, String str) {
        super(i16);
        this.f364299d = i16;
        this.f364300e = str;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        boolean z16 = super.size() > this.f364299d;
        String str = this.f364300e;
        if (z16) {
            String str2 = "mapOverHeat-" + str;
            ((t0) t0.f344539d).A(str2);
            ((t0) t0.f344539d).k(new e(str, this), 60000L, str2);
        }
        return z16;
    }
}
