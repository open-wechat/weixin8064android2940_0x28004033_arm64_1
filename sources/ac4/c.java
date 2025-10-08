package ac4;

import com.tencent.mm.plugin.vlog.ui.preview.VLogPlayView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VLogPlayView f2431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(VLogPlayView vLogPlayView) {
        super(1);
        this.f2431d = vLogPlayView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).longValue();
        m2.j("MicroMsg.VLogPlayView", "onDecodeEnd", null);
        int i16 = VLogPlayView.f165913r;
        this.f2431d.getClass();
        return f0.f319900a;
    }
}
