package com.tencent.mm.plugin.vlog.ui.preview;

import ac4.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.FakeVideoViewLayer;
import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.te0;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\b$\u0010%J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/preview/VLogFakeVideoView;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/plugin/vlog/model/m1;", "getScriptModel", "", "mute", "Loh5/f0;", "setMute", "Lcom/tencent/mm/plugin/vlog/ui/preview/VLogPlayView;", "d", "Lcom/tencent/mm/plugin/vlog/ui/preview/VLogPlayView;", "getVlogVideoView", "()Lcom/tencent/mm/plugin/vlog/ui/preview/VLogPlayView;", "setVlogVideoView", "(Lcom/tencent/mm/plugin/vlog/ui/preview/VLogPlayView;)V", "vlogVideoView", "Lcom/tencent/mm/plugin/recordvideo/ui/FakeVideoViewLayer;", "e", "Lcom/tencent/mm/plugin/recordvideo/ui/FakeVideoViewLayer;", "getFakeLayer", "()Lcom/tencent/mm/plugin/recordvideo/ui/FakeVideoViewLayer;", "setFakeLayer", "(Lcom/tencent/mm/plugin/recordvideo/ui/FakeVideoViewLayer;)V", "fakeLayer", "Landroid/widget/ProgressBar;", "f", "Landroid/widget/ProgressBar;", "getLoading", "()Landroid/widget/ProgressBar;", "setLoading", "(Landroid/widget/ProgressBar;)V", "loading", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class VLogFakeVideoView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public VLogPlayView vlogVideoView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public FakeVideoViewLayer fakeLayer;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public ProgressBar loading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VLogFakeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        m2.j("MicroMsg.Story.VLogFakeVideoView", "initView", null);
        LayoutInflater.from(getContext()).inflate(R.layout.f45581d42, this);
        View viewFindViewById = findViewById(R.id.p4h);
        o.f(viewFindViewById, "findViewById(...)");
        setVlogVideoView((VLogPlayView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.dqf);
        o.f(viewFindViewById2, "findViewById(...)");
        setFakeLayer((FakeVideoViewLayer) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.ozc);
        o.f(viewFindViewById3, "findViewById(...)");
        setLoading((ProgressBar) viewFindViewById3);
        getVlogVideoView().setPrepareCallback(new a(this));
    }

    private final m1 getScriptModel() {
        new te0();
        return null;
    }

    public final FakeVideoViewLayer getFakeLayer() {
        FakeVideoViewLayer fakeVideoViewLayer = this.fakeLayer;
        if (fakeVideoViewLayer != null) {
            return fakeVideoViewLayer;
        }
        o.o("fakeLayer");
        throw null;
    }

    public final ProgressBar getLoading() {
        ProgressBar progressBar = this.loading;
        if (progressBar != null) {
            return progressBar;
        }
        o.o("loading");
        throw null;
    }

    public final VLogPlayView getVlogVideoView() {
        VLogPlayView vLogPlayView = this.vlogVideoView;
        if (vLogPlayView != null) {
            return vLogPlayView;
        }
        o.o("vlogVideoView");
        throw null;
    }

    public final void setFakeLayer(FakeVideoViewLayer fakeVideoViewLayer) {
        o.g(fakeVideoViewLayer, "<set-?>");
        this.fakeLayer = fakeVideoViewLayer;
    }

    public final void setLoading(ProgressBar progressBar) {
        o.g(progressBar, "<set-?>");
        this.loading = progressBar;
    }

    public final void setMute(boolean z16) {
    }

    public final void setVlogVideoView(VLogPlayView vLogPlayView) {
        o.g(vLogPlayView, "<set-?>");
        this.vlogVideoView = vLogPlayView;
    }
}
