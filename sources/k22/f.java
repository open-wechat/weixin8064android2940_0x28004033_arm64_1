package k22;

import android.content.Context;
import android.view.View;
import java.util.Map;

/* loaded from: classes2.dex */
public final class f implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f285819a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f285820b;

    public f(View view, i iVar) {
        this.f285819a = view;
        this.f285820b = iVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        q22.e eVar = q22.e.f332550a;
        Context context = this.f285819a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return eVar.a(context, this.f285820b.f285825e);
    }
}
