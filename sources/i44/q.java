package i44;

import android.content.Context;

/* loaded from: classes9.dex */
public final class q extends c44.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, c44.b callback, int i16) {
        super(context, callback, i16, null, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        getContainerView().setOnClickListener(new p(callback));
    }

    @Override // c44.h
    public String e() {
        return "";
    }
}
