package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class MusicMvSongControlUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final IListener f142183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvSongControlUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f142183d = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvSongControlUIC$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51857g.f213155a != 7) {
                    return false;
                }
                xa3.z.f422013f++;
                ca3.t.g().d(iv0.m.b());
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        this.f142183d.dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f142183d.alive();
    }
}
