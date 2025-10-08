package gm2;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import f74.v3;
import f74.w3;
import gf5.fz;
import gf5.kb0;
import gf5.zw;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import ph5.c1;
import vh5.l;
import vj.l8;

/* loaded from: classes2.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f254558d;

    /* renamed from: e, reason: collision with root package name */
    public int f254559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f254560f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f254561g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f254562h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(WeakReference weakReference, long j16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f254560f = weakReference;
        this.f254561g = j16;
        this.f254562h = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f254560f, this.f254561g, this.f254562h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f254559e;
        long j16 = this.f254561g;
        WeakReference weakReference = this.f254560f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r3 r3VarE = h.f254567a.e(weakReference);
            l8 l8Var = (l8) n0.c(l8.class);
            String strValueOf = String.valueOf(j16);
            String strValueOf2 = String.valueOf(j16);
            this.f254558d = r3VarE;
            this.f254559e = 1;
            w3 w3Var = (w3) l8Var;
            w3Var.getClass();
            Object objC = y3.c(5000L, new v3(w3Var, strValueOf, strValueOf2, null), this);
            if (objC == aVar) {
                return aVar;
            }
            r3Var = r3VarE;
            obj = objC;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (r3) this.f254558d;
            ResultKt.throwOnFailure(obj);
        }
        kb0 kb0Var = (kb0) obj;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        f0 f0Var = f0.f319900a;
        if (kb0Var == null) {
            h.f254567a.f(weakReference, R.string.lg7);
            m2.s("MicroMsg.TingFinderMentionRouter", "tingItem is null", null);
            return f0Var;
        }
        fz fzVarD = kb0Var.d();
        if (!o.b(fzVarD != null ? fzVarD.getListenId() : null, String.valueOf(j16))) {
            h.f254567a.f(weakReference, R.string.lg7);
            StringBuilder sb6 = new StringBuilder("listenId not equal, listenId:");
            sb6.append(j16);
            sb6.append(", tingItemId:");
            fz fzVarD2 = kb0Var.d();
            sb6.append(fzVarD2 != null ? fzVarD2.getListenId() : null);
            m2.s("MicroMsg.TingFinderMentionRouter", sb6.toString(), null);
            return f0Var;
        }
        o00.e eVar = (o00.e) n0.c(o00.e.class);
        eVar.getClass();
        zw zwVar = new zw();
        zwVar.f246789f = kb0Var.d();
        zwVar.f246792i[3] = true;
        Context context = (Activity) weakReference.get();
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        byte[] byteArray = zwVar.toByteArray();
        Map mapK = c1.k(new oh5.l("needLoadMore", Boolean.FALSE));
        long j17 = this.f254562h;
        if (j17 != 0) {
            mapK.put("refCommentId", new Long(j17));
        }
        ((mp2.g) eVar).da(context, byteArray, mapK);
        return f0Var;
    }
}
