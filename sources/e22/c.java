package e22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC;
import com.tencent.mm.protocal.protobuf.FinderContact;
import d05.z;
import kotlin.jvm.internal.o;
import tw4.g4;
import tw4.o4;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class c implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i f218019d;

    public c(i iVar) {
        this.f218019d = iVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        FinderContact finderContact;
        sw0 sw0Var;
        sw0 sw0Var2;
        FinderContact finderContact2;
        if (g4Var.z()) {
            i iVar = this.f218019d;
            boolean zM = iVar.m();
            sw0 sw0Var3 = iVar.f218026g;
            String username = null;
            String username2 = (sw0Var3 == null || (finderContact2 = (FinderContact) sw0Var3.getCustom(1)) == null) ? null : finderContact2.getUsername();
            AppCompatActivity appCompatActivity = iVar.f441035d;
            boolean z16 = false;
            if (o.b(username2, np2.c.e(appCompatActivity))) {
                FinderActivityParticipateUIC finderActivityParticipateUIC = (FinderActivityParticipateUIC) z.f207384a.a(appCompatActivity).a(FinderActivityParticipateUIC.class);
                vr2 vr2Var = iVar.f218025f;
                if (!finderActivityParticipateUIC.K3((vr2Var == null || (sw0Var2 = (sw0) vr2Var.getCustom(16)) == null) ? 0 : sw0Var2.getInteger(12), (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? 0L : sw0Var.getLong(13))) {
                    z16 = true;
                }
            }
            if (z16) {
                g4Var.l(20004, iVar.f441035d.getResources().getString(R.string.cic), R.raw.finder_outlined_turnoff, zM);
                return;
            }
            sw0 sw0Var4 = iVar.f218026g;
            if (sw0Var4 != null && (finderContact = (FinderContact) sw0Var4.getCustom(1)) != null) {
                username = finderContact.getUsername();
            }
            if (o.b(username, np2.c.e(iVar.f441035d))) {
                return;
            }
            g4Var.l(20005, iVar.f441035d.getResources().getString(R.string.dy4), R.raw.icons_outlined_report_problem, zM);
        }
    }
}
