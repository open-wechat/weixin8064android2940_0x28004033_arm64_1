package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import uw0.d1;

/* loaded from: classes6.dex */
public final class j implements d1 {

    /* renamed from: a */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77486a;

    public j(GetSubscribeMsgListExecutor getSubscribeMsgListExecutor) {
        this.f77486a = getSubscribeMsgListExecutor;
    }

    public void a(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = z16 ? a3.f181964e.getString(R.string.jnj) : a3.f181964e.getString(R.string.jnk);
        kotlin.jvm.internal.o.d(string);
        le1.j jVar = this.f77486a.f77444n;
        if (jVar != null) {
            jVar.dismiss();
        }
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77486a;
        le1.j jVar2 = new le1.j(context, false);
        jVar2.a(string);
        jVar2.setFocusable(false);
        jVar2.b(1500L);
        getSubscribeMsgListExecutor.f77444n = jVar2;
    }
}
