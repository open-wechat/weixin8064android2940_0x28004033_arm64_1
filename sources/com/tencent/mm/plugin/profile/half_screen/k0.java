package com.tencent.mm.plugin.profile.half_screen;

import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f144717d;

    /* renamed from: e */
    public final /* synthetic */ Intent f144718e;

    /* renamed from: f */
    public final /* synthetic */ ModImageDescriptionUI f144719f;

    /* renamed from: g */
    public final /* synthetic */ c4 f144720g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Intent intent, ModImageDescriptionUI modImageDescriptionUI, c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f144718e = intent;
        this.f144719f = modImageDescriptionUI;
        this.f144720g = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f144718e, this.f144719f, this.f144720g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f144717d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<String> stringArrayListExtra = this.f144718e.getStringArrayListExtra("CropImage_OutputPath_List");
            if (stringArrayListExtra != null) {
                c4 c4Var = this.f144720g;
                kotlin.jvm.internal.o.d(c4Var);
                this.f144717d = 1;
                if (ModImageDescriptionUI.T6(this.f144719f, c4Var, stringArrayListExtra, this) == aVar) {
                    return aVar;
                }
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
