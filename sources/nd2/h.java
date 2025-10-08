package nd2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import qb2.w6;
import wq4.jo1;
import wq4.wc1;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a */
    public final MMActivity f310160a;

    /* renamed from: b */
    public final tb2.e f310161b;

    public h(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310160a = activity;
        this.f310161b = liveData;
    }

    public static final FinderJumpInfo a(h hVar) {
        hVar.getClass();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setWording("test_\u7a00\u6709\u793c\u7269\u88ab\u62bd\u5230\uff0c\u5feb\u53bb\u56f4\u89c2");
        z52.h hVar2 = (z52.h) w6.f335066d.get("MMFinderLiveGift100001");
        jo1 jo1VarE1 = hVar2 != null ? hVar2.e1() : null;
        wc1 wc1Var = new wc1();
        wc1Var.set(3, jo1VarE1);
        finderJumpInfo.setExt_buff(new com.tencent.mm.protobuf.g(wc1Var.toByteArray()));
        return finderJumpInfo;
    }
}
