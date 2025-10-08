package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f112871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f112872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yw f112873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw(AppCompatActivity appCompatActivity, List list, yw ywVar, Continuation continuation) {
        super(2, continuation);
        this.f112871d = appCompatActivity;
        this.f112872e = list;
        this.f112873f = ywVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pw(this.f112871d, this.f112872e, this.f112873f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        pw pwVar = (pw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pwVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.oc ocVarStartActivityForResult;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
        Intent intent = new Intent();
        intent.putExtra("KEY_ALIAS_VISITOR_NICKNAME", "");
        intent.putExtra("KEY_ALIAS_VISITOR_AVATAR", "");
        intent.putExtra("KEY_SOURCE", 1);
        ow owVar = new ow(this.f112872e, this.f112873f);
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        AppCompatActivity context = this.f112871d;
        kotlin.jvm.internal.o.g(context, "context");
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446729j).getValue());
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        if (mMFragmentActivity != null && (ocVarStartActivityForResult = mMFragmentActivity.startActivityForResult(intent)) != null) {
            ((com.tencent.mm.ui.tc) ocVarStartActivityForResult).f196675a = owVar;
        }
        return oh5.f0.f319900a;
    }
}
