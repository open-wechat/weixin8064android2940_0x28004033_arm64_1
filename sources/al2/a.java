package al2;

import ah0.b0;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.d0;
import qd2.i0;
import qd2.m0;
import vk2.r;
import wq4.bn2;
import wq4.cu2;
import wq4.pr0;
import wq4.ts5;
import xk2.e;
import xk2.f;
import xk2.g;
import xk2.j;
import zk2.a4;

/* loaded from: classes3.dex */
public final class a extends UIComponent {

    /* renamed from: d */
    public e f4141d;

    /* renamed from: e */
    public j f4142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aza;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ts5 ts5Var;
        Boolean boolValueOf;
        boolean zAdd;
        this.f4141d = new e(getActivity());
        AppCompatActivity activity = getActivity();
        e eVar = this.f4141d;
        o.d(eVar);
        j jVar = new j(activity, eVar);
        this.f4142e = jVar;
        e eVar2 = this.f4141d;
        if (eVar2 != null) {
            eVar2.f424424e = jVar;
            Activity activity2 = eVar2.f424420a;
            Serializable serializableExtra = activity2.getIntent().getSerializableExtra("KEY_PRODUCTLIST");
            List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(d0.q(list, 10));
                for (byte[] bArr : list) {
                    bn2 bn2Var = new bn2();
                    if (bArr == null) {
                        bn2Var = null;
                    } else {
                        try {
                            bn2Var.parseFrom(bArr);
                        } catch (Exception e16) {
                            m2.m("safeParser", "", e16);
                        }
                    }
                    if (bn2Var != null) {
                        long j16 = bn2Var.getLong(0);
                        LinkedList linkedList = eVar2.f424423d;
                        if (j16 == 1) {
                            pr0 pr0Var = (pr0) bn2Var.getCustom(1);
                            o.d(pr0Var);
                            zAdd = linkedList.add(new i0(pr0Var));
                        } else {
                            cu2 cu2Var = (cu2) bn2Var.getCustom(2);
                            o.d(cu2Var);
                            zAdd = linkedList.add(new m0(cu2Var));
                        }
                        boolValueOf = Boolean.valueOf(zAdd);
                    } else {
                        boolValueOf = null;
                    }
                    arrayList.add(boolValueOf);
                }
            }
            byte[] byteArrayExtra = activity2.getIntent().getByteArrayExtra("KEY_PARAMS");
            if (byteArrayExtra != null) {
                ts5Var = new ts5();
                ts5Var.parseFrom(byteArrayExtra);
            } else {
                ts5Var = null;
            }
            eVar2.f424425f = ts5Var;
            eVar2.f424426g.alive();
            StringBuilder sb6 = new StringBuilder("init params:");
            Object obj = eVar2.f424425f;
            sb6.append(b0.g(obj != null ? obj : ""));
            m2.j(eVar2.f424421b, sb6.toString(), null);
        }
        j jVar2 = this.f4142e;
        if (jVar2 != null) {
            View viewFindViewById = jVar2.f424433a.findViewById(R.id.g2x);
            o.f(viewFindViewById, "findViewById(...)");
            e eVar3 = jVar2.f424434b;
            a4 a4Var = new a4(viewFindViewById, eVar3.f424423d, FinderLiveShoppingPriceView.f118903p, new f(jVar2));
            r rVar = a4Var.f445398q;
            rVar.f383879h = eVar3.f424422c;
            a4.c(a4Var, true, false, 2, null);
            rVar.f383884p = new g(jVar2);
            jVar2.f424435c = a4Var;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        e eVar = this.f4141d;
        if (eVar != null) {
            eVar.f424426g.dead();
            eVar.f424424e = null;
        }
    }
}
