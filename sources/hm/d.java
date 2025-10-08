package hm;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f263239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlin.jvm.internal.h0 h0Var, Context context) {
        super(0);
        this.f263238d = h0Var;
        this.f263239e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f263239e;
        this.f263238d.f292782d = r3.g(context, context.getString(R.string.f48217gb2), true, 3, null);
        return oh5.f0.f319900a;
    }
}
