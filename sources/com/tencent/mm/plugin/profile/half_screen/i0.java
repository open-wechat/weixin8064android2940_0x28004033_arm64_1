package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f144702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c4 f144703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ModImageDescriptionUI modImageDescriptionUI, List list, c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f144701d = modImageDescriptionUI;
        this.f144702e = list;
        this.f144703f = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f144701d, this.f144702e, this.f144703f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ModImageDescriptionUI modImageDescriptionUI = this.f144701d;
        ((ArrayList) modImageDescriptionUI.f144641t).addAll(this.f144702e);
        modImageDescriptionUI.onChange();
        this.f144703f.dismiss();
        return oh5.f0.f319900a;
    }
}
