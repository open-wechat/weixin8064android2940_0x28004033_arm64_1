package y42;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.plugin.finder.viewmodel.component.xa;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import r53.i3;
import wq4.ok5;

/* loaded from: classes2.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f429540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f429541e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(boolean z16, Context context) {
        super(4);
        this.f429540d = z16;
        this.f429541e = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) obj4;
        if (iIntValue == 0 && iIntValue2 == 0) {
            if (n1Var != 0 && n1Var.getType() == 372) {
                o60.v vVar = n1Var instanceof o60.v ? (o60.v) n1Var : null;
                ok5 ok5Var = vVar != null ? ((ox0.e0) vVar).f322862g : null;
                String str = ok5Var != null ? ok5Var.f406625d : null;
                if (str == null) {
                    str = "";
                }
                StringBuilder sb6 = new StringBuilder("jumpToWeComProfile username=");
                sb6.append(str);
                sb6.append(" nickname=");
                sb6.append(ok5Var != null ? ok5Var.f406626e : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb6.toString(), null);
                boolean zK0 = x8.K0(str);
                Context context = this.f429541e;
                if (zK0) {
                    co.a.makeText(context, R.string.icr, 0).show();
                } else {
                    d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
                    Intent intent = new Intent();
                    vj.p.b(intent, ok5Var, 30);
                    if (d3VarN != null && !d3VarN.u2()) {
                        intent.putExtra("Contact_IsLBSFriend", true);
                    }
                    boolean z16 = this.f429540d;
                    intent.putExtra("Contact_IsHalfScreen", z16);
                    if (z16) {
                        d05.j0.a(intent, ob3.j.class);
                        d05.j0.a(intent, ob3.l.class);
                        AppCompatActivity activity = (AppCompatActivity) context;
                        kotlin.jvm.internal.o.g(activity, "activity");
                        d05.z zVar = d05.z.f207384a;
                        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(ki.class);
                        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                        ki kiVar = (ki) c1VarA;
                        bo2.q qVarE3 = ki.E3(kiVar, j45.o0.b("com.tencent.mm.plugin.profile.ui.ContactInfoUI", intent, false, 4, null), null, null, 6, null);
                        if (qVarE3 != null) {
                            qVarE3.setContentReachTop(new e2(qVarE3));
                        }
                        f2 f2Var = new f2(kiVar);
                        kotlin.jvm.internal.o.g(activity, "activity");
                        androidx.lifecycle.c1 c1VarA2 = zVar.a(activity).a(xa.class);
                        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                        kiVar.B3(xa.C3((xa) c1VarA2, 10, f2Var, null, 4, null));
                    } else {
                        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
