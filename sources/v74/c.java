package v74;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.yz;
import oh5.f0;
import rd5.t0;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f380038d;

    /* renamed from: e */
    public final /* synthetic */ boolean f380039e;

    /* renamed from: f */
    public final /* synthetic */ z f380040f;

    /* renamed from: g */
    public final /* synthetic */ Context f380041g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f380042h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, boolean z17, z zVar, Context context, di5.l lVar) {
        super(1);
        this.f380038d = z16;
        this.f380039e = z17;
        this.f380040f = zVar;
        this.f380041g = context;
        this.f380042h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yz yzVar = (yz) obj;
        StringBuilder sb6 = new StringBuilder("checkMembershipStatus fetchMembershipAsync callback membershipInfo: ");
        sb6.append(yzVar != null ? Integer.valueOf(yzVar.f246495d) : null);
        sb6.append(", needRetry: ");
        sb6.append(this.f380038d);
        sb6.append(", isRetry: ");
        sb6.append(this.f380039e);
        m2.j("MicroMsg.TingMembershipHelper", sb6.toString(), null);
        if (!this.f380039e) {
            r3 r3Var = this.f380040f.f380091b;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            z zVar = this.f380040f;
            Context context = this.f380041g;
            r3 r3VarG = r3.g(context, context.getString(R.string.vx), true, 0, null);
            r3VarG.show();
            zVar.f380091b = r3VarG;
        }
        if (yzVar != null && yzVar.f246495d == 1) {
            di5.l lVar = this.f380042h;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            r3 r3Var2 = this.f380040f.f380091b;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
        } else if (this.f380038d) {
            ((t0) t0.f344539d).j(new b(this.f380040f, this.f380041g, this.f380042h), 2000L);
        } else {
            di5.l lVar2 = this.f380042h;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
            r3 r3Var3 = this.f380040f.f380091b;
            if (r3Var3 != null) {
                r3Var3.dismiss();
            }
        }
        return f0.f319900a;
    }
}
