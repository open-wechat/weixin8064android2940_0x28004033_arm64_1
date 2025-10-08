package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.a30;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f122173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderConversationFragment f122174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(FinderConversationFragment finderConversationFragment, Continuation continuation) {
        super(2, continuation);
        this.f122174e = finderConversationFragment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v2(this.f122174e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        View view;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f122173d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderConversationFragment finderConversationFragment = this.f122174e;
            t32.h0 h0Var = (t32.h0) finderConversationFragment.e0();
            ht4.l0 l0VarC = h0Var.c();
            kotlin.jvm.internal.o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderConversationStorage");
            List listD1 = ((a30) l0VarC).d1(h0Var.f360439a, 0, 1, new int[]{1}, h0Var.f360441c);
            if (!listD1.isEmpty()) {
                str = ((t32.t) listD1.get(0)).f360518y1 + ':' + ((t32.t) listD1.get(0)).field_digest;
            } else {
                str = "";
            }
            long j16 = listD1.isEmpty() ^ true ? ((t32.t) listD1.get(0)).field_updateTime : 0L;
            a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
            int iR0 = a30VarJc.R0(2, (String) ((oh5.n) finderConversationFragment.f120813w).getValue());
            t32.t tVarO0 = a30VarJc.O0("findersayhisessionholder");
            if (iR0 > 0 && tVarO0.systemRowid > 0 && (!kotlin.jvm.internal.o.b(str, tVarO0.field_digest) || j16 != tVarO0.field_updateTime)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseConversationFragment", "[onResume] update digest=%s", str);
                tVarO0.field_digest = str;
                tVarO0.field_updateTime = j16;
                if (a30VarJc.update(tVarO0.systemRowid, tVarO0, false)) {
                    a30VarJc.doNotify(tVarO0.field_sessionId, 1, tVarO0);
                }
            } else if (tVarO0.systemRowid > 0 && iR0 == 0 && (view = finderConversationFragment.f193371h) != null) {
                view.postDelayed(new t2(a30VarJc, tVarO0), 1000L);
            }
            finderConversationFragment.s0();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            u2 u2Var = new u2(finderConversationFragment, null);
            this.f122173d = 1;
            if (kotlinx.coroutines.l.g(f3Var, u2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
