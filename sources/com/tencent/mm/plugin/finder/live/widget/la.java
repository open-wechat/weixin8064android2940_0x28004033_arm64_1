package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.i35;
import wq4.u52;

/* loaded from: classes.dex */
public final class la extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f112416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qa f112417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(com.tencent.mm.ui.widget.dialog.o3 o3Var, qa qaVar, Continuation continuation) {
        super(2, continuation);
        this.f112416e = o3Var;
        this.f112417f = qaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new la(this.f112416e, this.f112417f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((la) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        u52 u52Var;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112415d;
        qa qaVar = this.f112417f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            ka kaVar = new ka(qaVar, null);
            this.f112415d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, kaVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        this.f112416e.z();
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        boolean z16 = false;
        Object obj2 = lVar.f319908e;
        if (zBooleanValue) {
            tw4.u7.h(qaVar.f112901a, (String) obj2);
            zd2.g0 g0Var = (zd2.g0) qaVar.f112902b.a(zd2.g0.class);
            i35 previewInfo = qaVar.a();
            kotlin.jvm.internal.o.g(previewInfo, "previewInfo");
            if (previewInfo.getInteger(0) == 1) {
                u52 u52Var2 = g0Var.f443784m;
                if (u52Var2 != null) {
                    u52Var2.set(1, Integer.valueOf(previewInfo.getInteger(1)));
                }
            } else if (previewInfo.getInteger(0) == 2) {
                int integer = previewInfo.getInteger(2);
                int iA3 = g0Var.A3(2);
                if (1 <= iA3 && iA3 < integer) {
                    z16 = true;
                }
                if (z16 && (u52Var = g0Var.f443784m) != null) {
                    u52Var.set(3, Integer.valueOf(u52Var.getInteger(3) + (integer - iA3)));
                }
            }
            StringBuilder sb6 = new StringBuilder("updateTrialInfoForModify to:");
            u52 u52Var3 = g0Var.f443784m;
            if (u52Var3 == null) {
                str = "FinderLiveUrlOption:NULL!";
            } else {
                str = "FinderLiveUrlOption:[" + u52Var3.getInteger(1) + ',' + u52Var3.getInteger(3) + ']';
            }
            sb6.append(str);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", sb6.toString(), null);
        } else {
            Context context = qaVar.f112901a;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0);
            o3Var.w(context.getResources().getString(R.string.f46425vi));
            o3Var.F = new ia(o3Var);
            o3Var.v(1);
            o3Var.i(R.layout.f44972aq4);
            ((TextView) o3Var.f198538g.findViewById(R.id.o3b)).setText((String) obj2);
            o3Var.A();
        }
        return oh5.f0.f319900a;
    }
}
