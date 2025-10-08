package l84;

import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService) {
        super(0);
        this.f296694d = tingPlayAppMediaBrowserService;
    }

    @Override // di5.a
    public Object invoke() {
        return new d(this.f296694d);
    }
}
