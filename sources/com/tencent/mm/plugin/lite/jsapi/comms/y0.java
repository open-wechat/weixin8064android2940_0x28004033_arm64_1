package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.plugin.emoji.ui.EmojiMineUI;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/y0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class y0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        ((com.tencent.mm.feature.emoji.r3) o6Var).getClass();
        Intent intent = new Intent();
        intent.putExtra("10931", 1);
        intent.setClass(contextC, EmojiMineUI.class);
        intent.putExtra("from_store", true);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        pVarGa.a(44);
        pVarGa.q("stickernavright");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/feature/emoji/EmoticonJsApiService", "openEmojiStoreManage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/feature/emoji/EmoticonJsApiService", "openEmojiStoreManage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f134947f.b();
    }
}
