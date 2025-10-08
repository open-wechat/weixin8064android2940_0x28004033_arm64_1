package com.tencent.mm.plugin.rtos.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.cf;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.l8;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/rtos/model/RtosWatchGetA8KeyRedirectListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/GetA8KeyRedirectEvent;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RtosWatchGetA8KeyRedirectListener extends IListener<GetA8KeyRedirectEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final String f149251d;

    public RtosWatchGetA8KeyRedirectListener() {
        super(b0.f50648d);
        this.f149251d = "MicroMsg.Rtos.RtosWatchGetA8KeyRedirectListener";
        this.__eventId = -1894126628;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        GetA8KeyRedirectEvent event = (GetA8KeyRedirectEvent) iEvent;
        o.g(event, "event");
        String str = this.f149251d;
        m2.j(str, "callback", null);
        cf cfVar = event.f51721g;
        int i16 = cfVar.f212489a;
        String str2 = cfVar.f212490b;
        if (i16 != 54) {
            m2.s(str, "action code is no RtosWatch code. %d", Integer.valueOf(i16));
        } else if (x8.K0(str2)) {
            m2.s(str, "url is empty.", null);
        } else {
            String queryParameter = Uri.parse(str2).getQueryParameter(TPDownloadProxyEnum.USER_MAC);
            String strA = l8.f314322c.a("last_avatar_path", "");
            m2.j(str, "device mac : %s", queryParameter);
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setClass(a3.f181960a, RtosWatchLoginUI.class);
            intent.putExtra(TPDownloadProxyEnum.USER_MAC, queryParameter);
            intent.putExtra("avatar", strA);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/rtos/model/RtosWatchGetA8KeyRedirectListener", "callback", "(Lcom/tencent/mm/autogen/events/GetA8KeyRedirectEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context, "com/tencent/mm/plugin/rtos/model/RtosWatchGetA8KeyRedirectListener", "callback", "(Lcom/tencent/mm/autogen/events/GetA8KeyRedirectEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return false;
    }
}
