package l22;

import kotlin.jvm.internal.o;
import wq4.ah2;

/* loaded from: classes2.dex */
public final class d implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final ah2 f295302d;

    /* renamed from: e, reason: collision with root package name */
    public final u22.a f295303e;

    public d(ah2 tab, u22.a commonInfo) {
        o.g(tab, "tab");
        o.g(commonInfo, "commonInfo");
        this.f295302d = tab;
        this.f295303e = commonInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295302d.getInteger(0);
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
