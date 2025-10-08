package d62;

import ah0.v;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import nt0.x1;
import p53.u0;
import ph5.n0;
import r53.i3;
import rg0.j1;
import wq4.kg1;
import y62.ju;
import zd2.e0;
import zd2.g0;
import zd2.g6;
import zd2.h6;
import zd2.j6;
import zd2.o6;
import zd2.v0;

/* loaded from: classes.dex */
public final class h extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f208366p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f208367q;

    /* renamed from: r, reason: collision with root package name */
    public g6 f208368r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MMActivity context, ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f208366p = oh5.h.a(new e(context, this));
        this.f208367q = context.getIntent().getBooleanExtra("key_enter_live_param_is_from_chat_group", false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        String string;
        String strA;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 226) {
            if (bundle == null || bundle.getInt("requestCode") != 16) {
                return;
            }
            boolean z16 = bundle.getBoolean("is_share_success");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("current_group_select");
            if (z16) {
                if (stringArrayList != null && !stringArrayList.isEmpty()) {
                    z = false;
                }
                if (!z) {
                    kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new f(stringArrayList, this, null), 3, null);
                }
            }
            StringBuilder sb6 = new StringBuilder("handleShareToChatGroup: ");
            sb6.append(z16);
            sb6.append(" groupId: ");
            sb6.append(stringArrayList != null ? n0.e0(stringArrayList, ",", null, null, 0, null, null, 62, null) : null);
            m2.j("Finder.FinderLiveBoxGroupHintPlugin", sb6.toString(), null);
            return;
        }
        if (iOrdinal != 235) {
            return;
        }
        if ((bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW") : false) || g0.D3((g0) P0(g0.class), null, 1, null)) {
            return;
        }
        ju juVar = (ju) T0(ju.class);
        if ((juVar == null || juVar.S3()) ? false : true) {
            b62.h hVarS1 = s1();
            kg1 kg1Var = (kg1) ((e0) P0(e0.class)).f443734m.getValue();
            if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
                string = "";
            }
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(string, true);
            if (d3VarN == null) {
                strA = a3.j(R.string.f47443dg4);
                kotlin.jvm.internal.o.f(strA, "getString(...)");
            } else {
                ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
                strA = x1.a(d3VarN, string);
                kotlin.jvm.internal.o.f(strA, "getDisplayName(...)");
            }
            hVarS1.f12780f = strA;
            StringBuilder sb7 = new StringBuilder("isFromChatEnter: ");
            boolean z17 = this.f208367q;
            sb7.append(z17);
            sb7.append(", ");
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_LIVE_BOX_HINT_INT_SYNC;
            sb7.append(r2VarD.r(y2Var, 0) == 0);
            m2.j("Finder.FinderLiveBoxGroupHintPlugin", sb7.toString(), null);
            if (z17) {
                if (j1.u().d().r(y2Var, 0) == 0) {
                    g6 g6Var = new g6(h6.f443824h, new b(this), new c(this), null, 8, null);
                    v.V(new j6((o6) P0(o6.class), g6Var));
                    this.f208368r = g6Var;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final b62.h s1() {
        return (b62.h) ((oh5.n) this.f208366p).getValue();
    }
}
