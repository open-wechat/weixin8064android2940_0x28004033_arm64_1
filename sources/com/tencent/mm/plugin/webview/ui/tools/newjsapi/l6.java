package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/l6;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class l6 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean z16;
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            try {
                String string = bundle.getString("key_author_finder_name");
                if (string != null) {
                    Intent intent = new Intent();
                    intent.putExtra("key_member_inlet_source", bundle.getInt("key_member_inlet_source"));
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Sf(context, intent, string, 0, 0);
                }
                z16 = true;
            } catch (Exception e16) {
                z16 = false;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderMemberView", e16, "OpenFinderMemberView exception", new Object[0]);
            }
        } else {
            z16 = true;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
