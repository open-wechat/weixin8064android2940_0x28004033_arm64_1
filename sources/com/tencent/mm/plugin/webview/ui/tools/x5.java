package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.PointF;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.dq;
import dl.eq;
import dl.fq;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) {
        PointF pointF;
        WebViewLongClickHelper$ScanImageData webViewLongClickHelper$ScanImageData = (WebViewLongClickHelper$ScanImageData) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "RemoteCallbackRecogQBarTask invoke:" + webViewLongClickHelper$ScanImageData.f173731d, null);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        final IListener<RecogQBarOfImageFileResultEvent> iListener = new IListener<RecogQBarOfImageFileResultEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.WebViewLongClickHelper$RemoteCallbackRecogQBarTask$1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "mRecogResultListener callback:", null);
                if (recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent) {
                    try {
                        fq fqVar = recogQBarOfImageFileResultEvent.f52010g;
                        String str = fqVar.f212846a;
                        z4.f177506s = str;
                        z4.f177505r = com.tencent.mm.vfs.w6.O(str, 0, -1);
                        com.tencent.mm.vfs.w6.h(fqVar.f212846a);
                        ArrayList arrayListA = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                        WebViewLongClickHelper$ImageQBarData webViewLongClickHelper$ImageQBarData = new WebViewLongClickHelper$ImageQBarData(arrayListA, fqVar.f212846a, Boolean.TRUE);
                        arrayListA.size();
                        rVar.a(webViewLongClickHelper$ImageQBarData);
                        dead();
                        z4.f177512y.dead();
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewLongClickHelper", e16, "", new Object[0]);
                    }
                }
                return false;
            }
        };
        z4.f177512y = new IListener<RecogQBarOfImageFileFailedEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.WebViewLongClickHelper$RemoteCallbackRecogQBarTask$2
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "delete qb recog fail: %s", recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                com.tencent.mm.vfs.w6.h(eqVar.f212733a);
                rVar.a(new WebViewLongClickHelper$ImageQBarData(null, eqVar.f212733a, Boolean.FALSE));
                dead();
                iListener.dead();
                return false;
            }
        };
        nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
        String str = webViewLongClickHelper$ScanImageData.f173731d;
        float f16 = webViewLongClickHelper$ScanImageData.f173733f;
        float f17 = webViewLongClickHelper$ScanImageData.f173734g;
        if (str == null) {
            pointF = new PointF(f16, f17);
        } else {
            int i16 = webViewLongClickHelper$ScanImageData.f173735h;
            if (i16 > 0) {
                f16 /= i16;
            }
            int i17 = webViewLongClickHelper$ScanImageData.f173736i;
            if (i17 > 0) {
                f17 /= i17;
            }
            pointF = new PointF(f16, f17);
        }
        i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointF.x));
        i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointF.y));
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        long j16 = z4.f177511x;
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212627a = j16;
        dqVar.f212628b = str;
        dqVar.f212631e = true;
        dqVar.f212632f = 2;
        iListener.alive();
        z4.f177512y.alive();
        recogQBarOfImageFileEvent.e();
    }
}
