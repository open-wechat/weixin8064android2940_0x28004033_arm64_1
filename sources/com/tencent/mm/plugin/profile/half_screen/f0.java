package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f144676d;

    /* renamed from: e */
    public final /* synthetic */ List f144677e;

    /* renamed from: f */
    public final /* synthetic */ ModImageDescriptionUI f144678f;

    /* renamed from: g */
    public final /* synthetic */ List f144679g;

    /* renamed from: h */
    public final /* synthetic */ c4 f144680h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(List list, ModImageDescriptionUI modImageDescriptionUI, List list2, c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f144677e = list;
        this.f144678f = modImageDescriptionUI;
        this.f144679g = list2;
        this.f144680h = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f144677e, this.f144678f, this.f144679g, this.f144680h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List list;
        ModImageDescriptionUI modImageDescriptionUI;
        rf3.h hVarA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f144676d;
        c4 c4Var = this.f144680h;
        try {
            try {
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.f144677e.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        list = this.f144679g;
                        modImageDescriptionUI = this.f144678f;
                        if (!zHasNext) {
                            break;
                        }
                        String strAa = ((qf3.e) ((t70.e) bv4.n0.c(t70.e.class))).aa(modImageDescriptionUI.f144631n, (String) it.next());
                        if (strAa != null && (hVarA = rf3.h.f344941m.a(modImageDescriptionUI.f144631n, strAa)) != null) {
                            list.add(hVarA);
                        }
                    }
                    kotlinx.coroutines.o0 o0Var = p1.f293214a;
                    f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                    e0 e0Var = new e0(modImageDescriptionUI, list, null);
                    this.f144676d = 1;
                    if (kotlinx.coroutines.l.g(f3Var, e0Var, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ModImageDescriptionUI", "handleImagePathList error: " + e16.getMessage(), null);
            }
            return oh5.f0.f319900a;
        } finally {
            c4Var.dismiss();
        }
    }
}
