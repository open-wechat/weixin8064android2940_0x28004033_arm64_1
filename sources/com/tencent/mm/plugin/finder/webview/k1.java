package com.tencent.mm.plugin.finder.webview;

import android.graphics.PointF;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.dq;
import dl.eq;
import java.util.ArrayList;
import nt0.i2;
import nt0.k2;

/* loaded from: classes6.dex */
public class k1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) {
        PointF pointF;
        WebViewLongClickHelper$ScanImageData webViewLongClickHelper$ScanImageData = (WebViewLongClickHelper$ScanImageData) obj;
        m2.j("MicroMsg.WebViewLongClickHelper", "RemoteCallbackRecogQBarTask invoke:" + webViewLongClickHelper$ScanImageData.f128617d, null);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        final IListener<RecogQBarOfImageFileResultEvent> iListener = new IListener<RecogQBarOfImageFileResultEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.finder.webview.WebViewLongClickHelper$RemoteCallbackRecogQBarTask$1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                m2.j("MicroMsg.WebViewLongClickHelper", "mRecogResultListener callback:", null);
                if (recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent) {
                    try {
                        w6.h(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                        ArrayList arrayListA = i6.f181266a.a(recogQBarOfImageFileResultEvent);
                        WebViewLongClickHelper$ImageQBarData webViewLongClickHelper$ImageQBarData = new WebViewLongClickHelper$ImageQBarData(arrayListA, recogQBarOfImageFileResultEvent.f52010g.f212846a, Boolean.TRUE);
                        arrayListA.size();
                        rVar.a(webViewLongClickHelper$ImageQBarData);
                        dead();
                        n1.f128697q.dead();
                    } catch (Exception e16) {
                        m2.n("MicroMsg.WebViewLongClickHelper", e16, "", new Object[0]);
                    }
                }
                return false;
            }
        };
        n1.f128697q = new IListener<RecogQBarOfImageFileFailedEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.finder.webview.WebViewLongClickHelper$RemoteCallbackRecogQBarTask$2
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                m2.s("MicroMsg.WebViewLongClickHelper", "delete qb recog fail: %s", recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                w6.h(eqVar.f212733a);
                rVar.a(new WebViewLongClickHelper$ImageQBarData(null, eqVar.f212733a, Boolean.FALSE));
                dead();
                iListener.dead();
                return false;
            }
        };
        i2 i2VarC = k2.d().c("basescanui@datacenter", true);
        String str = webViewLongClickHelper$ScanImageData.f128617d;
        float f16 = webViewLongClickHelper$ScanImageData.f128619f;
        float f17 = webViewLongClickHelper$ScanImageData.f128620g;
        if (str == null) {
            pointF = new PointF(f16, f17);
        } else {
            int i16 = webViewLongClickHelper$ScanImageData.f128621h;
            if (i16 > 0) {
                f16 /= i16;
            }
            int i17 = webViewLongClickHelper$ScanImageData.f128622i;
            if (i17 > 0) {
                f17 /= i17;
            }
            pointF = new PointF(f16, f17);
        }
        i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointF.x));
        i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointF.y));
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        long j16 = n1.f128696p;
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212627a = j16;
        dqVar.f212628b = str;
        dqVar.f212631e = true;
        iListener.alive();
        n1.f128697q.alive();
        recogQBarOfImageFileEvent.e();
    }
}
