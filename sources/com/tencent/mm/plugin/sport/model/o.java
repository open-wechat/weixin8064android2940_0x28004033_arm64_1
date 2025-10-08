package com.tencent.mm.plugin.sport.model;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/sport/model/o;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-sport_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class o implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Sport.PushSportTask", "PushUpdateConfigTask execute", null);
        String string = data.getString("config");
        if (!x8.K0(string)) {
            try {
                t.f161926c = new JSONObject(string);
            } catch (Exception unused) {
                t.f161926c = null;
            }
        }
        if (n0.c(l14.r.class) != null) {
            ((l14.r) n0.c(l14.r.class)).fa().a();
        }
        callback.a(new Bundle());
    }
}
