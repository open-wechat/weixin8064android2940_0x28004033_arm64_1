package y62;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ow extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f431441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f431443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s65.v1 f431444g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow(rw rwVar, String str, int i16, s65.v1 v1Var, Continuation continuation) {
        super(2, continuation);
        this.f431441d = rwVar;
        this.f431442e = str;
        this.f431443f = i16;
        this.f431444g = v1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ow(this.f431441d, this.f431442e, this.f431443f, this.f431444g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ow owVar = (ow) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        owVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rw rwVar = this.f431441d;
        ImageView imageView = (ImageView) rwVar.findViewById(R.id.r5s);
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        MMPAGView mMPAGViewO3 = rwVar.O3();
        if (mMPAGViewO3 != null) {
            mMPAGViewO3.setVisibility(0);
            yi.j jVarA = pe2.d.f326752a.a();
            String str = this.f431442e;
            if (str == null) {
                str = "";
            }
            yi.j.c(jVarA, str, mMPAGViewO3, rwVar.f431654m, null, 8, null);
            mMPAGViewO3.d();
            mMPAGViewO3.setRepeatCount(this.f431443f);
            mMPAGViewO3.setProgress(0.0d);
            s65.v1 v1Var = this.f431444g;
            if (v1Var != null) {
                mMPAGViewO3.a(v1Var);
            }
            mMPAGViewO3.g();
        }
        return oh5.f0.f319900a;
    }
}
