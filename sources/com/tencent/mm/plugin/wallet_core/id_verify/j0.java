package com.tencent.mm.plugin.wallet_core.id_verify;

import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import wq4.lm;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f169375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f169376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169377f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lm f169378g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(rn0.q qVar, String str, RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, lm lmVar) {
        super(1);
        this.f169375d = qVar;
        this.f169376e = str;
        this.f169377f = realnameVerifySelectGuardianUI;
        this.f169378g = lmVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Pair pairAa = ((ww.w0) rn0.d1.a()).aa(this.f169375d, "", "", this.f169376e, "", (byte[]) obj, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "sent appmsg, result: " + pairAa.first, null);
        this.f169377f.setResult(-1);
        this.f169377f.finish();
        Integer num = (Integer) pairAa.first;
        if (num != null && num.intValue() == 0) {
            return ((rd5.t0) rd5.t0.f344539d).B(new i0(this.f169378g));
        }
        x xVar = RealnameVerifySelectGuardianUI.F;
        AppCompatActivity context = this.f169377f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x.a(xVar, context);
        return oh5.f0.f319900a;
    }
}
