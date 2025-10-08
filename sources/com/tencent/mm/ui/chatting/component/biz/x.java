package com.tencent.mm.ui.chatting.component.biz;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class x implements com.tencent.wechat.iam.biz.s {

    /* renamed from: a */
    public final /* synthetic */ a f187132a;

    public x(a aVar) {
        this.f187132a = aVar;
    }

    @Override // com.tencent.wechat.iam.biz.s
    public void a(com.tencent.wechat.mm.biz.b bVar) {
        if (bVar == null || x8.K0(bVar.f203050f)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", bVar.f203050f);
        intent.putExtra("Kdel_from", 0);
        intent.putExtra("preUsername", bVar.f203050f);
        intent.putExtra("preChatName", bVar.f203050f);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_IsBizAuthor", true);
        oq4.l.j(this.f187132a.f186947d.g(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
