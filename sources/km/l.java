package km;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.ManageChatroomUI;
import com.tencent.mm.chatroom.ui.l3;
import com.tencent.mm.chatroom.ui.m3;
import com.tencent.mm.chatroom.ui.n3;
import com.tencent.mm.chatroom.ui.o3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import tw4.e1;
import tw4.u7;
import wq4.ib0;

/* loaded from: classes13.dex */
public class l implements u0 {

    /* renamed from: d */
    public final k f291385d;

    /* renamed from: e */
    public final Context f291386e;

    /* renamed from: g */
    public boolean f291388g;

    /* renamed from: h */
    public Runnable f291389h;

    /* renamed from: i */
    public Runnable f291390i;

    /* renamed from: m */
    public final AtomicBoolean f291391m = new AtomicBoolean(false);

    /* renamed from: f */
    public r3 f291387f = null;

    public l(Context context, k kVar) {
        this.f291386e = context;
        this.f291385d = kVar;
    }

    public final void a(boolean z16, ib0 ib0Var, int i16) {
        k kVar = this.f291385d;
        if (kVar != null) {
            n3 n3Var = (n3) kVar;
            ManageChatroomUI manageChatroomUI = n3Var.f61407c;
            Context context = n3Var.f61405a;
            if (ib0Var == null || !z16) {
                int i17 = ManageChatroomUI.f60850t;
                u7.i(context, context.getResources().getString(R.string.bq9), R.raw.icons_filled_error);
                l3 l3Var = new l3(n3Var, i16);
                manageChatroomUI.getClass();
                new q3().postDelayed(new o3(manageChatroomUI, l3Var), 1000L);
                return;
            }
            int i18 = ManageChatroomUI.f60850t;
            int i19 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = context.getResources().getString(R.string.bqa);
            b4Var.b(R.raw.icons_filled_done);
            m3 m3Var = new m3(n3Var, b4Var.c(), i16);
            manageChatroomUI.getClass();
            new q3().postDelayed(new o3(manageChatroomUI, m3Var), 1000L);
        }
    }

    public final void b() {
        if (this.f291388g) {
            Runnable runnable = this.f291390i;
            if (runnable != null) {
                x3.l(runnable);
            }
            r3 r3Var = this.f291387f;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f291387f = null;
            }
        }
        x3.l(this.f291389h);
        j1.n().f345592b.s(6217, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "onSceneEnd, errType = " + i16 + ", errCode = " + i17 + "," + str, null);
        if (!(n1Var instanceof q) || n1Var.getType() != 6217) {
            m2.s("MicroMsg.CheckFinderManagerSwithFun", "not expected scene,  type = " + n1Var.getType(), null);
            return;
        }
        b();
        if (i16 == 0 && i17 == 0) {
            a(true, (ib0) ((q) n1Var).f291420e.f66621b.f66604a, 0);
            return;
        }
        if (!x8.K0(str)) {
            e1.r(this.f291386e, str, "");
        }
        a(false, null, i17);
    }
}
