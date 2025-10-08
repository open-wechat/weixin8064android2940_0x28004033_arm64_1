package rc2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.ab;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f344174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, f0 f0Var) {
        super(0);
        this.f344174d = context;
        this.f344175e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ab abVar = new ab(this.f344174d);
        abVar.W = new d0(this.f344175e);
        return abVar;
    }
}
