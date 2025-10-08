package ug2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.o22;
import wq4.p22;

/* loaded from: classes2.dex */
public final class d extends vg2.b {

    /* renamed from: t */
    public final int f372837t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderItem feedObject, o22 streamCard, p22 container, boolean z16, String str, String str2, int i16) {
        super(feedObject, streamCard, container, str, str2, z16);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(streamCard, "streamCard");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372837t = i16;
    }

    @Override // vg2.b
    public int K1() {
        return this.f372837t;
    }
}
