package sf2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class p2 extends o2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(FinderObject finderItem, int i16) {
        super(finderItem, i16);
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
    }

    @Override // sf2.o2, com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return S1() == 4 ? 629 : 628;
    }
}
