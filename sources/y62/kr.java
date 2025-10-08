package y62;

import android.content.Context;
import com.tencent.mm.R;
import wq4.rv1;

/* loaded from: classes.dex */
public final class kr implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ int f431130a;

    /* renamed from: b */
    public final /* synthetic */ rv1 f431131b;

    /* renamed from: c */
    public final /* synthetic */ String f431132c;

    /* renamed from: d */
    public final /* synthetic */ pr f431133d;

    public kr(int i16, rv1 rv1Var, String str, pr prVar) {
        this.f431130a = i16;
        this.f431131b = rv1Var;
        this.f431132c = str;
        this.f431133d = prVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("cgiBack: errCode=");
        sb6.append(fVar.f66521b);
        sb6.append(", errType=");
        sb6.append(fVar.f66520a);
        sb6.append(", opType=");
        int i16 = this.f431130a;
        sb6.append(i16);
        sb6.append(", noticeId=");
        rv1 rv1Var = this.f431131b;
        sb6.append(rv1Var.getString(4));
        sb6.append(", anchorUsername=");
        String str = this.f431132c;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", sb6.toString(), null);
        int i17 = fVar.f66521b;
        pr prVar = this.f431133d;
        if (i17 != 0 || fVar.f66520a != 0) {
            tw4.u7.makeText(prVar.B3(), R.string.msg_net_error, 0).show();
            return oh5.f0.f319900a;
        }
        rv1Var.set(1, Integer.valueOf(i16 == 1 ? 0 : 1));
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        String string = rv1Var.getString(4);
        if (string == null) {
            string = "";
        }
        rv1 rv1VarE = j1Var.e(str, string);
        if (rv1VarE != null) {
            rv1VarE.set(1, Integer.valueOf(rv1Var.getInteger(1)));
        } else {
            String string2 = rv1Var.getString(4);
            if (string2 != null) {
                j1Var.a(str, string2, rv1Var);
            }
        }
        if (i16 == 1) {
            prVar.c4(true);
            Context contextB3 = prVar.B3();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
            b4Var.f198353c = prVar.B3().getString(R.string.e0j);
            return b4Var.c();
        }
        prVar.c4(false);
        Context contextB32 = prVar.B3();
        int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(contextB32);
        b4Var2.b(R.raw.icons_outlined_done);
        b4Var2.f198353c = prVar.B3().getString(R.string.mo8);
        return b4Var2.c();
    }
}
