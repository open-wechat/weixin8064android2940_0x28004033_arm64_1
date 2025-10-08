package af1;

import com.tencent.magicbrush.MagicBrush;
import ng.w;

/* loaded from: classes8.dex */
public final class m implements w {

    /* renamed from: a */
    public final /* synthetic */ MagicBrush f2859a;

    /* renamed from: b */
    public final /* synthetic */ s f2860b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f2861c;

    public m(MagicBrush magicBrush, s sVar, di5.l lVar) {
        this.f2859a = magicBrush;
        this.f2860b = sVar;
        this.f2861c = lVar;
    }

    @Override // ng.w
    public void onPrepared() {
        this.f2859a.f30022f.j(new l(this.f2860b, this.f2861c), false);
    }
}
