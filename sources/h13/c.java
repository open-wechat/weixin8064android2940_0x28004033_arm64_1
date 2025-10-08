package h13;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.d3;
import pb0.p3;
import qb0.f0;

/* loaded from: classes.dex */
public final class c implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ e f258051a;

    /* renamed from: b */
    public final /* synthetic */ String f258052b;

    public c(e eVar, String str) {
        this.f258051a = eVar;
        this.f258052b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        String str2;
        Intent intent;
        e eVar;
        e eVar2 = this.f258051a;
        if (!z16) {
            if (eVar2.f258056f) {
                g0 g0Var = g0.INSTANCE;
                String str3 = eVar2.f258054d;
                g0Var.c(27809, 4, str3, str3, this.f258052b, eVar2.f258055e, Long.valueOf(System.currentTimeMillis()), 12);
                return;
            } else {
                g0 g0Var2 = g0.INSTANCE;
                String str4 = eVar2.f258054d;
                g0Var2.c(27809, 4, str4, str4, this.f258052b, eVar2.f258055e, Long.valueOf(System.currentTimeMillis()), 10);
                return;
            }
        }
        ((p3) ((f0) n0.c(f0.class))).ya();
        Intent intent2 = new Intent(eVar2.getContext(), (Class<?>) LuckyMoneyNewPrepareUI.class);
        if (eVar2.f258056f) {
            g0 g0Var3 = g0.INSTANCE;
            String str5 = eVar2.f258054d;
            g0Var3.c(27809, 3, str5, str5, this.f258052b, eVar2.f258055e, Long.valueOf(System.currentTimeMillis()), 12);
            intent2.putExtra("key_way", 11);
            intent2.putExtra("key_from", 5);
            str2 = "key_from";
            intent = intent2;
            eVar = eVar2;
        } else {
            g0 g0Var4 = g0.INSTANCE;
            String str6 = eVar2.f258054d;
            str2 = "key_from";
            intent = intent2;
            eVar = eVar2;
            g0Var4.c(27809, 3, str6, str6, this.f258052b, eVar2.f258055e, Long.valueOf(System.currentTimeMillis()), 10);
            intent.putExtra("key_way", 9);
            intent.putExtra(str2, 4);
        }
        String str7 = this.f258052b;
        if (d3.E4(str7)) {
            intent.putExtra("key_chatroom_num", ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(str7));
            intent.putExtra("key_type", 1);
            intent.putExtra(str2, 1);
            intent.putExtra("key_username", str7);
            intent.putExtra("pay_channel", 14);
            intent.putExtra("key_enter_from_quick_send_packet", true);
            intent.putExtra("key_session_id", eVar.f258055e);
            intent.putExtra("key_quick_send_packet_origin_materialid", eVar.f258054d);
        } else {
            intent.putExtra("key_type", 0);
            intent.putExtra(str2, 1);
            intent.putExtra("key_username", str7);
            intent.putExtra("pay_channel", 11);
            intent.putExtra("key_enter_from_quick_send_packet", true);
            intent.putExtra("key_session_id", eVar.f258055e);
            intent.putExtra("key_quick_send_packet_origin_materialid", eVar.f258054d);
        }
        eVar.getActivity().startActivityForResult(intent, eVar.f258057g);
    }
}
