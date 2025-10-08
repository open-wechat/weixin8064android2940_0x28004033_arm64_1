package q60;

import android.content.Context;
import kotlin.jvm.internal.o;
import o60.f0;
import ox0.e0;
import wq4.pk5;

/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: i, reason: collision with root package name */
    public final pk5 f333457i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, pk5 searchContactReq, f0 f0Var) {
        super(context, searchContactReq.f407422m, null, null, false, f0Var);
        o.g(context, "context");
        o.g(searchContactReq, "searchContactReq");
        this.f333457i = searchContactReq;
    }

    @Override // q60.d
    public e0 b() {
        return new e0(this.f333457i);
    }
}
