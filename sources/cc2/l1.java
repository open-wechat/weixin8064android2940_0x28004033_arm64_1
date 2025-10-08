package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22400d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22401e;

    /* renamed from: f, reason: collision with root package name */
    public int f22402f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m1 f22404h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22405i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22406m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f22407n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p8 f22408o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, View view, LoadingSwitchBtn loadingSwitchBtn, boolean z16, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22404h = m1Var;
        this.f22405i = view;
        this.f22406m = loadingSwitchBtn;
        this.f22407n = z16;
        this.f22408o = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l1 l1Var = new l1(this.f22404h, this.f22405i, this.f22406m, this.f22407n, this.f22408o, continuation);
        l1Var.f22403g = ((Boolean) obj).booleanValue();
        return l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22402f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22403g;
            View view = this.f22405i;
            String string = ((TextView) view.findViewById(R.id.f43611oo3)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.hxc);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            LoadingSwitchBtn loadingSwitchBtn = this.f22406m;
            m1 m1Var = this.f22404h;
            m1Var.s(string, viewFindViewById, loadingSwitchBtn);
            dc2.e.e(m1Var, false, 1, null);
            m1 m1Var2 = this.f22404h;
            p8 p8Var = this.f22408o;
            this.f22400d = p8Var;
            this.f22401e = m1Var2;
            this.f22403g = z16;
            this.f22402f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            if (this.f22407n) {
                tw4.u7.b(p8Var.f22521d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lul));
                nVar.a(Boolean.FALSE);
                n1.f22451a = false;
            } else {
                List list = ((zd2.d4) p8Var.c(zd2.d4.class)).f443714w;
                int size = list != null ? list.size() : 0;
                boolean zY = ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 64);
                com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "SHEET_MORE_ACTION_MIC_INTERCOM " + size + " isOpenMic: " + zY + " flag: " + ((zd2.d4) p8Var.c(zd2.d4.class)).E, null);
                MMActivity context = p8Var.f22521d;
                if ((zY || size != 0 || d1.f22150a) && z16) {
                    tw4.u7.b(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvh));
                    nVar.a(Boolean.FALSE);
                    n1.f22451a = false;
                } else {
                    k1 k1Var = new k1(p8Var, rVar, z16, m1Var2, nVar);
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_MIC_INTERCOM_GUIDE_TYPE_INT_SYNC;
                    if (r2VarD.r(y2Var, 0) == 0) {
                        new lb2.d(context, k1Var).u();
                        rg0.j1.u().d().x(y2Var, 1);
                    } else {
                        k1Var.invoke();
                    }
                }
            }
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
