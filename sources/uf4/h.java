package uf4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedHashMap;
import java.util.Map;
import sn0.g0;

/* loaded from: classes10.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final synchronized p a(String talker) {
        Object obj;
        kotlin.jvm.internal.o.g(talker, "talker");
        Map map = p.f372673g;
        if (!map.containsKey(talker)) {
            map.put(talker, new p(talker, null));
        }
        obj = ((LinkedHashMap) map).get(talker);
        kotlin.jvm.internal.o.d(obj);
        return (p) obj;
    }

    public final void b(Context context, String talker, u itemData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(itemData, "itemData");
        long j16 = itemData.f372703f;
        if (j16 <= 0) {
            return;
        }
        i8 i8VarN = g0.U0.n(talker, j16);
        if (i8VarN == null) {
            m2.e("MicroMsg.WalletLedgerDataCenter", "get msgInfo is null", null);
            return;
        }
        String strJ = i8VarN.j();
        rn0.q qVarU = rn0.q.u(strJ);
        if (strJ == null || qVarU == null) {
            m2.e("MicroMsg.WalletLedgerDataCenter", "xml or content is null!", null);
            return;
        }
        int i16 = itemData.f372702e;
        if (i16 == 301) {
            Intent intent = new Intent();
            intent.putExtra("sender_name", i8VarN.V0());
            intent.putExtra("appmsg_type", qVarU.H0);
            intent.putExtra("transfer_id", qVarU.K0);
            intent.putExtra(oa.b.TRANSACTION_ID, qVarU.J0);
            intent.putExtra("effective_date", qVarU.M0);
            intent.putExtra("total_fee", qVarU.P0);
            intent.putExtra("fee_type", qVarU.Q0);
            intent.putExtra("payer_name", qVarU.N0);
            intent.putExtra("receiver_name", qVarU.O0);
            oq4.l.j(context, "remittance", ".ui.RemittanceSwipeDetailUI", intent, null);
            return;
        }
        if (i16 != 201) {
            if (i16 == 101) {
                Intent intent2 = new Intent();
                intent2.putExtra("bill_no", qVarU.f347497x1);
                intent2.putExtra("launcher_user_name", qVarU.H);
                intent2.putExtra("enter_scene", 1);
                intent2.putExtra("chatroom", talker);
                oq4.l.j(context, "aa", ".ui.PaylistAAUI", intent2, null);
                return;
            }
            return;
        }
        Intent intent3 = new Intent();
        intent3.putExtra("key_swipe", 1);
        intent3.putExtra("key_anim_slide", true);
        intent3.putExtra("key_way", 0);
        intent3.putExtra("key_native_url", qVarU.f347465p1);
        intent3.putExtra("key_username", talker);
        intent3.putExtra("key_from_username", zu4.o.c(i8VarN));
        String c2cSceneId = qVarU.f347461o1;
        kotlin.jvm.internal.o.f(c2cSceneId, "c2cSceneId");
        intent3.putExtra("scene_id", Integer.parseInt(c2cSceneId));
        intent3.putExtra("key_invalidtime", qVarU.L0);
        rn0.c cVar = (rn0.c) qVarU.x(rn0.c.class);
        rn0.j jVar = (rn0.j) qVarU.x(rn0.j.class);
        intent3.putExtra("key_exclusive_username", cVar.f347228n);
        intent3.putExtra("key_cropname", cVar.f347218d);
        intent3.putExtra("key_receive_envelope_url", cVar.f347223i);
        intent3.putExtra("key_receive_envelope_md5", cVar.f347224j);
        intent3.putExtra("key_receive_envelope_dynamic_url", cVar.f347240z);
        intent3.putExtra("key_receive_envelope_dynamic_md5", cVar.A);
        intent3.putExtra("key_receive_envelope_dynamic_type", cVar.B);
        intent3.putExtra("key_receive_envelope_widget_url", cVar.f347229o);
        intent3.putExtra("key_receive_envelope_widget_md5", cVar.f347230p);
        intent3.putExtra("key_receive_envelope_widget_status_flag", cVar.f347235u);
        intent3.putExtra("key_receive_envelope_fission_info", cVar.f347236v);
        intent3.putExtra("key_packet_create_time", (int) i8VarN.getCreateTime());
        intent3.putExtra("key_packet_source", jVar.f347321l);
        intent3.putExtra("key_detail_envelope_url", cVar.f347225k);
        intent3.putExtra("key_detail_envelope_md5", cVar.f347226l);
        intent3.putExtra("key_detail_envelope_dynamic_url", cVar.C);
        intent3.putExtra("key_detail_envelope_dynamic_md5", cVar.D);
        intent3.putExtra("key_about_url", jVar.f347319j);
        intent3.putExtra("key_packet_id", jVar.f347320k);
        intent3.putExtra("key_has_story", jVar.f347324o);
        intent3.putExtra("key_material_flag", jVar.f347325p);
        intent3.putExtra("key_msgid", i8VarN.getMsgId());
        intent3.putExtra("key_lucky_money_can_received", true);
        if (!x8.K0(qVarU.f347465p1)) {
            try {
                intent3.putExtra("key_sendid", Uri.parse(qVarU.f347465p1).getQueryParameter("sendid"));
            } catch (Exception unused) {
            }
        }
        oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent3, null);
    }

    public final int c(int i16) {
        return i16 != 101 ? i16 != 201 ? i16 != 301 ? R.string.lhc : R.string.i1h : R.string.lf_ : R.string.gat;
    }
}
