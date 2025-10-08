package md2;

import android.content.Context;
import android.content.Intent;
import h21.b5;
import h21.f5;
import java.util.LinkedList;
import wq4.gu2;
import wq4.t12;

/* loaded from: classes4.dex */
public final class k1 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a */
    public final /* synthetic */ t12 f304086a;

    /* renamed from: b */
    public final /* synthetic */ qd2.m0 f304087b;

    /* renamed from: c */
    public final /* synthetic */ Context f304088c;

    public k1(t12 t12Var, qd2.m0 m0Var, Context context) {
        this.f304086a = t12Var;
        this.f304087b = m0Var;
        this.f304088c = context;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        String string;
        String string2;
        String string3;
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        t12 t12Var = this.f304086a;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(t12Var.getString(1), true);
        String str = "";
        if (d3VarN == null || d3VarN.f61774x2 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", "weapp contact not found, mock and insert: " + t12Var.getString(1) + ' ' + b5Var.field_nickname, null);
            com.tencent.mm.storage.o3 o3VarFa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.c2(t12Var.getString(1));
            String str2 = b5Var.field_nickname;
            if (str2 == null) {
                str2 = "";
            }
            d3Var.U1(str2);
            try {
                d3Var.W1(yy0.k.b(d3Var.S0()));
                d3Var.X1(yy0.k.a(d3Var.S0()));
            } catch (UnsatisfiedLinkError unused) {
            }
            o3VarFa2.m0(d3Var);
        }
        gu2 gu2Var = (gu2) t12Var.getCustom(2);
        if (gu2Var == null || (string = gu2Var.getString(0)) == null) {
            string = "";
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", t12Var.getString(1));
        intent.putExtra("app_brand_chatting_from_scene", 4);
        intent.putExtra("key_temp_session_from", string);
        intent.putExtra("finish_direct", true);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
        if (!zA) {
            intent.putExtra("key_need_send_video", false);
        }
        intent.putExtra("enableAnimation", true);
        intent.putExtra("app_brand_chatting_from_scene_new", 6);
        f5 f5Var = new f5();
        f5Var.f258179a = string;
        f5Var.f258182d = t12Var.getString(1);
        f5Var.f258186h = 0;
        intent.putExtra("app_brand_chatting_expose_params", f5Var.a());
        qd2.m0 m0Var = this.f304087b;
        if (m0Var != null) {
            intent.putExtra("sendMessageTitle", m0Var.f335608x);
            gu2 gu2Var2 = (gu2) t12Var.getCustom(2);
            if (gu2Var2 == null || (string3 = gu2Var2.getString(1)) == null) {
                string3 = "";
            }
            intent.putExtra("sendMessagePath", string3);
            LinkedList linkedList = m0Var.f335609y;
            String str4 = linkedList != null ? (String) linkedList.getFirst() : null;
            if (str4 == null) {
                str4 = "";
            }
            intent.putExtra("sendMessageImg", str4);
            intent.putExtra("showMessageCard", true);
        }
        StringBuilder sb6 = new StringBuilder("enter wxa shop service with: ");
        sb6.append(t12Var.getString(1));
        sb6.append(' ');
        sb6.append(string);
        sb6.append(' ');
        sb6.append(m0Var != null ? m0Var.f335608x : null);
        sb6.append(' ');
        gu2 gu2Var3 = (gu2) t12Var.getCustom(2);
        if (gu2Var3 != null && (string2 = gu2Var3.getString(1)) != null) {
            str = string2;
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        oq4.l.v(this.f304088c, ".ui.chatting.AppBrandServiceChattingUI", intent, 0);
    }
}
