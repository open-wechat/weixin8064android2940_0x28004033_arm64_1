package y62;

import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;

/* loaded from: classes3.dex */
public final class dh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th f430462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f430463e;

    public dh(th thVar, int i16) {
        this.f430462d = thVar;
        this.f430463e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = this.f430462d.f431802x;
        if (finderLiveCustomGiftTagView != null) {
            finderLiveCustomGiftTagView.b(this.f430463e);
        }
    }
}
