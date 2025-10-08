package xq0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f426520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(Context context) {
        super(0);
        this.f426520d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f426520d;
        si3.q0 q0Var = new si3.q0(context);
        q0Var.b(is4.a.r(context, R.string.hth));
        q0Var.setCancelable(false);
        return q0Var;
    }
}
