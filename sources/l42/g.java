package l42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class g implements c {

    /* renamed from: a, reason: collision with root package name */
    public final lk2 f295690a;

    /* renamed from: b, reason: collision with root package name */
    public final List f295691b;

    /* renamed from: c, reason: collision with root package name */
    public final int f295692c;

    public g(lk2 ctrlInfo, List interceptors, int i16, b bVar) {
        o.g(ctrlInfo, "ctrlInfo");
        o.g(interceptors, "interceptors");
        this.f295690a = ctrlInfo;
        this.f295691b = interceptors;
        this.f295692c = i16;
    }

    public ra a(lk2 ctrlInfo) {
        o.g(ctrlInfo, "ctrlInfo");
        List list = this.f295691b;
        int size = list.size();
        int i16 = this.f295692c;
        if (i16 < size) {
            return ((d) list.get(i16)).a(new g(ctrlInfo, list, i16 + 1, null));
        }
        m2.e("Finder.RedDotChain", "index out of bounds", null);
        return null;
    }
}
