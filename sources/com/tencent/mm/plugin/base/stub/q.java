package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class q implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f88364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendMessageToWX.Req f88365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UIEntryStub f88366c;

    public q(UIEntryStub uIEntryStub, Bundle bundle, SendMessageToWX.Req req) {
        this.f88366c = uIEntryStub;
        this.f88364a = bundle;
        this.f88365b = req;
    }

    @Override // com.tencent.mm.plugin.base.stub.j
    public void a(boolean z16) {
        UIEntryStub uIEntryStub = this.f88366c;
        boolean zIsFinishing = uIEntryStub.isFinishing();
        Bundle bundle = this.f88364a;
        String string = bundle.getString("SendAppMessageWrapper_UserName", "");
        m2.j("MicroMsg.UIEntryStub", "onCheckEnd, isPass = " + z16 + ", isFinishing = " + zIsFinishing + ", username = " + string, null);
        if (!z16 || zIsFinishing || x8.K0(string)) {
            d5.c(uIEntryStub, d5.a(uIEntryStub.getIntent().getExtras(), -3), true, false);
        } else {
            Intent intent = new Intent(uIEntryStub, (Class<?>) ChattingUI.class);
            intent.putExtras(bundle);
            intent.putExtra("finish_direct", false);
            intent.putExtra("Chat_User", string);
            SendMessageToWX.Req req = this.f88365b;
            intent.putExtra("SendAppMessageWrapper_Scene", req.scene);
            if (req.message.getType() == 45) {
                intent.putExtra("Select_Send_Card", true);
            }
            UIEntryStub uIEntryStub2 = this.f88366c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(uIEntryStub2, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/UIEntryStub$3", "onCheckEnd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            uIEntryStub2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(uIEntryStub2, "com/tencent/mm/plugin/base/stub/UIEntryStub$3", "onCheckEnd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        new q3().postDelayed(new p(this), 1000L);
    }
}
