package st2;

import com.tencent.mm.plugin.gallery.view.AlbumScrollBarContainer;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f358948d;

    /* renamed from: e */
    public final /* synthetic */ AlbumScrollBarContainer f358949e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, AlbumScrollBarContainer albumScrollBarContainer) {
        super(0);
        this.f358948d = zVar;
        this.f358949e = albumScrollBarContainer;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f358948d;
        m2.j(zVar.f358956m, "focus to normal fist anim end", null);
        kw4.a.c(this.f358949e, 0, zVar.f358952f, new x(zVar), 1, null);
        return f0.f319900a;
    }
}
