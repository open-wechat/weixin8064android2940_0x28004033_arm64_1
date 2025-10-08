package ca2;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.mm.view.MMPAGView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import s65.i2;
import s65.k2;
import s65.x5;
import vh5.l;
import x52.nl;

/* loaded from: classes3.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f21273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f21274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f21273d = jVar;
        this.f21274e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f21273d, this.f21274e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j jVar = this.f21273d;
        MMPAGView mMPAGView = jVar.f21301p;
        if (mMPAGView != null) {
            mMPAGView.d();
        }
        k2 k2Var = k2.f352543a;
        MMPAGView mMPAGView2 = jVar.f21301p;
        i2[] i2VarArr = i2.f352507d;
        MMPAGView mMPAGView3 = jVar.f21301p;
        if (mMPAGView3 != null) {
            mMPAGView3.o(nl.f420402a.a(x5.T));
        }
        MMPAGView mMPAGView4 = jVar.f21301p;
        if (mMPAGView4 != null) {
            AssetManager assets = this.f21274e.getAssets();
            o.f(assets, "getAssets(...)");
            mMPAGView4.k(assets, jVar.f21289d);
        }
        MMPAGView mMPAGView5 = jVar.f21301p;
        if (mMPAGView5 == null) {
            return null;
        }
        mMPAGView5.setRepeatCount(0);
        return f0.f319900a;
    }
}
