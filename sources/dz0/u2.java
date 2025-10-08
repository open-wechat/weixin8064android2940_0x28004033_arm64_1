package dz0;

import java.util.LinkedList;
import wq4.eu0;

/* loaded from: classes7.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f217412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f217413e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(String str, int i16) {
        super(0);
        this.f217412d = str;
        this.f217413e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
        String str = this.f217412d;
        String strH = m4Var.h(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[checkUpdatePersonalMsg] sessionId=" + str + " talker=" + strH, null);
        pp2.ua uaVarKa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Ka(strH);
        if (uaVarKa != null) {
            if (System.currentTimeMillis() - ((b32.s1) uaVarKa).field_personalMsgUpdateTime >= rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_ENTER_PERSONAL_MSG_REFRESH_INTERVAL_INT_SYNC, 3600) * 1000) {
                LinkedList linkedList = new LinkedList();
                eu0 eu0Var = new eu0();
                eu0Var.set(0, strH);
                eu0Var.set(1, str);
                eu0Var.set(2, Integer.valueOf(this.f217413e));
                linkedList.add(eu0Var);
                new g32.e4(linkedList).j();
            }
        }
        return oh5.f0.f319900a;
    }
}
