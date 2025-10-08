package f54;

import android.content.Context;
import android.content.Intent;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.textstatus.ui.TextStatusShowExpireStatusUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import e64.f1;
import e64.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import kotlin.jvm.internal.o;
import rg0.j1;
import tw4.e1;
import tw4.u7;

/* loaded from: classes4.dex */
public abstract class n extends r implements u0 {

    /* renamed from: e */
    public r3 f226031e;

    /* renamed from: f */
    public Context f226032f;

    public abstract void n(String str, b64.f fVar, String str2);

    public final void o(Context context) {
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) TextStatusShowExpireStatusUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/convert/like/ShowStatusHistoryItemConvert", "goToStatusExpiredTipsPage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/textstatus/convert/like/ShowStatusHistoryItemConvert", "goToStatusExpiredTipsPage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        g1 g1Var;
        j1.d().s(4245, this);
        m2.j("MicroMsg.TextStatus.ShowStatusHistory", "onSceneEnd() called with: errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str + ", scene = " + n1Var, null);
        if (i16 != 0 || i17 != 0) {
            r3 r3Var = this.f226031e;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f226031e = null;
            Context context = a3.f181960a;
            u7.m(context, context.getString(R.string.jwt));
            return;
        }
        r3 r3Var2 = this.f226031e;
        if (r3Var2 != null) {
            r3Var2.dismiss();
        }
        this.f226031e = null;
        t54.f fVar = n1Var instanceof t54.f ? (t54.f) n1Var : null;
        if (fVar == null || (g1Var = fVar.f361629f) == null) {
            return;
        }
        LinkedList linkedList = g1Var.f219102d;
        if (x8.L0(linkedList)) {
            m2.s("MicroMsg.TextStatus.ShowStatusHistory", "onSceneEnd: histories isNullOrNil", null);
            o(this.f226032f);
            return;
        }
        e64.n1 n1Var2 = (e64.n1) linkedList.get(0);
        b64.f fVarA = n1Var2 != null ? u54.b.a(n1Var2) : null;
        if (fVarA == null) {
            o(this.f226032f);
            return;
        }
        String strA = tf1.a.a();
        o.f(strA, "username(...)");
        n(strA, fVarA, fVar.f361632i);
    }

    public final void p(Context context, String statusId, String str) {
        o.g(context, "context");
        o.g(statusId, "statusId");
        t54.f fVar = new t54.f(null, 4L, 0L, 1L, null, 16, null);
        fVar.f361632i = str;
        f1 f1Var = fVar.f361631h;
        if (f1Var != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(statusId);
            f1Var.f219086h = linkedList;
        }
        Objects.toString(f1Var != null ? f1Var.f219086h : null);
        j1.d().a(4245, this);
        j1.d().g(fVar);
        r3 r3Var = this.f226031e;
        if (r3Var != null) {
            if (!(!r3Var.isShowing())) {
                return;
            }
        }
        this.f226031e = e1.O(context, context.getString(R.string.vx), 3, context.getString(R.string.vx), false, true, new m(fVar, this));
    }
}
