package l84;

import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f296698e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService, q qVar) {
        super(0);
        this.f296697d = tingPlayAppMediaBrowserService;
        this.f296698e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        android.support.v4.media.session.y yVar = this.f296697d.f164733p;
        if (yVar != null) {
            yVar.f(this.f296698e, null);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mSession");
        throw null;
    }
}
