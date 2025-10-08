package de2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.a f210408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(k4 k4Var, td2.a aVar) {
        super(0);
        this.f210407d = k4Var;
        this.f210408e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f210407d;
        td2.a aVar = this.f210408e;
        return new n62.h((ViewGroup) k4.j(k4Var, R.id.euu, aVar), aVar);
    }
}
