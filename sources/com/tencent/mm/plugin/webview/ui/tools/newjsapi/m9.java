package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class m9 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176237e;

    public m9(gj4.j jVar, gj4.y2 y2Var) {
        this.f176236d = jVar;
        this.f176237e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("KEY_RESULT_CODE");
        Bundle bundle2 = (Bundle) bundle.getParcelable("KEY_RESULT_DATA");
        gj4.j jVar = this.f176236d;
        gj4.y2 y2Var = this.f176237e;
        if (i16 != -1) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail_cancel", null);
            return;
        }
        e64.w wVar = new e64.w();
        byte[] byteArray = bundle2 != null ? bundle2.getByteArray("select_status_info") : null;
        if (byteArray != null) {
            wVar.parseFrom(byteArray);
        }
        String str = wVar.f219361d;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("icon_id", str);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", linkedHashMap);
    }
}
