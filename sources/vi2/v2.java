package vi2;

import android.widget.ScrollView;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f382423e;

    public v2(PostMainUIC postMainUIC, int i16) {
        this.f382422d = postMainUIC;
        this.f382423e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.f382422d.f115610g;
        if (scrollView != null) {
            scrollView.scrollBy(0, this.f382423e);
        } else {
            kotlin.jvm.internal.o.o("scrollView");
            throw null;
        }
    }
}
