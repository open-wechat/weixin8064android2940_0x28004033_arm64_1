package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f149220d;

    /* renamed from: e */
    public int f149221e;

    /* renamed from: f */
    public final /* synthetic */ String f149222f;

    /* renamed from: g */
    public final /* synthetic */ b0 f149223g;

    /* renamed from: h */
    public final /* synthetic */ r3 f149224h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String str, b0 b0Var, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f149222f = str;
        this.f149223g = b0Var;
        this.f149224h = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f149222f, this.f149223g, this.f149224h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        cm3.i iVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149221e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cm3.i iVarD = tl3.i0.d(this.f149222f);
            String str = this.f149222f;
            this.f149220d = iVarD;
            this.f149221e = 1;
            objB = em3.h.f222118a.b(2, 3, 0L, null, 0, 0, str, (128 & 128) != 0 ? 0 : 0, (128 & 256) != 0 ? "" : null, this);
            if (objB == aVar) {
                return aVar;
            }
            iVar = iVarD;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cm3.i iVar2 = (cm3.i) this.f149220d;
            ResultKt.throwOnFailure(obj);
            iVar = iVar2;
            objB = obj;
        }
        ch0.i iVar3 = (ch0.i) objB;
        if (iVar3 != null) {
            String str2 = this.f149222f;
            b0 b0Var = this.f149223g;
            r3 r3Var = this.f149224h;
            if (iVar3.f23794a) {
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new x(r3Var, b0Var, iVar, str2, null), 3, null);
                tl3.i0.m(str2, null, 0L, 4, null);
                wl3.j jVar = b0Var.f149030g;
                if (jVar != null) {
                    jVar.f393479i = kotlinx.coroutines.l.d(jVar.f393475e, null, null, new wl3.i(str2, jVar, null), 3, null);
                }
                tl3.i0.k(str2, null);
            } else {
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new y(r3Var, b0Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
