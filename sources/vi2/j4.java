package vi2;

import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class j4 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382288d;

    public j4(PostMainUIC postMainUIC) {
        this.f382288d = postMainUIC;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        PostMainUIC.B3(this.f382288d, 2);
    }
}
