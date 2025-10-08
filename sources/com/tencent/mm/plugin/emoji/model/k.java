package com.tencent.mm.plugin.emoji.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.e1;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f92171d;

    /* renamed from: e, reason: collision with root package name */
    public Object f92172e;

    /* renamed from: f, reason: collision with root package name */
    public int f92173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f92174g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f92174g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f92174g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f92173f;
        l lVar2 = this.f92174g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = lVar2.f92176a;
                lVar2.f92180e = e1.P(context, context.getString(R.string.f46545yv), lVar2.f92176a.getString(R.string.f46555z4), true, true, new j(lVar2));
                it = lVar2.f92177b.iterator();
                lVar = lVar2;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f92172e;
                lVar = (l) this.f92171d;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                String str = (String) it.next();
                this.f92171d = lVar;
                this.f92172e = it;
                this.f92173f = 1;
                if (lVar.a(str, this) == aVar) {
                    return aVar;
                }
            }
            r3 r3Var = lVar2.f92180e;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        } catch (Exception unused) {
            r3 r3Var2 = lVar2.f92180e;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
        }
        return oh5.f0.f319900a;
    }
}
