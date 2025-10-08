package ey2;

import android.view.MenuItem;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.t4;
import wq4.sv4;

/* loaded from: classes4.dex */
public class j implements t4 {

    /* renamed from: d */
    public final /* synthetic */ List f224547d;

    /* renamed from: e */
    public final /* synthetic */ k f224548e;

    public j(k kVar, List list) {
        this.f224548e = kVar;
        this.f224547d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        k kVar = this.f224548e;
        kVar.f224550d.H = (Bankcard) this.f224547d.get(i16);
        HoneyPayCardManagerUI honeyPayCardManagerUI = kVar.f224550d;
        String str = honeyPayCardManagerUI.f133794e;
        Bankcard bankcard = honeyPayCardManagerUI.H;
        m2.j(str, "select bankcard: %s, %s", bankcard.field_bindSerial, bankcard.field_bankcardTypeName);
        honeyPayCardManagerUI.f133820J = honeyPayCardManagerUI.I;
        sv4 sv4Var = new sv4();
        Bankcard bankcard2 = honeyPayCardManagerUI.H;
        sv4Var.f410230d = bankcard2.field_desc;
        sv4Var.f410232f = bankcard2.field_bankcardType;
        sv4Var.f410233g = bankcard2.field_bindSerial;
        sv4Var.f410234h = bankcard2.field_bankcardTail;
        honeyPayCardManagerUI.I = sv4Var;
        honeyPayCardManagerUI.P6();
        m2.j(honeyPayCardManagerUI.f133794e, "do modify pay way", null);
        ay2.j jVar = new ay2.j(honeyPayCardManagerUI.I, honeyPayCardManagerUI.N, honeyPayCardManagerUI.M);
        jVar.N(honeyPayCardManagerUI);
        honeyPayCardManagerUI.doSceneProgress(jVar, false);
    }
}
