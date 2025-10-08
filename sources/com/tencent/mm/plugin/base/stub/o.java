package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f88357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendMessageToWX.Req f88358b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UIEntryStub f88359c;

    public o(UIEntryStub uIEntryStub, Bundle bundle, SendMessageToWX.Req req) {
        this.f88359c = uIEntryStub;
        this.f88357a = bundle;
        this.f88358b = req;
    }

    @Override // com.tencent.mm.plugin.base.stub.j
    public void a(boolean z16) {
        UIEntryStub uIEntryStub = this.f88359c;
        boolean zIsFinishing = uIEntryStub.isFinishing();
        if (!z16 || zIsFinishing) {
            d5.c(uIEntryStub, d5.a(uIEntryStub.getIntent().getExtras(), -3), true, false);
        } else {
            Intent intent = new Intent(uIEntryStub, (Class<?>) SendAppMessageWrapperUI.class);
            intent.putExtras(this.f88357a);
            intent.putExtra("Select_Conv_User", "weixinfile");
            intent.putExtra("SendAppMessageWrapper_Scene", this.f88358b.scene);
            UIEntryStub uIEntryStub2 = this.f88359c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(uIEntryStub2, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/UIEntryStub$2", "onCheckEnd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            uIEntryStub2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(uIEntryStub2, "com/tencent/mm/plugin/base/stub/UIEntryStub$2", "onCheckEnd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        new q3().postDelayed(new n(this), 1000L);
    }
}
