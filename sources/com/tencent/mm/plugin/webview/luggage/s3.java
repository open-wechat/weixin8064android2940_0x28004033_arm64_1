package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import java.io.IOException;
import wq4.jg3;

/* loaded from: classes3.dex */
public class s3 implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ LuggageWebViewLongClickHelper$QBarLogicTask f172586a;

    public s3(LuggageWebViewLongClickHelper$QBarLogicTask luggageWebViewLongClickHelper$QBarLogicTask) {
        this.f172586a = luggageWebViewLongClickHelper$QBarLogicTask;
    }

    @Override // e65.f
    public void a(Object obj) {
        jg3 jg3Var = (jg3) obj;
        Bundle bundle = new Bundle();
        LuggageWebViewLongClickHelper$QBarLogicTask luggageWebViewLongClickHelper$QBarLogicTask = this.f172586a;
        if (jg3Var == null) {
            bundle.putInt("key_resp_ret", -1);
            luggageWebViewLongClickHelper$QBarLogicTask.f172097d.a(bundle);
            return;
        }
        try {
            byte[] byteArray = jg3Var.toByteArray();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarLogicTask", "response bytes len = %d ", Integer.valueOf(byteArray.length));
            bundle.putInt("key_resp_ret", 0);
            bundle.putByteArray("key_resp_item_bytes", byteArray);
            luggageWebViewLongClickHelper$QBarLogicTask.f172097d.a(bundle);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarLogicTask", e16.getMessage(), null);
        }
    }
}
