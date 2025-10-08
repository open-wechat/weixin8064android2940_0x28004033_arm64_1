package u74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i84.e f370809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(TingMediaBrowserService1 tingMediaBrowserService1, i84.e eVar) {
        super(0);
        this.f370808d = tingMediaBrowserService1;
        this.f370809e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        android.support.v4.media.session.y yVar = this.f370808d.f164710o;
        if (yVar != null) {
            yVar.f(this.f370809e, null);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mSession");
        throw null;
    }
}
