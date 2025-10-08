package lc4;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveEditorVideoCompositionPluginLayout f297470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ImproveEditorVideoCompositionPluginLayout improveEditorVideoCompositionPluginLayout) {
        super(0);
        this.f297470d = improveEditorVideoCompositionPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f297470d.findViewById(R.id.d8n);
    }
}
