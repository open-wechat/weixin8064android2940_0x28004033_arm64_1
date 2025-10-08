package vh2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;
import vh5.l;
import wq4.dr2;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f381754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f381755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f381756f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.tencent.mm.modelbase.f fVar, h hVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f381754d = fVar;
        this.f381755e = hVar;
        this.f381756f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f381754d, this.f381755e, this.f381756f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("#loadDataWithCgi cgi end. errType=");
        com.tencent.mm.modelbase.f fVar = this.f381754d;
        sb6.append(fVar.f66520a);
        sb6.append(", errCode=");
        sb6.append(fVar.f66521b);
        sb6.append(", errMsg=");
        sb6.append(fVar.f66522c);
        sb6.append(", themeId=");
        h hVar = this.f381755e;
        sb6.append(hVar.f381782g);
        m2.j("Finder.LiveSpecialFragmentViewCallback", sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            dr2 dr2Var = (dr2) fVar.f66523d;
            hVar.f381779d = dr2Var;
            hVar.a(dr2Var, this.f381756f);
            hVar.f381784i.E3(((dr2) fVar.f66523d).f397540w * 1000);
        }
        if (((dr2) fVar.f66523d).getBaseResponse().f403044d == -101) {
            oh5 oh5Var = ((dr2) fVar.f66523d).getBaseResponse().f403045e;
            String string = oh5Var != null ? oh5Var.f406577d : null;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = ((MMActivity) hVar.f381776a).getResources().getString(R.string.m9h);
                o.f(string, "getString(...)");
            }
            m2.j("Finder.LiveSpecialFragmentViewCallback", "loadDataWithCgi: theme is disable, finish activity, toastMsg=".concat(string), null);
            u7.makeText(hVar.f381776a, string, 0).show();
            hVar.f381776a.finish();
        }
        return f0.f319900a;
    }
}
