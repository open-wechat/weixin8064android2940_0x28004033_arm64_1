package ac4;

import com.tencent.mm.plugin.vlog.ui.preview.VLogFakeVideoView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VLogFakeVideoView f2429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(VLogFakeVideoView vLogFakeVideoView) {
        super(0);
        this.f2429d = vLogFakeVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f2429d.setAlpha(1.0f);
        return f0.f319900a;
    }
}
