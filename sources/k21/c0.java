package k21;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.events.CustomLoadingStateEvent;
import com.tencent.mm.autogen.events.WxAudioStateEvent;
import com.tencent.mm.plugin.appbrand.custom_loading.MagicGameLoadingImpl$mWxAudioStateEventListener$1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandCircleProgressView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c0 implements f {

    /* renamed from: a, reason: collision with root package name */
    public final MagicGameLoadingImpl$mWxAudioStateEventListener$1 f285757a;

    /* renamed from: b, reason: collision with root package name */
    public final int f285758b;

    /* renamed from: c, reason: collision with root package name */
    public String f285759c;

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f285760d;

    /* renamed from: e, reason: collision with root package name */
    public ConstraintLayout f285761e;

    /* renamed from: f, reason: collision with root package name */
    public ConstraintLayout f285762f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f285763g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f285764h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f285765i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f285766j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f285767k;

    /* renamed from: l, reason: collision with root package name */
    public RoundCornerLinearLayout f285768l;

    /* renamed from: m, reason: collision with root package name */
    public AppBrandCircleProgressView f285769m;

    /* renamed from: n, reason: collision with root package name */
    public e f285770n;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.appbrand.custom_loading.MagicGameLoadingImpl$mWxAudioStateEventListener$1, com.tencent.mm.sdk.event.IListener] */
    public c0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r16 = new IListener<WxAudioStateEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.custom_loading.MagicGameLoadingImpl$mWxAudioStateEventListener$1
            {
                this.__eventId = -1479723090;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WxAudioStateEvent event = (WxAudioStateEvent) iEvent;
                o.g(event, "event");
                event.f52339g.getClass();
                m2.j("MicroMsg.MagicGameLoadingImpl", "WxAudioStateEvent CREATE", null);
                CustomLoadingStateEvent customLoadingStateEvent = new CustomLoadingStateEvent();
                customLoadingStateEvent.f51425g.f213978a = 0;
                customLoadingStateEvent.e();
                return false;
            }
        };
        this.f285757a = r16;
        m2.j("MicroMsg.MagicGameLoadingImpl", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        CustomLoadingStateEvent customLoadingStateEvent = new CustomLoadingStateEvent();
        customLoadingStateEvent.f51425g.f213978a = 0;
        customLoadingStateEvent.e();
        r16.alive();
        this.f285758b = 11;
        this.f285759c = "MagicGameLoading";
    }
}
