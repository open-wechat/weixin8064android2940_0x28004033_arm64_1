package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.dq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
class LuggageMenuListHelper$QBarLogicTask implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ipcinvoker.r f172092d;

    /* renamed from: e, reason: collision with root package name */
    public Map f172093e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f172094f = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.webview.luggage.LuggageMenuListHelper$QBarLogicTask.1
        {
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            if (!(recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent)) {
                return false;
            }
            LuggageMenuListHelper$QBarLogicTask luggageMenuListHelper$QBarLogicTask = LuggageMenuListHelper$QBarLogicTask.this;
            Map map = luggageMenuListHelper$QBarLogicTask.f172093e;
            if (map != null) {
                recogQBarOfImageFileResultEvent.f52010g.getClass();
                if (!((HashMap) map).containsKey(0L)) {
                    return false;
                }
            }
            Map map2 = luggageMenuListHelper$QBarLogicTask.f172093e;
            if (map2 != null) {
                recogQBarOfImageFileResultEvent.f52010g.getClass();
                ((HashMap) map2).remove(0L);
            }
            i6 i6Var = i6.f181266a;
            String strD = i6Var.d(recogQBarOfImageFileResultEvent);
            int iB = i6Var.b(recogQBarOfImageFileResultEvent);
            int iC = i6Var.c(recogQBarOfImageFileResultEvent);
            Bundle bundle = new Bundle();
            bundle.putString("file_path", recogQBarOfImageFileResultEvent.f52010g.f212846a);
            bundle.putString("result", strD);
            bundle.putInt("code_type", iB);
            bundle.putInt("code_version", iC);
            luggageMenuListHelper$QBarLogicTask.f172092d.a(bundle);
            return false;
        }
    };

    private LuggageMenuListHelper$QBarLogicTask() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        this.f172092d = rVar;
        int i16 = bundle.getInt("type");
        String string = bundle.getString("img_path");
        if (i16 == 1) {
            if (this.f172093e == null) {
                this.f172093e = new HashMap();
                this.f172094f.alive();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212627a = jCurrentTimeMillis;
            dqVar.f212628b = string;
            recogQBarOfImageFileEvent.e();
            ((HashMap) this.f172093e).put(Long.valueOf(jCurrentTimeMillis), string);
            return;
        }
        if (i16 != 2) {
            return;
        }
        Map map = this.f172093e;
        if (map == null || !((HashMap) map).containsValue(string)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarLogicTask", "%s is not recognizing", string);
            return;
        }
        Iterator it = ((HashMap) this.f172093e).keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            if (((String) ((HashMap) this.f172093e).get(Long.valueOf(jLongValue))).equals(string)) {
                CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
                cancelRecogImageFileEvent.f51373g.f213968a = jLongValue;
                cancelRecogImageFileEvent.e();
                ((HashMap) this.f172093e).remove(Long.valueOf(jLongValue));
            }
        }
    }
}
