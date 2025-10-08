package ey2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.plugin.honey_pay.model.HoneyPayCardType;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPaySelectCardTypeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ey;
import wq4.gl3;
import wq4.hl3;

/* loaded from: classes4.dex */
public class v0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.a f224599a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayMainUI f224600b;

    public v0(HoneyPayMainUI honeyPayMainUI, ay2.a aVar) {
        this.f224600b = honeyPayMainUI;
        this.f224599a = aVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ay2.a aVar = this.f224599a;
        ey eyVar = aVar.f10311r;
        hl3 hl3Var = eyVar.f398610f;
        HoneyPayMainUI honeyPayMainUI = this.f224600b;
        if (hl3Var != null) {
            m2.j(honeyPayMainUI.f133794e, "do realname guide", null);
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.HoneyPayMainUI");
            dy2.h.i(honeyPayMainUI, bundle, aVar.f10311r.f398610f, true);
            return;
        }
        LinkedList linkedList = eyVar.f398611g;
        int i18 = HoneyPayMainUI.f133866v;
        honeyPayMainUI.getClass();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (linkedList != null && !linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new HoneyPayCardType((gl3) it.next()));
            }
        }
        Intent intent = new Intent(honeyPayMainUI, (Class<?>) HoneyPaySelectCardTypeUI.class);
        intent.putParcelableArrayListExtra("key_card_type_list", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(honeyPayMainUI, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI", "gotoSelectCardTypeUI", "(Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPayMainUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(honeyPayMainUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI", "gotoSelectCardTypeUI", "(Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
