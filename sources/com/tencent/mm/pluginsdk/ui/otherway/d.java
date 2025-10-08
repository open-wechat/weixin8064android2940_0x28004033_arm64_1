package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import com.tencent.mm.pluginsdk.model.c2;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f180497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f180498f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(t tVar, Context context, u uVar) {
        super(0);
        this.f180496d = tVar;
        this.f180497e = context;
        this.f180498f = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f180497e;
        u uVar = this.f180498f;
        t tVar = this.f180496d;
        tVar.c(context, uVar);
        c2 c2Var = tVar.f180566b.f178987j;
        if (c2Var != null) {
            c2Var.f178967c = null;
        }
        return oh5.f0.f319900a;
    }
}
