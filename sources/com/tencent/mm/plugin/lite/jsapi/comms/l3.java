package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.el6;
import wq4.fl6;
import wq4.zk6;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/l3;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class l3 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.c4 f135106g;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        Context contextC = c();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextC);
        b4Var.f198353c = c().getString(R.string.f46576zq);
        b4Var.f198357g = 2;
        b4Var.f198355e = true;
        this.f135106g = b4Var.c();
        new LinkedList().add(1);
        el6 el6Var = new el6();
        el6Var.f398271d = 1;
        LinkedList linkedList = new LinkedList();
        zk6 zk6Var = new zk6();
        zk6Var.f416143d = "gh_43f2581f6fd6";
        linkedList.add(zk6Var);
        el6Var.f398273f = linkedList;
        el6Var.f398272e = 1;
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(1);
        el6Var.f398276i = linkedList2;
        el6Var.f398275h = 1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 137;
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyuser";
        lVar.f66574a = el6Var;
        lVar.f66575b = new fl6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new k3(this));
    }
}
