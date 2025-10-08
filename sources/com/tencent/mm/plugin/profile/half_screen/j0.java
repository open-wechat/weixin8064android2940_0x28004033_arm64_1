package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f144706d;

    /* renamed from: e */
    public int f144707e;

    /* renamed from: f */
    public final /* synthetic */ String f144708f;

    /* renamed from: g */
    public final /* synthetic */ String f144709g;

    /* renamed from: h */
    public final /* synthetic */ ModImageDescriptionUI f144710h;

    /* renamed from: i */
    public final /* synthetic */ c4 f144711i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String str, String str2, ModImageDescriptionUI modImageDescriptionUI, c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f144708f = str;
        this.f144709g = str2;
        this.f144710h = modImageDescriptionUI;
        this.f144711i = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f144708f, this.f144709g, this.f144710h, this.f144711i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f144707e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            h0 h0Var = new h0(this.f144708f, this.f144709g, arrayList, null);
            this.f144706d = arrayList;
            this.f144707e = 1;
            if (kotlinx.coroutines.l.g(o0Var, h0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            arrayList = (List) this.f144706d;
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        i0 i0Var = new i0(this.f144710h, arrayList, this.f144711i, null);
        this.f144706d = null;
        this.f144707e = 2;
        if (kotlinx.coroutines.l.g(f3Var, i0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
