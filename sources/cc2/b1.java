package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22080d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22081e;

    /* renamed from: f, reason: collision with root package name */
    public int f22082f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22083g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c1 f22084h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22085i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22086m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f22087n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p8 f22088o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, View view, LoadingSwitchBtn loadingSwitchBtn, boolean z16, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22084h = c1Var;
        this.f22085i = view;
        this.f22086m = loadingSwitchBtn;
        this.f22087n = z16;
        this.f22088o = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b1 b1Var = new b1(this.f22084h, this.f22085i, this.f22086m, this.f22087n, this.f22088o, continuation);
        b1Var.f22083g = ((Boolean) obj).booleanValue();
        return b1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22082f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22083g;
            View view = this.f22085i;
            String string = ((TextView) view.findViewById(R.id.f41969i31)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.hx7);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            LoadingSwitchBtn loadingSwitchBtn = this.f22086m;
            c1 c1Var = this.f22084h;
            c1Var.s(string, viewFindViewById, loadingSwitchBtn);
            dc2.e.e(c1Var, false, 1, null);
            p8 p8Var = this.f22088o;
            this.f22080d = p8Var;
            this.f22081e = c1Var;
            this.f22083g = z16;
            this.f22082f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            if (this.f22087n) {
                tw4.u7.b(p8Var.f22521d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lum));
                d1.f22150a = false;
                nVar.a(Boolean.FALSE);
            } else {
                boolean zY = ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 16384);
                com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "enable/disable link mic. curEnableLinkMic:" + ((zd2.d4) p8Var.c(zd2.d4.class)).U3() + " isOpenMicIntercom: " + zY, null);
                if ((zY || n1.f22451a) && z16) {
                    tw4.u7.b(p8Var.f22521d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dv9));
                    d1.f22150a = false;
                    nVar.a(Boolean.FALSE);
                } else {
                    d1.f22150a = z16;
                    p8Var.i(64, z16, c1Var.k(), new a1(z16, p8Var, c1Var, nVar));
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
