package t42;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import xm2.ja;

/* loaded from: classes2.dex */
public final class t0 implements ja {

    /* renamed from: a */
    public final /* synthetic */ f1 f361240a;

    /* renamed from: b */
    public final /* synthetic */ sf2.b f361241b;

    public t0(f1 f1Var, sf2.b bVar) {
        this.f361240a = f1Var;
        this.f361241b = bVar;
    }

    @Override // xm2.ja
    public void a() {
        sf2.b bVar;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f361240a.f360900w;
        long currentPlayMs = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getCurrentPlayMs() : 0L;
        if (currentPlayMs <= 0 || (bVar = this.f361241b) == null) {
            return;
        }
        bVar.f355266d = Long.valueOf(currentPlayMs);
    }
}
