package bi1;

import android.content.Context;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelViewNew;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f16264d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new FloatBallAudioPanelViewNew(context, null);
    }
}
