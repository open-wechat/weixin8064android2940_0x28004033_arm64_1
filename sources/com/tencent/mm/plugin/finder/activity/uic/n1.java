package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.m4;
import wq4.ab5;
import wq4.b51;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f96422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderActivityTabUIC f96423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f96424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(com.tencent.mm.modelbase.f fVar, FinderActivityTabUIC finderActivityTabUIC, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f96422d = fVar;
        this.f96423e = finderActivityTabUIC;
        this.f96424f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f96422d, this.f96423e, this.f96424f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        vr2 vr2Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.modelbase.f fVar = this.f96422d;
        int i16 = fVar.f66520a;
        kotlin.jvm.internal.c0 c0Var = this.f96424f;
        FinderActivityTabUIC finderActivityTabUIC = this.f96423e;
        if (i16 == 0 && fVar.f66521b == 0) {
            b51 b51Var = (b51) fVar.f66523d;
            if (b51Var != null && (vr2Var = (vr2) b51Var.getCustom(1)) != null) {
                finderActivityTabUIC.f11280w = vr2Var;
            }
            vr2 vr2Var2 = (vr2) finderActivityTabUIC.f11280w;
            if (vr2Var2 != null) {
                ab5 ab5Var = (ab5) ((b51) fVar.f66523d).getCustom(2);
                if (ab5Var != null) {
                    if (ab5Var.getInteger(0) > 0) {
                        vr2Var2.set(1, Long.valueOf(ab5Var.getLong(1)));
                        vr2Var2.set(0, ab5Var.getString(3));
                        vr2Var2.set(4, Integer.valueOf(ab5Var.getInteger(4)));
                        jb2 jb2Var = (jb2) vr2Var2.getCustom(19);
                        if (jb2Var != null) {
                            jb2Var.set(14, 1);
                        }
                        if (ab5Var.getLong(1) != 0) {
                            finderActivityTabUIC.getIntent().putExtra("key_activity_id", ab5Var.getLong(1));
                        } else {
                            String string = ab5Var.getString(3);
                            if (!(string == null || string.length() == 0) && ah0.v.Y(ab5Var.getString(3)) != 0) {
                                finderActivityTabUIC.getIntent().putExtra("key_activity_id", ah0.v.Y(ab5Var.getString(3)));
                            }
                        }
                        if (ab5Var.getInteger(4) != 0) {
                            finderActivityTabUIC.getIntent().putExtra("key_topic_type", ab5Var.getInteger(4));
                        }
                    }
                }
                finderActivityTabUIC.s4(vr2Var2);
                c0Var.f292771d = finderActivityTabUIC.K4(vr2Var2);
            }
        }
        if (!c0Var.f292771d) {
            finderActivityTabUIC.q4(fVar.f66521b, fVar.f66522c);
        }
        int i17 = fVar.f66521b;
        if (!finderActivityTabUIC.B) {
            finderActivityTabUIC.B = true;
            int i18 = i17 == 0 ? 200 : 400;
            com.tencent.mm.plugin.finder.assist.m0 m0Var = com.tencent.mm.plugin.finder.assist.m0.f96895b;
            Intent intent = finderActivityTabUIC.getIntent();
            m0Var.getClass();
            kotlin.jvm.internal.o.g(intent, "intent");
            String stringExtra = intent.getStringExtra("async_callback_param");
            Object objRemove = stringExtra != null ? m0Var.f96855a.remove(stringExtra) : null;
            m4 m4Var = objRemove instanceof m4 ? (m4) objRemove : null;
            if (m4Var != null) {
                m4Var.a(Integer.valueOf(i18));
            }
        }
        return oh5.f0.f319900a;
    }
}
