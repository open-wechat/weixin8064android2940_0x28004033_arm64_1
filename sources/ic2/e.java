package ic2;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import jc2.j;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f269254d;

    /* renamed from: e */
    public final /* synthetic */ h f269255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, h hVar) {
        super(0);
        this.f269254d = context;
        this.f269255e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f269254d;
        int iB = is4.a.b(context, 400);
        h hVar = this.f269255e;
        RecyclerView recyclerView = hVar.f269260m;
        if (recyclerView != null) {
            return new j(context, iB, recyclerView, hVar.f269263p, hVar.f269258h);
        }
        o.o("recyclerView");
        throw null;
    }
}
