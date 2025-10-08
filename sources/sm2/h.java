package sm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class h extends lm2.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
    }
}
