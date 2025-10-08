package s65;

import com.tencent.mm.view.RecyclerHorizontalViewPager;

/* loaded from: classes2.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerHorizontalViewPager f352557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352558e;

    public m3(RecyclerHorizontalViewPager recyclerHorizontalViewPager, int i16) {
        this.f352557d = recyclerHorizontalViewPager;
        this.f352558e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f352557d.f1(this.f352558e, true, true);
    }
}
