package q40;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.Map;
import tw4.t4;

/* loaded from: classes9.dex */
public final class l0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f332976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f332977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f332978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b13.d f332979g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r40.k0 f332980h;

    public l0(m0 m0Var, Context context, Map map, b13.d dVar, r40.k0 k0Var) {
        this.f332976d = m0Var;
        this.f332977e = context;
        this.f332978f = map;
        this.f332979g = dVar;
        this.f332980h = k0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.d(menuItem);
        b13.d dVar = this.f332979g;
        m0 m0Var = this.f332976d;
        m0Var.getClass();
        int itemId = menuItem.getItemId();
        Context context = this.f332977e;
        Map map = this.f332978f;
        r40.k0 k0Var = this.f332980h;
        if (itemId == m0Var.f332981d) {
            boolean zGa = m0Var.ga(map);
            if (zGa) {
                dVar.f(k0Var.f341881a, k0Var.f341882b, "com.tencent.map", false, true);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 4, "com.tencent.map");
            } else {
                zi4.f fVar = new zi4.f(context);
                fVar.f445103b = "mmdownloadapp_JjNedmtv7FDUquSYR5";
                ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 5);
            }
            m0Var.ma("com.tencent.map", zGa, map);
            return;
        }
        if (kotlin.jvm.internal.o.b(menuItem.getTitle(), context.getString(R.string.bry))) {
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", x03.w.b(k0Var.f341881a));
            intent.putExtra("Retr_Msg_Id", k0Var.f341883c);
            intent.putExtra("Retr_Msg_Type", 48);
            intent.putExtra("Retr_MsgTalker", k0Var.f341884d);
            oq4.l.u(context, ".ui.chatting.ChattingSendDataToDeviceUI", intent, null);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (kotlin.jvm.internal.o.b((String) entry.getValue(), menuItem.getTitle())) {
                dVar.f(k0Var.f341881a, k0Var.f341882b, str, false, true);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 4, str);
                m0Var.ma(str, true, map);
                return;
            }
        }
    }
}
