package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public class n3 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f77098d;

    public n3(w3 w3Var) {
        this.f77098d = w3Var;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        boolean z16 = obj instanceof e80.g1;
        w3 w3Var = this.f77098d;
        if (!z16) {
            w3Var.f77258d.f76817d = -2;
            w3Var.finishProcess(w3Var.f77258d);
            return;
        }
        e80.g1 g1Var = (e80.g1) obj;
        w3Var.f77265n = g1Var.f219658a;
        int i16 = g1Var.f219659b;
        if (i16 == 0) {
            w3Var.f77258d.f76817d = 0;
            w3Var.finishProcess(w3Var.f77258d);
            return;
        }
        if (i16 != -1 || g1Var.f219660c != 0) {
            w3Var.f77258d.f76817d = -2;
            w3Var.finishProcess(w3Var.f77258d);
            return;
        }
        e80.f1 f1VarA = g1Var.a();
        boolean zA = f1VarA.a();
        String str = f1VarA.f219648b;
        if (zA) {
            w3Var.Y(str, new Intent());
        } else {
            w3Var.X(str, f1VarA.f219649c);
        }
    }
}
