package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;

/* loaded from: classes6.dex */
public final class l0 extends ob3.a {

    /* renamed from: d */
    public b93.v f315702d;

    /* renamed from: e */
    public vx4.c f315703e;

    /* renamed from: f */
    public boolean f315704f;

    /* renamed from: g */
    public boolean f315705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final jy4.e I3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final String J3() {
        String str;
        jy4.e eVarI3 = I3();
        return (eVarI3 == null || (str = eVarI3.f284748w) == null) ? "" : str;
    }

    public final void K3() {
        String str;
        String str2;
        if (this.f315704f) {
            return;
        }
        lw.d0 d0Var = (lw.d0) bv4.n0.c(lw.d0.class);
        s83.i iVar = new s83.i(getContext());
        ((kw.m) d0Var).getClass();
        ly4.b bVar = new ly4.b(iVar);
        this.f315702d = bVar;
        jy4.e eVarI3 = I3();
        String str3 = "";
        if (eVarI3 == null || (str = eVarI3.E) == null) {
            str = "";
        }
        String strJ3 = J3();
        jy4.e eVarI32 = I3();
        bVar.c0(str, strJ3, eVarI32 != null ? eVarI32.f284739n : 0, true);
        c93.e eVar = this.f315702d;
        kotlin.jvm.internal.o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.multitask.IFilesPageMultiTaskHelper");
        ly4.c cVar = (ly4.c) eVar;
        String strJ32 = J3();
        jy4.e eVarI33 = I3();
        if (eVarI33 != null && (str2 = eVarI33.f284747v) != null) {
            str3 = str2;
        }
        ((ly4.b) cVar).d0(strJ32, str3);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        AbsHandOffFile absHandOffFile = ((d) d05.z.f207384a.a(activity).a(d.class)).f315647d;
        if (absHandOffFile != null) {
            b93.v vVar = this.f315702d;
            absHandOffFile.saveToMultiTaskInfo(vVar != null ? vVar.f13397a : null);
        }
        this.f315704f = true;
    }

    public final void L3() {
        vx4.b bVar;
        String str;
        String str2;
        if (this.f315705g) {
            return;
        }
        if (((lw.d0) bv4.n0.c(lw.d0.class)) != null) {
            bVar = new vx4.b(new wh1.a(getContext()));
            jy4.e eVarI3 = I3();
            String str3 = "";
            if (eVarI3 == null || (str = eVarI3.E) == null) {
                str = "";
            }
            String strJ3 = J3();
            jy4.e eVarI32 = I3();
            bVar.x2(str, strJ3, eVarI32 != null ? eVarI32.f284739n : 0, true);
            String strJ32 = J3();
            jy4.e eVarI33 = I3();
            if (eVarI33 != null && (str2 = eVarI33.f284747v) != null) {
                str3 = str2;
            }
            bVar.y2(strJ32, str3);
            this.f315705g = true;
        } else {
            bVar = null;
        }
        this.f315703e = bVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        Object obj = this.f315703e;
        if (obj != null) {
            ((m4) obj).r2();
        }
    }
}
