package w94;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.event.TopStoryLauncherStartEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import f60.v;
import f60.y;
import kotlin.jvm.internal.o;
import o94.u;
import wb3.l0;

/* loaded from: classes9.dex */
public final class a extends ob3.a {

    /* renamed from: d */
    public boolean f389978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f389978d = true;
    }

    public final void I3() {
        ft4.f fVarDa;
        if (this.f389978d) {
            return;
        }
        ((v) n0.c(v.class)).getClass();
        if (((wb3.v) ((v) n0.c(v.class))).aa()) {
            int i16 = y.E0;
            y yVarGa = ((wb3.v) ((v) n0.c(v.class))).ga();
            if (yVarGa != null && (fVarDa = ((l0) yVarGa).da()) != null) {
                fVarDa.v(new g60.d());
            }
        }
        this.f389978d = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (!u.q()) {
            this.f389978d = false;
        } else {
            final AppCompatActivity activity = getActivity();
            new IListener<TopStoryLauncherStartEvent>(activity) { // from class: com.tencent.mm.plugin.topstory.ui.uic.TopStoryClearRedDotUIC$onCreate$1
                {
                    this.__eventId = 1309741231;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    TopStoryLauncherStartEvent event = (TopStoryLauncherStartEvent) iEvent;
                    o.g(event, "event");
                    this.f165140d.I3();
                    return false;
                }
            }.alive();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        I3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (u.q()) {
            this.f389978d = false;
        }
    }
}
