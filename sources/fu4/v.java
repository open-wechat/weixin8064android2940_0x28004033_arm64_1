package fu4;

import com.tencent.mm.sensitive.ui.SysPermissionDialogUI;
import java.util.ArrayList;
import oh5.f0;
import ph5.n0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f233735d;

    /* renamed from: e */
    public final /* synthetic */ SysPermissionDialogUI f233736e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f233737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(h0 h0Var, SysPermissionDialogUI sysPermissionDialogUI, di5.l lVar) {
        super(1);
        this.f233735d = h0Var;
        this.f233736e = sysPermissionDialogUI;
        this.f233737f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f0 f0Var2 = f0.f319900a;
        di5.l lVar = this.f233737f;
        if (zBooleanValue) {
            eu4.h hVar = eu4.h.f224079a;
            h0 h0Var = this.f233735d;
            eu4.h.b(hVar, 102L, Long.valueOf(h0Var.f439633e), null, null, 12, null);
            SysPermissionDialogUI sysPermissionDialogUI = this.f233736e;
            ArrayList arrayList = sysPermissionDialogUI.f182712g;
            kotlin.jvm.internal.o.d(arrayList);
            arrayList.remove(h0Var);
            ArrayList arrayList2 = sysPermissionDialogUI.f182712g;
            kotlin.jvm.internal.o.d(arrayList2);
            h0 h0Var2 = (h0) n0.X(arrayList2);
            if (h0Var2 != null) {
                sysPermissionDialogUI.K6(h0Var2, lVar);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        return f0Var2;
    }
}
