package ug2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.List;
import wq4.o22;
import wq4.oz1;
import wq4.p22;

/* loaded from: classes2.dex */
public class h0 extends vg2.b {

    /* renamed from: t */
    public final List f372850t;

    /* renamed from: u */
    public final oz1 f372851u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderItem feedObject, o22 streamCard, p22 container, List relateLiving, oz1 oz1Var, String str, boolean z16) {
        super(feedObject, streamCard, container, str, null, z16);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(streamCard, "streamCard");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(relateLiving, "relateLiving");
        this.f372850t = relateLiving;
        this.f372851u = oz1Var;
    }

    @Override // vg2.b
    public int K1() {
        return 6;
    }
}
