package hm2;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import f74.k8;
import f74.v3;
import f74.w3;
import gf5.c30;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import gf5.zw;
import gl.dd;
import gm2.h;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import mp2.g;
import oh5.f0;
import ph5.c1;
import vh5.l;
import vj.h9;
import vj.i9;
import vj.l8;
import x74.e;

/* loaded from: classes2.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public Object f263351d;

    /* renamed from: e */
    public Object f263352e;

    /* renamed from: f */
    public int f263353f;

    /* renamed from: g */
    public final /* synthetic */ c30 f263354g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f263355h;

    /* renamed from: i */
    public final /* synthetic */ dd f263356i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(c30 c30Var, WeakReference weakReference, dd ddVar, Continuation continuation) {
        super(2, continuation);
        this.f263354g = c30Var;
        this.f263355h = weakReference;
        this.f263356i = ddVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f263354g, this.f263355h, this.f263356i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objC;
        r3 r3Var;
        fz fzVarD;
        fz fzVarD2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f263353f;
        f0 f0Var = f0.f319900a;
        WeakReference weakReference = this.f263355h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c30 c30Var = this.f263354g;
            str = c30Var.hasFieldNumber(1) ? c30Var.f238774e : "";
            if (str != null) {
                if (!(str.length() == 0)) {
                    r3 r3VarE = h.f254567a.e(weakReference);
                    l8 l8Var = (l8) n0.c(l8.class);
                    this.f263351d = str;
                    this.f263352e = r3VarE;
                    this.f263353f = 1;
                    w3 w3Var = (w3) l8Var;
                    w3Var.getClass();
                    objC = y3.c(5000L, new v3(w3Var, str, str, null), this);
                    if (objC == aVar) {
                        return aVar;
                    }
                    r3Var = r3VarE;
                }
            }
            m2.s("MicroMsg.TingMentionTingItemRouteHandler", "listenId is empty", null);
            h.f254567a.f(weakReference, R.string.jyt);
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r3Var = (r3) this.f263352e;
        str = (String) this.f263351d;
        ResultKt.throwOnFailure(obj);
        objC = obj;
        kb0 kb0Var = (kb0) objC;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        StringBuilder sb6 = new StringBuilder("handleJumpTingItemPage, listenId ");
        sb6.append((kb0Var == null || (fzVarD2 = kb0Var.d()) == null) ? null : fzVarD2.getListenId());
        sb6.append(", title:");
        sb6.append((kb0Var == null || (fzVarD = kb0Var.d()) == null) ? null : fzVarD.getTitle());
        sb6.append(", commentId:");
        dd ddVar = this.f263356i;
        sb6.append(ddVar.field_commentId);
        sb6.append(", mentionSubtype:");
        sb6.append(ddVar.field_mentionSubtype);
        m2.j("MicroMsg.TingMentionTingItemRouteHandler", sb6.toString(), null);
        if (kb0Var == null) {
            h.f254567a.f(weakReference, R.string.lg7);
            m2.s("MicroMsg.TingMentionTingItemRouteHandler", "tingItem is null", null);
            return f0Var;
        }
        fz fzVarD3 = kb0Var.d();
        if (!o.b(fzVarD3 != null ? fzVarD3.getListenId() : null, str)) {
            h.f254567a.f(weakReference, R.string.lg7);
            StringBuilder sb7 = new StringBuilder("listenId not equal, listenId:");
            sb7.append(str);
            sb7.append(", tingItemId:");
            fz fzVarD4 = kb0Var.d();
            sb7.append(fzVarD4 != null ? fzVarD4.getListenId() : null);
            m2.s("MicroMsg.TingMentionTingItemRouteHandler", sb7.toString(), null);
            return f0Var;
        }
        e eVar = new e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
        h hVar = h.f254567a;
        int i17 = ddVar.field_mentionSubtype;
        if ((i17 > 2000 && i17 < 2999) || i17 == 1002 || i17 == 1004) {
            eVar.f421309o = String.valueOf(ddVar.field_commentId);
        }
        Context context = (Activity) weakReference.get();
        vc0 vc0Var = vc0.TingScene_FinderMsgList;
        eVar.f421297c = 1609;
        o00.e eVar2 = (o00.e) n0.c(o00.e.class);
        if (x74.l.g(kb0Var.d().f240146e)) {
            eVar2.getClass();
            zw zwVar = new zw();
            zwVar.f246789f = kb0Var.d();
            zwVar.f246792i[3] = true;
            if (context == null) {
                context = a3.f181960a;
            }
            o.d(context);
            ((g) eVar2).da(context, zwVar.toByteArray(), c1.k(new oh5.l("needLoadMore", Boolean.FALSE), new oh5.l("refCommentId", new Long(ddVar.field_commentId))));
        } else {
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            if (context == null) {
                context = a3.f181960a;
            }
            Context context2 = context;
            o.d(context2);
            h9.d(h9VarKa, context2, true, kb0Var, eVar, null, null, vc0Var, null, 176, null);
        }
        return f0Var;
    }
}
