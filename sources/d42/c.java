package d42;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f208078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(1);
        this.f208078d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j(this.f208078d.f101243r, "updateFeedFailed", null);
        return f0.f319900a;
    }
}
