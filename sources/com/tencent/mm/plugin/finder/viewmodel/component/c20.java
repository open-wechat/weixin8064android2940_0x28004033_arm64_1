package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class c20 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f125932d;

    /* renamed from: e */
    public final /* synthetic */ t40 f125933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c20(t40 t40Var, Continuation continuation) {
        super(2, continuation);
        this.f125933e = t40Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c20(this.f125933e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objQ0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f125932d;
        t40 t40Var = this.f125933e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int intExtra = t40Var.getIntent().getIntExtra("key_user_prepare_scene", 8);
            k12.b bVar = k12.b.f285577e;
            this.f125932d = 1;
            objQ0 = bVar.Q0(intExtra, this);
            if (objQ0 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objQ0 = ((Result) obj).getValue();
        }
        if (Result.m318isSuccessimpl(objQ0)) {
            ic2 ic2Var = (ic2) objQ0;
            FinderJumpInfo finderJumpInfo = t40.f127835p1;
            t40Var.getClass();
            ProgressBar progressBar = t40Var.f127841f;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
            progressBar.setVisibility(8);
            AppCompatActivity activity = t40Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((vi2.p4) d05.z.f207384a.a(activity).a(vi2.p4.class)).B3(0, 0, null, ic2Var);
            boolean z16 = t40Var.f127840e == null;
            t40Var.f127840e = ic2Var;
            if (z16) {
                t40Var.b4();
            }
            ((wd2.p4) t40Var.O3()).D3(t40Var.f127840e);
            AppCompatActivity activity2 = t40Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((com.tencent.mm.plugin.finder.account.component.l) ((pp2.s4) d05.z.f207384a.a(activity2).c(pp2.s4.class))).B3(ic2Var);
            AppCompatActivity activity3 = t40Var.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            ((wd2.v4) ((pp2.p7) d05.z.f207384a.a(activity3).c(pp2.p7.class))).B3(ic2Var.getInteger(26), (FinderJumpInfo) ic2Var.getCustom(32), false);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_LIVE_TOTAL_COUNT_INT, new Integer(ic2Var.getInteger(12)));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_MEMBER_TOTAL_COUNT_INT, new Integer(ic2Var.getInteger(29)));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_COURSE_TOTAL_COUNT_INT, new Integer(ic2Var.getInteger(33)));
            t40Var.a4(false);
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objQ0);
        if (thM314exceptionOrNullimpl != null) {
            FinderJumpInfo finderJumpInfo2 = t40.f127835p1;
            t40Var.getClass();
            ch0.j jVar = thM314exceptionOrNullimpl instanceof ch0.j ? (ch0.j) thM314exceptionOrNullimpl : null;
            if (jVar != null) {
                ProgressBar progressBar2 = t40Var.f127841f;
                if (progressBar2 == null) {
                    kotlin.jvm.internal.o.o("progressBar");
                    throw null;
                }
                progressBar2.setVisibility(8);
                AppCompatActivity activity4 = t40Var.getActivity();
                kotlin.jvm.internal.o.g(activity4, "activity");
                ((vi2.p4) d05.z.f207384a.a(activity4).a(vi2.p4.class)).onSceneEnd(jVar.f23797e, jVar.f23798f, jVar.f23799g, null);
                t40Var.b4();
                tw4.u7.makeText(t40Var.getActivity(), R.string.exk, 1).show();
            }
        }
        return oh5.f0.f319900a;
    }
}
