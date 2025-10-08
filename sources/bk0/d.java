package bk0;

import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l23.a0;
import l23.r;
import l23.s;
import l23.v;
import oh5.f0;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f16571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f16572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16573f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, a0 a0Var, int i16) {
        super(0);
        this.f16571d = eVar;
        this.f16572e = a0Var;
        this.f16573f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        j23.i mVar;
        r rVar;
        f0 f0Var;
        f0 f0Var2;
        r rVar2;
        e eVar = this.f16571d;
        eVar.getClass();
        a0 a0Var = this.f16572e;
        int iOptInt = a0Var.optInt("parentId", 0);
        if (iOptInt == 0) {
            s sVar = (s) eVar.f295323a;
            if (sVar != null) {
                String strOptString = a0Var.optString("containerTag");
                o.f(strOptString, "optString(...)");
                mVar = sVar.E(strOptString);
            } else {
                mVar = null;
            }
            if (!(mVar instanceof j23.i)) {
                mVar = null;
            }
        } else {
            s sVar2 = (s) eVar.f295323a;
            Object obj = (sVar2 == null || (rVar = sVar2.f295352d) == null) ? null : rVar.f295350a.get(Integer.valueOf(iOptInt));
            if (obj instanceof j23.i) {
                mVar = (j23.i) obj;
            } else if (obj instanceof j23.f) {
                FrameLayout parentView = ((j23.f) obj).getCoverViewHolder();
                o.g(parentView, "parentView");
                mVar = new m(parentView);
            } else {
                eVar.t(v.f295364c);
                mVar = null;
            }
        }
        f0 f0Var3 = f0.f319900a;
        if (mVar != null) {
            eVar.v(a0Var, mVar);
            s sVar3 = (s) eVar.f295323a;
            Object obj2 = (sVar3 == null || (rVar2 = sVar3.f295352d) == null) ? null : rVar2.f295350a.get(Integer.valueOf(this.f16573f));
            if (obj2 == null) {
                obj2 = null;
            }
            if (obj2 != null) {
                eVar.w(a0Var, obj2, mVar);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.BaseCoverViewOperator", "(context?.getCoverViewManager()?.getView(viewId) as? ViewType) wrong;data:" + a0Var + ' ', null);
                eVar.t(v.f295362a);
            }
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.BaseCoverViewOperator", "getParentOrContainerDelegate nil,data:" + a0Var, null);
            eVar.t(v.f295363b);
        }
        return f0Var3;
    }
}
