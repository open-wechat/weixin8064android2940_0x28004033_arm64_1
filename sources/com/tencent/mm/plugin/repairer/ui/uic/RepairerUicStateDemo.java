package com.tencent.mm.plugin.repairer.ui.uic;

import android.os.Bundle;
import androidx.lifecycle.c1;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import d05.d;
import d05.e;
import g05.g;
import g05.k;
import g05.l;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import mb3.b;
import ph5.z;
import pl3.a;
import pl3.a4;
import pl3.o4;
import pl3.p4;
import pl3.q4;
import pl3.r4;
import pl3.u3;
import pl3.v3;
import pl3.w3;
import pl3.x3;
import pl3.y3;
import pl3.z3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerUicStateDemo;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RepairerUicStateDemo extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cga;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{p4.class, r4.class});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d05.z zVar = d05.z.f207384a;
        o4 uicState = ((p4) zVar.a(this).a(p4.class)).f328284d;
        q4 uicState2 = (q4) ((d) zVar.a(this).c(a.class)).p3();
        l lVar = new l();
        o.g(uicState, "uicState");
        LinkedList linkedList = lVar.f234776a;
        linkedList.add(uicState);
        o.g(uicState2, "uicState");
        linkedList.add(uicState2);
        k kVar = new k(lVar);
        kVar.f234775c = x3.f328337d;
        kVar.f234774b = y3.f328345d;
        h2 h2VarA = kVar.a(getLifecycleAsyncScope(), 1);
        l lVar2 = new l();
        LinkedList linkedList2 = lVar2.f234776a;
        linkedList2.add(uicState);
        linkedList2.add(uicState2);
        k kVar2 = new k(lVar2);
        kVar2.f234775c = z3.f328353d;
        kVar2.f234774b = a4.f328160d;
        x0 lifecycleScope = getLifecycleAsyncScope();
        o.g(lifecycleScope, "lifecycleScope");
        kVar2.f234768a.getClass();
        i2 i2VarA = h3.a(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        kotlinx.coroutines.l.d(lifecycleScope, null, null, new g(kVar2, i2VarA, null), 3, null);
        StringBuilder sb6 = new StringBuilder("stateTransform2.init=");
        g3 g3Var = (g3) i2VarA;
        sb6.append((String) g3Var.getValue());
        m2.j("RepairerUicStateDemo", sb6.toString(), null);
        c1 c1VarA = zVar.a(this).a(b.class);
        o.f(c1VarA, "get(...)");
        e.launch$default((e) c1VarA, null, null, new u3(h2VarA, g3Var, null), 3, null);
        findViewById(R.id.o2t).setOnClickListener(new v3(uicState));
        findViewById(R.id.b5d).setOnClickListener(new w3(this));
    }
}
