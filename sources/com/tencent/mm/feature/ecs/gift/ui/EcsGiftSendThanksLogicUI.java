package com.tencent.mm.feature.ecs.gift.ui;

import android.os.Bundle;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMBaseActivity;
import gf5.a50;
import gf5.f50;
import gf5.g50;
import gf5.z40;
import kotlin.Metadata;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import ox.x1;
import r53.i3;
import rg0.j1;
import us4.m;
import ux.d1;
import xx.g;
import xx.h;
import xx.w;
import z30.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/feature/ecs/gift/ui/EcsGiftSendThanksLogicUI;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "a", "plugin-gift_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class EcsGiftSendThanksLogicUI extends MMBaseActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f62189i = 0;

    /* renamed from: f, reason: collision with root package name */
    public final j0 f62190f = new j0(null);

    /* renamed from: g, reason: collision with root package name */
    public String f62191g;

    /* renamed from: h, reason: collision with root package name */
    public w f62192h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/feature/ecs/gift/ui/EcsGiftSendThanksLogicUI$a;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "com/tencent/mm/feature/ecs/gift/ui/a", "plugin-gift_release"}, k = 1, mv = {1, 9, 0})
    @ve0.a
    public static final class a implements j {
        static {
            new com.tencent.mm.feature.ecs.gift.ui.a(null);
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            o3 o3VarFa;
            IPCString iPCString = (IPCString) obj;
            d3 d3VarN = null;
            String str = iPCString != null ? iPCString.f64406d : null;
            i3 i3Var = (i3) j1.s(i3.class);
            boolean zU2 = true;
            if (i3Var != null && (o3VarFa = ((u1) i3Var).fa()) != null) {
                d3VarN = o3VarFa.n(str, true);
            }
            if (rVar != null) {
                if (d3VarN == null) {
                    zU2 = false;
                } else if (!d3.E4(d3VarN.h1())) {
                    zU2 = d3VarN.u2();
                }
                rVar.a(new IPCBoolean(zU2));
            }
        }
    }

    public static final void F6(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI, boolean z16) {
        ecsGiftSendThanksLogicUI.getClass();
        if (!z16) {
            ((d1) ((x1) n0.c(x1.class))).ga(false);
            ecsGiftSendThanksLogicUI.finish();
            return;
        }
        f50 f50Var = new f50();
        f50Var.f239836d = ecsGiftSendThanksLogicUI.f62191g;
        boolean[] zArr = f50Var.f239838f;
        zArr[2] = true;
        f50Var.f239837e = 1;
        zArr[3] = true;
        l lVar = new l();
        lVar.f66574a = f50Var;
        lVar.f66575b = new g50();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_sendthankspresent";
        lVar.f66577d = 16308;
        ((i) ((x) n0.c(x.class))).aa(lVar.a(), new g(ecsGiftSendThanksLogicUI));
    }

    public final void G6() {
        x0 x0VarB = m.b(this);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, b0.f293133a, null, new h(this, null), 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("order_id");
        if (stringExtra == null || stringExtra.length() == 0) {
            G6();
            return;
        }
        this.f62191g = stringExtra;
        z40 z40Var = new z40();
        z40Var.f246560d = stringExtra;
        boolean[] zArr = z40Var.f246562f;
        zArr[2] = true;
        z40Var.f246561e = 1;
        zArr[3] = true;
        l lVar = new l();
        lVar.f66574a = z40Var;
        lVar.f66575b = new a50();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getpresentuserattr";
        lVar.f66577d = 20679;
        ((i) ((x) n0.c(x.class))).aa(lVar.a(), new xx.j(this));
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f62190f.observe(this, new xx.i(this));
    }
}
