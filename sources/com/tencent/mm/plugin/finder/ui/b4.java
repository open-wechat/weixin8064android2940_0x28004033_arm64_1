package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.widget.EditText;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.au0;
import wq4.kv0;
import wq4.t60;

/* loaded from: classes9.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121261d;

    /* renamed from: e */
    public int f121262e;

    /* renamed from: f */
    public final /* synthetic */ FinderCreateContactUI f121263f;

    /* renamed from: g */
    public final /* synthetic */ String f121264g;

    /* renamed from: h */
    public final /* synthetic */ au0 f121265h;

    /* renamed from: i */
    public final /* synthetic */ au0 f121266i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121267m;

    /* renamed from: n */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121268n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(FinderCreateContactUI finderCreateContactUI, String str, au0 au0Var, au0 au0Var2, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, Continuation continuation) {
        super(2, continuation);
        this.f121263f = finderCreateContactUI;
        this.f121264g = str;
        this.f121265h = au0Var;
        this.f121266i = au0Var2;
        this.f121267m = f0Var;
        this.f121268n = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f121263f, this.f121264g, this.f121265h, this.f121266i, this.f121267m, this.f121268n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objY;
        uh5.a aVar;
        Continuation continuation;
        FinderCreateContactUI finderCreateContactUI;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f121262e;
        FinderCreateContactUI finderCreateContactUI2 = this.f121263f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            a3 a3Var = FinderCreateContactUI.f120842x1;
            q12.a aVar3 = new q12.a("FinderCreateUser_" + System.nanoTime());
            String str = FinderCreateContactUI.f120844z1;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            aVar3.f332204b = str;
            String str2 = finderCreateContactUI2.f120856t1 ? FinderCreateContactUI.B1 : "";
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            aVar3.f332205c = str2;
            String str3 = this.f121264g;
            aVar3.f332206d = str3 != null ? str3 : "";
            aVar3.f332207e = this.f121265h;
            aVar3.f332208f = this.f121266i;
            aVar3.f332209g = this.f121267m.f292775d;
            aVar3.f332210h = this.f121268n.f292775d;
            aVar3.f332211i = (!FinderCreateContactUI.I1 || finderCreateContactUI2.f120854s1) ? 2 : 1;
            aVar3.f332212j = finderCreateContactUI2.f120854s1 ? 1 : 0;
            t60 t60Var = new t60();
            int i17 = finderCreateContactUI2.V;
            if ((i17 > 0) == false) {
                i17 = finderCreateContactUI2.f120854s1 ? 4 : finderCreateContactUI2.f120856t1 ? 2 : 0;
            }
            t60Var.set(0, Integer.valueOf(i17));
            t60Var.set(1, finderCreateContactUI2.f120860v1);
            t60Var.set(2, finderCreateContactUI2.f120858u1);
            t60Var.set(3, Long.valueOf(finderCreateContactUI2.W));
            aVar3.f332213k = t60Var;
            this.f121262e = 1;
            objY = bVar.Y(aVar3, this);
            if (objY == aVar2) {
                return aVar2;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objY = ((Result) obj).getValue();
        }
        if (Result.m318isSuccessimpl(objY)) {
            kv0 kv0Var = (kv0) objY;
            ProgressDialog progressDialog = finderCreateContactUI2.R;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            FinderContact finderContact = kv0Var != null ? (FinderContact) kv0Var.getCustom(1) : null;
            if (finderContact != null) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.B(1585L, 1L, 1L);
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                int i18 = FinderCreateContactUI.E1;
                int i19 = FinderCreateContactUI.D1;
                int i26 = FinderCreateContactUI.C1;
                int i27 = finderCreateContactUI2.S;
                boolean z16 = FinderCreateContactUI.I1;
                String str4 = FinderCreateContactUI.J1;
                EditText editText = finderCreateContactUI2.f120855t;
                if (editText == null) {
                    kotlin.jvm.internal.o.o("nickEdt");
                    throw null;
                }
                boolean z17 = !kotlin.jvm.internal.o.b(str4, editText.getText().toString());
                fz fzVar = jz.f126821y1;
                jz jzVarF = fzVar.f(finderCreateContactUI2);
                f3Var.Na(0, 1, i18, true, i19, i26, i27, z16, z17, jzVarF != null ? jzVarF.J3() : null);
                g0Var.B(1279L, 32L, 1L);
                Intent intent = new Intent();
                if (finderCreateContactUI2.f120852r1) {
                    intent.putExtra("finder_username", finderContact.getUsername());
                    intent.putExtra("KEY_FINDER_SELF_FLAG", true);
                    aVar = aVar2;
                    finderCreateContactUI = finderCreateContactUI2;
                    fz.e(fzVar, finderCreateContactUI2, intent, 0L, null, 0, 0, false, 0, 252, null);
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(finderCreateContactUI, intent);
                } else {
                    aVar = aVar2;
                    finderCreateContactUI = finderCreateContactUI2;
                }
                intent.putExtra("KEY_FINDER_USERNAME_SELF", finderContact.getUsername());
                intent.putExtra("KEY_FINDER_NICK_NAME", finderContact.getNickname());
                intent.putExtra("KEY_FINDER_AVATAR", finderContact.getHeadUrl());
                FinderAuthInfo authInfo = finderContact.getAuthInfo();
                intent.putExtra("KEY_FINDER_AUTHOR_INFO", authInfo != null ? authInfo.toByteArray() : null);
                finderCreateContactUI.setResult(1, intent);
                finderCreateContactUI.finish();
                finderCreateContactUI.Z6(1);
                continuation = null;
            } else {
                aVar = aVar2;
                continuation = null;
                finderCreateContactUI = finderCreateContactUI2;
                finderCreateContactUI.Z6(3);
            }
            ah0.v.V(i3.f121660d);
        } else {
            aVar = aVar2;
            continuation = null;
            finderCreateContactUI = finderCreateContactUI2;
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objY);
        if (thM314exceptionOrNullimpl != null && (thM314exceptionOrNullimpl instanceof ch0.j)) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            a4 a4Var = new a4(finderCreateContactUI, thM314exceptionOrNullimpl, continuation);
            this.f121261d = objY;
            this.f121262e = 2;
            uh5.a aVar4 = aVar;
            if (kotlinx.coroutines.l.g(f3Var2, a4Var, this) == aVar4) {
                return aVar4;
            }
        }
        return oh5.f0.f319900a;
    }
}
