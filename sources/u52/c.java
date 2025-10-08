package u52;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f370070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f370071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, di5.p pVar) {
        super(0);
        this.f370070d = dVar;
        this.f370071e = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f370070d.f370095d;
        c0Var.getClass();
        di5.p onPlayEventCallback = this.f370071e;
        kotlin.jvm.internal.o.g(onPlayEventCallback, "onPlayEventCallback");
        String str = c0Var.f370077f;
        m2.j(str, c0Var + " init", null);
        c0Var.f370091t = onPlayEventCallback;
        c0Var.f370085n = true;
        FinderObject finderObject = c0Var.f370073b;
        if (finderObject != null) {
            c0Var.f370078g = o30.b(FinderItem.Companion, finderObject, 0, 2, null);
            c0Var.d();
        } else {
            m2.e(str, "finderObject is null!", null);
        }
        return f0.f319900a;
    }
}
