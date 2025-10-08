package com.tencent.mm.storage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import java.util.Map;

/* loaded from: classes7.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f183224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f183225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f183226f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(y0 y0Var, Map map, Context context) {
        super(0);
        this.f183224d = y0Var;
        this.f183225e = map;
        this.f183226f = context;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f183224d.field_talker;
        String str2 = (String) this.f183225e.get(".msg.appmsg.mmreader.notify_msg.publisher_username");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str = str2;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene", 268);
        oq4.l.j(this.f183226f, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "jump to profile", null);
        return oh5.f0.f319900a;
    }
}
