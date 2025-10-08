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
import f74.u3;
import f74.u7;
import f74.w3;
import gf5.c30;
import gf5.jx;
import gf5.vc0;
import gl.dd;
import gm2.h;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import vh5.l;
import vj.h9;
import vj.i9;
import vj.l8;
import x74.e;

/* loaded from: classes2.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public Object f263345d;

    /* renamed from: e */
    public int f263346e;

    /* renamed from: f */
    public final /* synthetic */ c30 f263347f;

    /* renamed from: g */
    public final /* synthetic */ WeakReference f263348g;

    /* renamed from: h */
    public final /* synthetic */ dd f263349h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c30 c30Var, WeakReference weakReference, dd ddVar, Continuation continuation) {
        super(2, continuation);
        this.f263347f = c30Var;
        this.f263348g = weakReference;
        this.f263349h = ddVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f263347f, this.f263348g, this.f263349h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f263346e;
        f0 f0Var = f0.f319900a;
        WeakReference weakReference = this.f263348g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c30 c30Var = this.f263347f;
            String str = c30Var.hasFieldNumber(4) ? c30Var.f238775f : "";
            if (str != null) {
                if (!(str.length() == 0)) {
                    r3 r3VarE = h.f254567a.e(weakReference);
                    l8 l8Var = (l8) n0.c(l8.class);
                    this.f263345d = r3VarE;
                    this.f263346e = 1;
                    w3 w3Var = (w3) l8Var;
                    w3Var.getClass();
                    objC = y3.c(5000L, new u3(w3Var, str, null), this);
                    if (objC == aVar) {
                        return aVar;
                    }
                    r3Var = r3VarE;
                }
            }
            m2.j("MicroMsg.TingMentionCategoryRouteHandler", "categoryId is empty", null);
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r3Var = (r3) this.f263345d;
        ResultKt.throwOnFailure(obj);
        objC = obj;
        jx jxVar = (jx) objC;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (jxVar == null) {
            h.f254567a.f(weakReference, R.string.lg7);
            return f0Var;
        }
        h hVar = h.f254567a;
        if ((jxVar.f241433n == 3) && jxVar.W) {
            hVar.f(weakReference, R.string.lg6);
            return f0Var;
        }
        int i17 = jxVar.f241433n;
        if ((i17 == 2 || i17 == 8 || i17 == 9) && jxVar.W) {
            hVar.f(weakReference, R.string.lg8);
            return f0Var;
        }
        int i18 = jxVar.f241433n;
        if ((i18 == 2 || i18 == 8 || i18 == 9) && !jxVar.K && !jxVar.f241435p) {
            hVar.f(weakReference, R.string.lg9);
            return f0Var;
        }
        e eVar = new e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
        dd mention = this.f263349h;
        o.g(mention, "mention");
        int i19 = mention.field_mentionSubtype;
        if ((i19 > 2000 && i19 < 2999) || i19 == 1002 || i19 == 1004) {
            eVar.f421309o = String.valueOf(mention.field_commentId);
        }
        vc0 vc0Var = vc0.TingScene_FinderMsgList;
        eVar.f421297c = 1609;
        Context context = (Activity) weakReference.get();
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        if (context == null) {
            context = a3.f181960a;
        }
        Context context2 = context;
        o.d(context2);
        ((u7) h9VarKa).o(context2, jxVar, vc0Var, eVar, null);
        return f0Var;
    }
}
