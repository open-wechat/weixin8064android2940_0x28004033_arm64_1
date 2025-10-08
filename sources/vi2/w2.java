package vi2;

import android.widget.ScrollView;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f382431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f382432f;

    public w2(PostMainUIC postMainUIC, int i16, int i17) {
        this.f382430d = postMainUIC;
        this.f382431e = i16;
        this.f382432f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.f382430d.f115610g;
        if (scrollView != null) {
            scrollView.scrollBy(0, this.f382431e - this.f382432f);
        } else {
            kotlin.jvm.internal.o.o("scrollView");
            throw null;
        }
    }
}
