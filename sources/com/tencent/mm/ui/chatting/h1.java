package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class h1 extends de5.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189578d;

    public h1(BaseChattingUIFragment baseChattingUIFragment, String str) {
        this.f189578d = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        vj.o oVarB;
        boolean zA = rg0.j1.a();
        String str = this.f189578d;
        if (zA && (oVarB = bu0.z.b(str)) != null) {
            if (oVarB.L0()) {
                return "_EnterpriseChat";
            }
            if (oVarB.P0()) {
                return "_EnterpriseFatherBiz";
            }
            if (oVarB.O0()) {
                return "_EnterpriseChildBiz";
            }
        }
        return com.tencent.mm.storage.d3.E4(str) ? "_chatroom" : com.tencent.mm.storage.d3.E3(str) ? "_bottle" : com.tencent.mm.storage.d3.j4(str) ? "_QQ" : "";
    }
}
