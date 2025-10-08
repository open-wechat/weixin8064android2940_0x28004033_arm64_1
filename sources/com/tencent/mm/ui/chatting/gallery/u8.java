package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hf4;

/* loaded from: classes3.dex */
public final class u8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f189393d;

    /* renamed from: e, reason: collision with root package name */
    public int f189394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w9 f189396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ga f189397h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(com.tencent.mm.storage.i8 i8Var, w9 w9Var, ga gaVar, Continuation continuation) {
        super(2, continuation);
        this.f189395f = i8Var;
        this.f189396g = w9Var;
        this.f189397h = gaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u8(this.f189395f, this.f189396g, this.f189397h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ImageView imageView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f189394e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ga gaVar = this.f189397h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.storage.i8 i8Var = this.f189395f;
            m0.t(i8Var);
            boolean zCa = ((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ca(i8Var.G, null);
            w9 w9Var = this.f189396g;
            if (zCa) {
                w9Var.w(gaVar, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mdr));
                return f0Var;
            }
            if (p53.r1.a(i8Var)) {
                w9Var.w(gaVar, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f46860n72));
                return f0Var;
            }
            w9Var.u(gaVar);
            if (i8Var.P2()) {
                rn0.g1 g1VarR = m0.r(i8Var);
                if (g1VarR == null) {
                    return f0Var;
                }
                String strB = au.a.b(g1VarR.f399818h);
                vu0.a aVarB = vu0.a.b();
                String str = g1VarR.f399818h;
                gaVar.d();
                ImageView imageView2 = gaVar.f188964n;
                wu0.f fVar = new wu0.f();
                fVar.f417285f = strB;
                fVar.f417281b = true;
                aVarB.h(str, imageView2, fVar.a());
                ra raVar = ra.f189311a;
                String strC = g1VarR.c(i8Var.I0());
                kotlin.jvm.internal.o.f(strC, "getPlayKey(...)");
                hf4 hf4VarB = raVar.b(strC);
                if (hf4VarB.f400763e == 1) {
                    w9Var.w(gaVar, hf4VarB.f400764f);
                } else {
                    w9Var.u(gaVar);
                }
                return f0Var;
            }
            gaVar.d();
            ImageView imageView3 = gaVar.f188964n;
            int width = imageView3.getWidth();
            int height = imageView3.getHeight();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            t8 t8Var = new t8(this.f189397h, this.f189395f, width, height, null);
            this.f189393d = imageView3;
            this.f189394e = 1;
            Object objG = kotlinx.coroutines.l.g(o0Var, t8Var, this);
            if (objG == aVar) {
                return aVar;
            }
            imageView = imageView3;
            obj = objG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            imageView = (ImageView) this.f189393d;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        imageView.setImageBitmap(bitmap);
        gaVar.d();
        gaVar.f188966p.setThumb(bitmap);
        return f0Var;
    }
}
