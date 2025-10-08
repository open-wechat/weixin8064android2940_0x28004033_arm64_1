package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.io.IOException;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fo;
import wq4.gy4;
import wq4.y45;

/* loaded from: classes10.dex */
public class e1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168133a;

    public e1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168133a = walletLqtDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) throws Exception {
        y45 y45Var = (y45) obj;
        WalletLqtDetailUI walletLqtDetailUI = this.f168133a;
        if (y45Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "fetch detail success, account_type: %s, is_hide_close_account_btn: %s", Integer.valueOf(y45Var.C), Boolean.valueOf(y45Var.B));
            walletLqtDetailUI.f167923g = y45Var;
            if (!walletLqtDetailUI.f167951y0 && !x8.K0(y45Var.V)) {
                try {
                    JSONObject jSONObject = new JSONObject(walletLqtDetailUI.f167923g.V);
                    String strOptString = jSONObject.optString("done_button_wording");
                    int iOptInt = jSONObject.optInt("is_show_protocol", 0);
                    String strOptString2 = jSONObject.optString("left_protocol_wording");
                    String strOptString3 = jSONObject.optString("new_upload_credit_url");
                    String strOptString4 = jSONObject.optString("protocol_url");
                    String strOptString5 = jSONObject.optString("right_protocol_wording");
                    String strOptString6 = jSONObject.optString("subtitle");
                    String strOptString7 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("upload_reasons");
                    LinkedList linkedList = new LinkedList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                            linkedList.add(jSONArrayOptJSONArray.optString(i16));
                        }
                    }
                    com.tencent.mm.plugin.wallet_core.ui.x4.c(walletLqtDetailUI.getContext(), strOptString7, strOptString6, linkedList, strOptString, iOptInt, strOptString2, strOptString5, strOptString4, strOptString3);
                    walletLqtDetailUI.f167951y0 = true;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtDetailUI", e16, "", new Object[0]);
                }
            }
            walletLqtDetailUI.W6(false);
            if (y45Var.f414911q1) {
                WalletLqtDetailUI.O6(walletLqtDetailUI);
            }
            gy4 gy4Var = y45Var.f414919u1;
            if (gy4Var != null) {
                if (x8.K0(gy4Var.f400376d)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtDetailUI", "firstPurchaseDialog title is nil, ignore show", null);
                } else if (walletLqtDetailUI.G1 != null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtDetailUI", "firstPurchaseDialog has been shown", null);
                } else {
                    String className = walletLqtDetailUI.getComponentName().getClassName();
                    if (className.contains(".")) {
                        className = className.substring(className.lastIndexOf(".") + 1);
                    }
                    if (x8.m0(walletLqtDetailUI).equalsIgnoreCase(className)) {
                        fo foVar = gy4Var.f400380h;
                        if (foVar == null || x8.K0(foVar.f399233g)) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtDetailUI", "firstPurchaseDialog first_button is null", null);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 3);
                            fo foVar2 = gy4Var.f400381i;
                            if ((foVar2 == null || x8.K0(foVar2.f399233g)) ? false : true) {
                                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(walletLqtDetailUI, 1, 0);
                                walletLqtDetailUI.G1 = o3Var;
                                o3Var.m(gy4Var.f400380h.f399233g, gy4Var.f400381i.f399233g);
                                com.tencent.mm.ui.widget.dialog.o3 o3Var2 = walletLqtDetailUI.G1;
                                d1 d1Var = new d1(walletLqtDetailUI, gy4Var);
                                f1 f1Var = new f1(walletLqtDetailUI, gy4Var);
                                o3Var2.D = d1Var;
                                o3Var2.E = f1Var;
                                oj.p0(o3Var2.f198548t.getPaint());
                                oj.p0(walletLqtDetailUI.G1.f198549u.getPaint());
                            } else {
                                com.tencent.mm.ui.widget.dialog.o3 o3Var3 = new com.tencent.mm.ui.widget.dialog.o3(walletLqtDetailUI, 2, 0);
                                walletLqtDetailUI.G1 = o3Var3;
                                o3Var3.w(gy4Var.f400380h.f399233g);
                                com.tencent.mm.ui.widget.dialog.o3 o3Var4 = walletLqtDetailUI.G1;
                                o3Var4.F = new g1(walletLqtDetailUI, gy4Var);
                                oj.p0(o3Var4.f198552x.getPaint());
                            }
                            walletLqtDetailUI.G1.l(new h1(walletLqtDetailUI));
                            View viewInflate = LayoutInflater.from(walletLqtDetailUI.getContext()).inflate(R.layout.btv, (ViewGroup) null);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.ltu);
                            com.tencent.mm.wallet_core.ui.r1.d(textView);
                            textView.setText(gy4Var.f400376d);
                            ((TextView) viewInflate.findViewById(R.id.o3l)).setText(walletLqtDetailUI.getString(R.string.kor));
                            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ltt);
                            if (oj.C()) {
                                imageView.setBackgroundResource(R.drawable.c8v);
                            } else {
                                imageView.setBackgroundResource(R.drawable.c8u);
                            }
                            walletLqtDetailUI.G1.j(viewInflate);
                            walletLqtDetailUI.G1.A();
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtDetailUI", "showFirstPurchaseDialog when is not top activity, ignore show", null);
                    }
                }
            }
            gy4 gy4Var2 = y45Var.f414926x1;
            if (gy4Var2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show upgrade to fixed deposit dialog", null);
                if (x8.K0(gy4Var2.f400376d) || x8.K0(gy4Var2.f400377e) || x8.K0(gy4Var2.f400386q)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "key info is null", null);
                } else if (walletLqtDetailUI.H1 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "has shown upgrade dialog before!", null);
                } else {
                    String className2 = walletLqtDetailUI.getComponentName().getClassName();
                    if (className2.contains(".")) {
                        className2 = className2.substring(className2.lastIndexOf(".") + 1);
                    }
                    if (x8.m0(walletLqtDetailUI).equalsIgnoreCase(className2)) {
                        walletLqtDetailUI.H1 = new com.tencent.mm.ui.widget.dialog.o3(walletLqtDetailUI, 2, 3, false);
                        LinearLayout linearLayout = new LinearLayout(walletLqtDetailUI.getContext());
                        TextView textView2 = new TextView(walletLqtDetailUI.getContext());
                        textView2.setText(gy4Var2.f400376d);
                        textView2.setTextColor(walletLqtDetailUI.getResources().getColor(R.color.FG_0));
                        textView2.setTextSize(1, (is4.a.b(walletLqtDetailUI.getContext(), 17) * is4.a.q(walletLqtDetailUI.getContext())) / is4.a.g(walletLqtDetailUI.getContext()));
                        oj.o0(textView2.getPaint(), 0.8f);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.setMargins(is4.a.b(walletLqtDetailUI.getContext(), 24), is4.a.b(walletLqtDetailUI.getContext(), 40), 0, 0);
                        textView2.setLayoutParams(layoutParams);
                        linearLayout.addView(textView2);
                        walletLqtDetailUI.H1.s(linearLayout);
                        LinearLayout linearLayout2 = new LinearLayout(walletLqtDetailUI.getContext());
                        linearLayout2.setOrientation(1);
                        TextView textView3 = new TextView(walletLqtDetailUI.getContext());
                        textView3.setText(gy4Var2.f400377e);
                        textView3.setTextColor(walletLqtDetailUI.getResources().getColor(R.color.FG_0));
                        textView3.setTextSize(1, (is4.a.b(walletLqtDetailUI.getContext(), 14) * is4.a.q(walletLqtDetailUI.getContext())) / is4.a.g(walletLqtDetailUI.getContext()));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.setMargins(0, is4.a.b(walletLqtDetailUI.getContext(), 16), 0, 0);
                        textView3.setLayoutParams(layoutParams2);
                        linearLayout2.addView(textView3);
                        CdnImageView cdnImageView = new CdnImageView(walletLqtDetailUI.getContext(), null);
                        float fB = nk.b(walletLqtDetailUI.getContext()).x - (is4.a.b(walletLqtDetailUI.getContext(), 24) * 2);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams3.width = (int) fB;
                        layoutParams3.height = (int) (fB * 0.6023392f);
                        layoutParams3.setMargins(0, is4.a.b(walletLqtDetailUI.getContext(), 8), 0, 0);
                        cdnImageView.setLayoutParams(layoutParams3);
                        cdnImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        cdnImageView.setUrl(gy4Var2.f400386q);
                        linearLayout2.addView(cdnImageView);
                        t55.b.a(t55.b.f361673a, cdnImageView, is4.a.b(walletLqtDetailUI.getContext(), 8), false, false, 12, null);
                        oj.p0(walletLqtDetailUI.H1.f198552x.getPaint());
                        walletLqtDetailUI.H1.v(1);
                        com.tencent.mm.ui.widget.dialog.o3 o3Var5 = walletLqtDetailUI.H1;
                        o3Var5.F = new i1(walletLqtDetailUI);
                        o3Var5.w(gy4Var2.f400380h.f399233g);
                        walletLqtDetailUI.H1.j(linearLayout2);
                        walletLqtDetailUI.H1.A();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtDetailUI", "show upgrade dialog when is not top activity, ignore show", null);
                    }
                }
            }
            if (walletLqtDetailUI.U6()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, Long.valueOf(System.currentTimeMillis()));
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "9", Long.valueOf(System.currentTimeMillis()));
            }
            y45 y45Var2 = walletLqtDetailUI.f167923g;
            if (y45Var2 != null) {
                try {
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_LQT_DETAIL_STRING_SYNC, new String(y45Var2.toByteArray(), wm5.a.f393986a));
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtDetailUI", e17, "", new Object[0]);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "fetch detail failed", null);
        }
        Dialog dialog = walletLqtDetailUI.Z;
        if (dialog != null) {
            dialog.dismiss();
        }
        return null;
    }
}
