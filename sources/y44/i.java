package y44;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f429755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f429755d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f429755d.getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
    }
}
