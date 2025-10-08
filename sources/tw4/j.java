package tw4;

import android.content.Context;
import android.view.LayoutInflater;

/* loaded from: classes8.dex */
public final class j implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public static final j f367686d = new j();

    @Override // tw4.d0
    public LayoutInflater c0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(com.tencent.mm.sdk.platformtools.a3.f181960a).cloneInContext(context);
        kotlin.jvm.internal.o.f(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }
}
