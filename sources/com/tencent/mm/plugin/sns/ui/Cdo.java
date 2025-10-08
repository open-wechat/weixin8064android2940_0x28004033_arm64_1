package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import wq4.mv5;
import wq4.tv5;

/* renamed from: com.tencent.mm.plugin.sns.ui.do, reason: invalid class name */
/* loaded from: classes4.dex */
public class Cdo implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSingleTextViewUI f158418d;

    public Cdo(SnsSingleTextViewUI snsSingleTextViewUI) {
        this.f158418d = snsSingleTextViewUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
        int itemId = menuItem.getItemId();
        SnsSingleTextViewUI snsSingleTextViewUI = this.f158418d;
        if (itemId == 0) {
            if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                if (com.tencent.mm.sdk.platformtools.b0.f(SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText())) {
                    tw4.e1.S(snsSingleTextViewUI.getContext(), snsSingleTextViewUI.getContext().getString(R.string.f46332st));
                    if (SnsSingleTextViewUI.L6(snsSingleTextViewUI) != null) {
                        yo3.a.INSTANCE.C8(2, com.tencent.mm.sdk.platformtools.x8.q0(SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_snsId), com.tencent.mm.sdk.platformtools.x8.n0(SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText().toString()));
                    }
                } else {
                    tw4.e1.S(snsSingleTextViewUI.getContext(), snsSingleTextViewUI.getContext().getString(R.string.f46331ss));
                }
            }
            SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
            return;
        }
        if (itemId == 1) {
            if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                dy3.a.f(doFavoriteEvent, SnsSingleTextViewUI.P6(snsSingleTextViewUI), SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText());
                dl.d4 d4Var = doFavoriteEvent.f51437g;
                d4Var.f212565i = snsSingleTextViewUI;
                d4Var.f212569m = 18;
                doFavoriteEvent.e();
            }
            SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
            return;
        }
        int i18 = 6;
        if (itemId == 6) {
            if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                Intent intent = new Intent();
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSingleTextViewUI.P6(snsSingleTextViewUI));
                intent.putExtra("k_username", snsInfoJ1 != null ? snsInfoJ1.field_userName : "");
                intent.putExtra("k_expose_msg_id", snsInfoJ1 == null ? 0 : snsInfoJ1.getSnsId());
                intent.putExtra("showShare", false);
                intent.putExtra("rawUrl", String.format(com.tencent.mm.ui.p2.f196340a, 33));
                oq4.l.j(snsSingleTextViewUI, "webview", ".ui.tools.WebViewUI", intent, null);
            }
            SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
            return;
        }
        if (itemId == 12) {
            if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null && !com.tencent.mm.sdk.platformtools.x8.K0(SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText().toString())) {
                String string = SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText().toString();
                ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                String strK = es2.n.k(77);
                mh4.d2 d2Var = new mh4.d2();
                d2Var.f305079e = strK;
                d2Var.f305075a = snsSingleTextViewUI.getContext();
                d2Var.f305078d = string;
                d2Var.f305076b = 77;
                d2Var.f305080f = true;
                d2Var.f305082h = true;
                d2Var.f305083i = false;
                d2Var.f305095u = true;
                d2Var.f305089o = is4.a.d(snsSingleTextViewUI.getContext(), R.color.aaw);
                d2Var.f305090p = false;
                ((HashMap) d2Var.f305081g).put("chatSearch", "1");
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
                long j16 = SnsSingleTextViewUI.L6(snsSingleTextViewUI) != null ? SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_snsId : 0L;
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                int i19 = snsSingleTextViewUI.f157621o;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                if (i19 == 2) {
                    i18 = 7;
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                    int i26 = snsSingleTextViewUI.f157621o;
                    SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                    if (i26 != 1) {
                        i17 = 0;
                    }
                    tb0.z0 z0Var = (tb0.z0) bv4.n0.c(tb0.z0.class);
                    String strT0 = pw3.x0.t0(j16);
                    long length = string.length();
                    ((sb0.w2) z0Var).getClass();
                    mh4.e3.d(2, strK, 77, 0, "", "", strT0, "", 3, "", 0L, length, i17, "", "", -1, 0);
                }
                i17 = i18;
                tb0.z0 z0Var2 = (tb0.z0) bv4.n0.c(tb0.z0.class);
                String strT02 = pw3.x0.t0(j16);
                long length2 = string.length();
                ((sb0.w2) z0Var2).getClass();
                mh4.e3.d(2, strK, 77, 0, "", "", strT02, "", 3, "", 0L, length2, i17, "", "", -1, 0);
            }
            SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
            return;
        }
        if (itemId == 37) {
            if (SnsSingleTextViewUI.Q6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.L6(snsSingleTextViewUI) != null) {
                tv5 tv5VarF = com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.f(SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_snsId, SnsSingleTextViewUI.Q6(snsSingleTextViewUI));
                if (tv5VarF == null || tv5VarF.f411099d == null || tv5VarF.f411100e == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSingleTextViewUI", "add emoticon info md5 is null", null);
                    SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                    return;
                }
                final IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.f4) ((com.tencent.mm.feature.emoji.api.t6) bv4.n0.c(com.tencent.mm.feature.emoji.api.t6.class))).aa(((com.tencent.mm.feature.emoji.f4) ((com.tencent.mm.feature.emoji.api.t6) bv4.n0.c(com.tencent.mm.feature.emoji.api.t6.class))).da(tv5VarF.f411099d, tv5VarF.f411100e.f405660f));
                com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.h(iEmojiInfoAa, 1, pw3.x0.t0(SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_snsId), SnsSingleTextViewUI.Q6(snsSingleTextViewUI).f405210m + "");
                final int i27 = 1000078;
                ((com.tencent.mm.feature.emoji.f4) ((com.tencent.mm.feature.emoji.api.t6) bv4.n0.c(com.tencent.mm.feature.emoji.api.t6.class))).ga(iEmojiInfoAa, new di5.l(iEmojiInfoAa, i27) { // from class: com.tencent.mm.plugin.sns.ui.do$$a

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ IEmojiInfo f158420e;

                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        Cdo cdo = this.f158419d;
                        cdo.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$onMMMenuItemSelected$0", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSingleTextViewUI", "CONTEXT_MENU_ID_COPY_COMMENT >> loadEmoticonFileFromIEmojiInfo: %b", (Boolean) obj);
                        ((com.tencent.mm.feature.emoji.s0) ((com.tencent.mm.feature.emoji.api.y5) bv4.n0.c(com.tencent.mm.feature.emoji.api.y5.class))).aa(cdo.f158418d.getContext(), this.f158420e, 1000078, null);
                        SnsMethodCalculate.markEndTimeMs("lambda$onMMMenuItemSelected$0", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                        return null;
                    }
                });
            }
            SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
            return;
        }
        com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.ContextTranslate;
        switch (itemId) {
            case 14:
                if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                    if (!i9Var.k(SnsSingleTextViewUI.O6(snsSingleTextViewUI).getContext(), null)) {
                        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                        break;
                    } else {
                        com.tencent.mm.plugin.sns.model.s6.m(com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSingleTextViewUI.P6(snsSingleTextViewUI)));
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                break;
            case 15:
                if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                    if (!i9Var.k(SnsSingleTextViewUI.O6(snsSingleTextViewUI).getContext(), null)) {
                        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                        break;
                    } else {
                        com.tencent.mm.plugin.sns.model.s6.l(new u1(null, SnsSingleTextViewUI.L6(snsSingleTextViewUI).getSnsId(), SnsSingleTextViewUI.Q6(snsSingleTextViewUI), null, SnsSingleTextViewUI.Q6(snsSingleTextViewUI).f405208h, null, 1, SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_userName, SnsSingleTextViewUI.L6(snsSingleTextViewUI).getTimeLine() != null ? SnsSingleTextViewUI.L6(snsSingleTextViewUI).getTimeLine().Id : null));
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                break;
            case 16:
                if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                    com.tencent.mm.plugin.sns.model.s6.n(com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSingleTextViewUI.P6(snsSingleTextViewUI)));
                }
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                break;
            case 17:
                if (SnsSingleTextViewUI.O6(snsSingleTextViewUI) != null && SnsSingleTextViewUI.O6(snsSingleTextViewUI).getText() != null) {
                    String snsId = SnsSingleTextViewUI.L6(snsSingleTextViewUI).getSnsId();
                    mv5 mv5VarQ6 = SnsSingleTextViewUI.Q6(snsSingleTextViewUI);
                    String str = SnsSingleTextViewUI.Q6(snsSingleTextViewUI).f405208h;
                    String str2 = SnsSingleTextViewUI.L6(snsSingleTextViewUI).field_userName;
                    if (SnsSingleTextViewUI.L6(snsSingleTextViewUI).getTimeLine() != null) {
                        String str3 = SnsSingleTextViewUI.L6(snsSingleTextViewUI).getTimeLine().Id;
                    }
                    SnsMethodCalculate.markStartTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                    StringBuilder sb6 = new StringBuilder();
                    int i28 = mv5VarQ6.f405210m;
                    sb6.append(i28 != 0 ? i28 : mv5VarQ6.f405215r);
                    sb6.append("");
                    String strE = com.tencent.mm.plugin.sns.model.s6.e(snsId, sb6.toString());
                    com.tencent.mm.plugin.sns.model.s6.p(com.tencent.mm.plugin.sns.model.s6.f(strE));
                    SnsUnTranslateEvent snsUnTranslateEvent = new SnsUnTranslateEvent();
                    dl.dx dxVar = snsUnTranslateEvent.f52189g;
                    dxVar.f212660a = 2;
                    dxVar.f212661b = strE;
                    snsUnTranslateEvent.e();
                    SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                }
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                break;
            default:
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$5");
                break;
        }
    }
}
