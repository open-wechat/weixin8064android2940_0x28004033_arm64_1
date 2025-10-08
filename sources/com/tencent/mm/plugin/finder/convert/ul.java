package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ul extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(c75.s0 s0Var) {
        super(1);
        this.f99020d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c75.s0 s0Var = this.f99020d;
        if (zBooleanValue) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderSpeedControlUIC) zVar.a((AppCompatActivity) context).a(FinderSpeedControlUIC.class)).R3(s0Var, null, R.dimen.f36546dr);
        } else {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderSpeedControlUIC) zVar2.a((AppCompatActivity) context2).a(FinderSpeedControlUIC.class)).E3(s0Var);
        }
        return oh5.f0.f319900a;
    }
}
