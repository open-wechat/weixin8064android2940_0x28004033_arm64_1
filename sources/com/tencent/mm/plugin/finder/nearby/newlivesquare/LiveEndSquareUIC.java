package com.tencent.mm.plugin.finder.nearby.newlivesquare;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderLiveScrollSquareStatusEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class LiveEndSquareUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final LiveEndSquareUIC$liveScrollSquareEventListener$1 f114634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEndSquareUIC$liveScrollSquareEventListener$1] */
    public LiveEndSquareUIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        final b0 b0Var = b0.f50648d;
        this.f114634d = new IListener<FinderLiveScrollSquareStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEndSquareUIC$liveScrollSquareEventListener$1
            {
                this.__eventId = -1886491044;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0107  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x010b  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r14) {
                /*
                    Method dump skipped, instructions count: 282
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEndSquareUIC$liveScrollSquareEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
    }
}
