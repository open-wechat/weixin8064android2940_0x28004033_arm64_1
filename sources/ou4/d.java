package ou4;

import kotlin.jvm.internal.o;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final dw3 f322550a;

    /* renamed from: b, reason: collision with root package name */
    public final int f322551b;

    /* renamed from: c, reason: collision with root package name */
    public final int f322552c;

    public d(dw3 lensInfo, int i16, int i17) {
        o.g(lensInfo, "lensInfo");
        this.f322550a = lensInfo;
        this.f322551b = i16;
        this.f322552c = i17;
    }

    public /* synthetic */ d(dw3 dw3Var, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(dw3Var, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) != 0 ? 0 : i17);
    }
}
