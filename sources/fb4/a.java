package fb4;

import com.tencent.mm.plugin.vlog.model.h0;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.plugin.vlog.model.j0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f227677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f227677d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = j0.f165561a;
        i0 scene = this.f227677d.f227680b;
        h0Var.getClass();
        o.g(scene, "scene");
        String str = (String) h0.f165523b.get(scene);
        if (str == null) {
            str = "";
        }
        return new xj3.c("MusicLoading", str);
    }
}
