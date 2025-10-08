package o72;

import ah0.v;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.autogen.events.MMFinderUIScreenShotEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import ld2.u;
import md2.k4;
import o72.a;
import o72.c;
import qb2.nc;
import tb2.e;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class c extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public IListener f317070m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(o72.c r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof o72.b
            if (r0 == 0) goto L16
            r0 = r6
            o72.b r0 = (o72.b) r0
            int r1 = r0.f317069f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f317069f = r1
            goto L1b
        L16:
            o72.b r0 = new o72.b
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f317067d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f317069f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.tencent.mm.plugin.finder.live.view.kc r5 = r5.f208501e
            if (r5 == 0) goto L58
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.h90> r6 = com.tencent.mm.plugin.finder.live.plugin.h90.class
            com.tencent.mm.plugin.finder.live.plugin.i r5 = r5.getPlugin(r6)
            com.tencent.mm.plugin.finder.live.plugin.h90 r5 = (com.tencent.mm.plugin.finder.live.plugin.h90) r5
            if (r5 == 0) goto L58
            r0.f317069f = r4
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.plugin.finder.live.plugin.y80 r2 = new com.tencent.mm.plugin.finder.live.plugin.y80
            r2.<init>(r5, r3)
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L54
            goto L6c
        L54:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            r1 = r6
            goto L59
        L58:
            r1 = r3
        L59:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "#getStreamFrame b="
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "FinderLiveScreenShotEventSubscribeController"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r3)
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o72.c.N3(o72.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        m2.j("FinderLiveScreenShotEventSubscribeController", "#onViewMount", null);
        IListener iListener = this.f317070m;
        if (iListener != null) {
            iListener.dead();
        }
        final Context context = pluginLayout.getContext();
        IListener<MMFinderUIScreenShotEvent> iListener2 = new IListener<MMFinderUIScreenShotEvent>(context) { // from class: com.tencent.mm.plugin.finder.live.controller.screenshotshare.EventSubscribeController$onViewMount$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((MMActivity) context);
                o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                this.__eventId = 1609849418;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MMFinderUIScreenShotEvent event = (MMFinderUIScreenShotEvent) iEvent;
                o.g(event, "event");
                k4 k4Var = k4.f304092a;
                c cVar = this.f105726d;
                e buContext = cVar.getStore().getLiveRoomData();
                o.g(buContext, "buContext");
                boolean zY = v.y(((v0) buContext.a(v0.class)).G1, 134217728);
                m2.j("FinderLiveUtil", "[isDisableScreenShotSwitch] isDisable = " + zY + ", flag = " + ((v0) buContext.a(v0.class)).G1, null);
                if (zY) {
                    m2.j("FinderLiveScreenShotEventSubscribeController", "#onViewMount isDisableScreenShotSwitch", null);
                } else {
                    m2.j("FinderLiveScreenShotEventSubscribeController", "#executeWork", null);
                    if (cVar.f208502f != 0) {
                        m2.j("FinderLiveScreenShotEventSubscribeController", "#executeWork state is " + cVar.f208502f + ", return", null);
                    } else {
                        ei0.v0 v0Var = nc.f334685c;
                        if (v0Var != null && v0Var.V()) {
                            m2.j("FinderLiveScreenShotEventSubscribeController", "#executeWork isInLinkMic is true, return", null);
                        } else if (((x0) cVar.business(x0.class)).P3()) {
                            u.d(cVar, null, null, new a(cVar, null), 3, null);
                        } else {
                            m2.j("FinderLiveScreenShotEventSubscribeController", "#executeWork not NormalVideoRoomLive, return", null);
                        }
                    }
                }
                return true;
            }
        };
        this.f317070m = iListener2;
        iListener2.alive();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        m2.j("FinderLiveScreenShotEventSubscribeController", "#onViewUnmount", null);
        IListener iListener = this.f317070m;
        if (iListener != null) {
            iListener.dead();
        }
        this.f317070m = null;
    }
}
