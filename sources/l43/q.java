package l43;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.OperationInterceptorLayout;
import kotlin.jvm.internal.i0;

/* loaded from: classes3.dex */
public final class q extends a implements l, n4.p {
    public final View A;
    public final t B;
    public n C;
    public n4.t D;
    public String E;
    public x F;
    public OperationInterceptorLayout G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View itemView, t mediaType) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        this.A = itemView;
        this.B = mediaType;
        this.E = "";
    }

    @Override // l43.l
    public void B() {
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.B();
        }
    }

    @Override // n4.p
    public void a(n4.r rVar, float f16, float f17) {
        this.A.setTranslationX(f16);
    }

    @Override // l43.l
    public void b(r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        this.E = bindContext.f295711a.getId();
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.b(bindContext);
        }
    }

    @Override // l43.l
    public void h() {
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.h();
        }
    }

    @Override // l43.l
    public j53.b k() {
        n nVar = this.C;
        if (nVar != null) {
            return nVar.k();
        }
        return null;
    }

    @Override // l43.l
    public j53.e n() {
        return this.F;
    }

    @Override // l43.l
    public void onPause() {
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.onPause();
        }
    }

    @Override // l43.l
    public void onResume() {
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.onResume();
        }
    }

    @Override // l43.l
    public void p(float f16) {
        n nVar = this.C;
        if (nVar != null) {
            nVar.p(f16);
        }
    }

    @Override // l43.l
    public void recycle() {
        z();
        n nVar = this.C;
        if (nVar != null) {
            nVar.recycle();
        }
    }

    @Override // l43.l
    public void s(View parentView) {
        n nVarY0;
        kotlin.jvm.internal.o.g(parentView, "parentView");
        n4.u uVar = new n4.u();
        uVar.f308643i = 0.0f;
        uVar.a(0.8f);
        uVar.b(10000.0f);
        n4.q qVar = n4.r.f308615l;
        View itemView = this.A;
        n4.t tVar = new n4.t(itemView, qVar);
        tVar.f308633s = uVar;
        this.D = tVar;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p pVar = new p(context);
        if (this.C == null) {
            m mVar = (m) pVar.c(i0.a(m.class));
            View viewFindViewById = itemView.findViewById(R.id.sf8);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.G = (OperationInterceptorLayout) viewFindViewById;
            if (mVar != null) {
                kotlin.jvm.internal.o.f(itemView, "itemView");
                Context context2 = itemView.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                nVarY0 = mVar.y0(context2, pVar, this.B);
            } else {
                nVarY0 = null;
            }
            this.C = nVarY0;
            if (nVarY0 != null) {
                nVarY0.o(z());
            }
            n nVar = this.C;
            if (nVar != null) {
                OperationInterceptorLayout operationInterceptorLayout = this.G;
                if (operationInterceptorLayout == null) {
                    kotlin.jvm.internal.o.o("interceptorLayout");
                    throw null;
                }
                nVar.s(operationInterceptorLayout);
            }
            OperationInterceptorLayout operationInterceptorLayout2 = this.G;
            if (operationInterceptorLayout2 == null) {
                kotlin.jvm.internal.o.o("interceptorLayout");
                throw null;
            }
            operationInterceptorLayout2.setLayer(this.C);
            k43.i iVar = (k43.i) pVar.c(i0.a(k43.i.class));
            OperationInterceptorLayout operationInterceptorLayout3 = this.G;
            if (operationInterceptorLayout3 == null) {
                kotlin.jvm.internal.o.o("interceptorLayout");
                throw null;
            }
            n nVar2 = this.C;
            kotlin.jvm.internal.o.d(nVar2);
            this.F = new x(operationInterceptorLayout3, nVar2, iVar);
            ki5.d api = i0.a(o.class);
            x xVar = this.F;
            kotlin.jvm.internal.o.d(xVar);
            kotlin.jvm.internal.o.g(api, "api");
            pVar.d(ci5.a.b(api), xVar);
        }
    }

    public final String z() {
        String hexString = Integer.toHexString(hashCode());
        kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
        return hexString;
    }
}
