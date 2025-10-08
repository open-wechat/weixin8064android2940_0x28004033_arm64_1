package de2;

import android.content.res.Resources;
import org.json.JSONException;
import wq4.fv0;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fv0 f210405e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k4 k4Var, fv0 fv0Var) {
        super(1);
        this.f210404d = k4Var;
        this.f210405e = fv0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        fv0 it = this.f210405e;
        kotlin.jvm.internal.o.f(it, "$it");
        this.f210404d.x(zBooleanValue, it);
        return oh5.f0.f319900a;
    }
}
