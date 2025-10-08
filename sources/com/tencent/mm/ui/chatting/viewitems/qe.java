package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes7.dex */
public class qe extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192164s;

    public static boolean Z(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (!com.tencent.mm.sdk.platformtools.i9.SessionPayment.k(cVar.g(), null)) {
            return true;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRemittanceFrom", "[onChattingItemClickedFrom] content == null", null);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_remittance_data_lose_switch, false)) {
                ue.a(cVar.g(), i8Var.V0());
            }
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("sender_name", i8Var.V0());
        int i16 = qVarU.H0;
        if (i16 != 1) {
            if (i16 != 11) {
                if (i16 != 21) {
                    switch (i16) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                            break;
                        case 7:
                            break;
                        default:
                            switch (i16) {
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                    break;
                                case 27:
                                    break;
                                default:
                                    String str = com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347429g1) ? qVarU.f347439j : qVarU.f347429g1;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRemittanceFrom", "Unrecognized type %d, probably version to low & check update! url:%s", Integer.valueOf(qVarU.H0), str);
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                        intent.putExtra("rawUrl", str);
                                        oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
                                        break;
                                    }
                                    break;
                            }
                    }
                    return true;
                }
            }
            intent.putExtra("is_sender", true);
            intent.putExtra("appmsg_type", qVarU.H0);
            intent.putExtra("transfer_id", qVarU.K0);
            intent.putExtra(oa.b.TRANSACTION_ID, qVarU.J0);
            intent.putExtra("effective_date", qVarU.M0);
            intent.putExtra("total_fee", qVarU.P0);
            intent.putExtra("fee_type", qVarU.Q0);
            intent.putExtra("payer_name", qVarU.N0);
            intent.putExtra("receiver_name", qVarU.O0);
            if (nt0.w1.J()) {
                oq4.l.j(cVar.g(), "wallet_payu", ".remittance.ui.PayURemittanceDetailUI", intent, null);
                return true;
            }
            oq4.l.j(cVar.g(), "remittance", ".ui.RemittanceDetailUI", intent, null);
            return true;
        }
        intent.putExtra("invalid_time", qVarU.L0);
        intent.putExtra("is_sender", false);
        intent.putExtra("appmsg_type", qVarU.H0);
        intent.putExtra("transfer_id", qVarU.K0);
        intent.putExtra(oa.b.TRANSACTION_ID, qVarU.J0);
        intent.putExtra("effective_date", qVarU.M0);
        intent.putExtra("total_fee", qVarU.P0);
        intent.putExtra("fee_type", qVarU.Q0);
        intent.putExtra("key_msg_id", i8Var.getMsgId());
        intent.putExtra("payer_name", qVarU.N0);
        intent.putExtra("receiver_name", qVarU.O0);
        boolean zJ = nt0.w1.J();
        BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
        if (zJ) {
            oq4.l.p(baseChattingUIFragment, "wallet_payu", ".remittance.ui.PayURemittanceDetailUI", intent, TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
            return true;
        }
        oq4.l.p(baseChattingUIFragment, "remittance", ".ui.RemittanceDetailUI", intent, TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44614vf);
        pe peVar = new pe();
        peVar.a(ziVar, true);
        ziVar.setTag(peVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (i8Var == null) {
            return false;
        }
        g4Var.c(iC, 100, 0, this.f192164s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return Z(cVar, i8Var);
    }

    public final void a0(pe peVar) {
        peVar.clickArea.setBackgroundResource(R.drawable.f37877k6);
        peVar.clickArea.setPadding(0, 0, 0, 0);
        if (peVar.f192064e != null) {
            if (com.tencent.mm.ui.oj.C()) {
                peVar.f192061b.setAlpha(0.3f);
                peVar.f192062c.setAlpha(0.3f);
                peVar.f192063d.setAlpha(0.3f);
                peVar.f192066g.setAlpha(0.3f);
                peVar.f192067h.setAlpha(0.3f);
            } else {
                peVar.f192061b.setAlpha(1.0f);
                peVar.f192062c.setAlpha(1.0f);
                peVar.f192063d.setAlpha(1.0f);
                peVar.f192066g.setAlpha(0.8f);
                peVar.f192067h.setAlpha(0.8f);
            }
            peVar.f192064e.setBackgroundResource(R.color.a9e);
            peVar.f192065f.setVisibility(0);
        }
    }

    public final void b0(pe peVar) {
        if (peVar.f192064e != null) {
            if (com.tencent.mm.ui.oj.C()) {
                peVar.f192061b.setAlpha(0.8f);
                peVar.f192062c.setAlpha(0.8f);
                peVar.f192063d.setAlpha(0.8f);
                peVar.f192066g.setAlpha(0.5f);
                peVar.f192067h.setAlpha(0.5f);
            } else {
                peVar.f192061b.setAlpha(1.0f);
                peVar.f192062c.setAlpha(1.0f);
                peVar.f192063d.setAlpha(1.0f);
                peVar.f192066g.setAlpha(0.8f);
                peVar.f192067h.setAlpha(0.8f);
            }
            peVar.f192064e.setBackgroundResource(R.color.a9e);
            peVar.f192065f.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return ue.b(i8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036a  */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r24, nx4.c r25, com.tencent.mm.storage.i8 r26, java.lang.String r27) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.qe.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
