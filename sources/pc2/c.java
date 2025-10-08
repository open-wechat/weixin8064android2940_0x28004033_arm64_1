package pc2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.view.MMPAGView;
import di5.p;
import dz0.d2;
import dz0.pa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import s65.i2;
import s65.k2;
import s65.x5;
import vh5.l;
import x52.nl;

/* loaded from: classes3.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public Object f326517d;

    /* renamed from: e */
    public int f326518e;

    /* renamed from: f */
    public final /* synthetic */ String f326519f;

    /* renamed from: g */
    public final /* synthetic */ MMPAGView f326520g;

    /* renamed from: h */
    public final /* synthetic */ MMRoundCornerImageView f326521h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, MMPAGView mMPAGView, MMRoundCornerImageView mMRoundCornerImageView, Continuation continuation) {
        super(2, continuation);
        this.f326519f = str;
        this.f326520g = mMPAGView;
        this.f326521h = mMRoundCornerImageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f326519f, this.f326520g, this.f326521h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326518e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pa paVar = (pa) n0.c(pa.class);
            String str2 = this.f326519f;
            String strA = z2.a(str2);
            o.f(strA, "getMD5String(...)");
            String strFa = ((d2) paVar).Fa("banner_pag_dir", strA);
            k92.l lVar = k92.l.f287819a;
            this.f326517d = strFa;
            this.f326518e = 1;
            Object objA = lVar.a(str2, strFa, this);
            if (objA == aVar) {
                return aVar;
            }
            str = strFa;
            obj = objA;
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            str = (String) this.f326517d;
            ResultKt.throwOnFailure(obj);
        }
        boolean z16 = ((k92.i) obj) instanceof k92.h;
        MMRoundCornerImageView mMRoundCornerImageView = this.f326521h;
        MMPAGView mMPAGView = this.f326520g;
        if (z16) {
            mMPAGView.n();
            k2 k2Var = k2.f352543a;
            i2[] i2VarArr = i2.f352507d;
            mMPAGView.o(nl.f420402a.a(x5.M));
            mMPAGView.setComposition(str);
            mMPAGView.d();
            mMPAGView.setRepeatCount(-1);
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            a aVar2 = new a(mMPAGView, mMRoundCornerImageView, null);
            this.f326517d = null;
            this.f326518e = 2;
            if (kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            o0 o0Var2 = p1.f293214a;
            f3 f3Var2 = b0.f293133a;
            b bVar = new b(mMRoundCornerImageView, mMPAGView, null);
            this.f326517d = null;
            this.f326518e = 3;
            if (kotlinx.coroutines.l.g(f3Var2, bVar, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
