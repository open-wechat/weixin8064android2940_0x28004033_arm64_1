package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import tw4.e1;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletSendC2CMsgUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Map f171084e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f171085f;

    public final boolean L6(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String strDecode;
        String strDecode2;
        String strDecode3;
        if (this.f171085f == 1) {
            String stringExtra = getIntent().getStringExtra("key_receiver");
            String stringExtra2 = getIntent().getStringExtra("key_sender_des");
            String stringExtra3 = getIntent().getStringExtra("key_receiver_des");
            String strEncode = URLEncoder.encode(getIntent().getStringExtra("key_url"));
            String stringExtra4 = getIntent().getStringExtra("key_templateid");
            String stringExtra5 = getIntent().getStringExtra("key_sceneid");
            strDecode2 = getIntent().getStringExtra("key_receivertitle");
            strDecode3 = getIntent().getStringExtra("key_sendertitle");
            str2 = stringExtra;
            str6 = stringExtra2;
            str7 = stringExtra3;
            str8 = strEncode;
            str5 = stringExtra4;
            strDecode = stringExtra5;
        } else {
            Map mapM6 = M6();
            if (mapM6 == null || x8.K0(str)) {
                str2 = str;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
                str7 = null;
                str8 = null;
                strDecode = null;
                if (x8.K0(str8) && !x8.K0(str5)) {
                    doSceneProgress(new eg4.l(str2, str3, str4, str5, str6, str7, str8, strDecode));
                    return true;
                }
                m2.s("MicroMsg.WalletSendC2CMsgUI", "url = " + x8.K0(str8) + "templateId=" + x8.K0(str5), null);
                return false;
            }
            String str9 = (String) mapM6.get("receivertitle");
            if (str9 == null) {
                str9 = "";
            }
            strDecode2 = URLDecoder.decode(str9);
            String str10 = (String) mapM6.get("sendertitle");
            if (str10 == null) {
                str10 = "";
            }
            strDecode3 = URLDecoder.decode(str10);
            String str11 = (String) mapM6.get("senderdes");
            if (str11 == null) {
                str11 = "";
            }
            String strDecode4 = URLDecoder.decode(str11);
            String str12 = (String) mapM6.get("receiverdes");
            if (str12 == null) {
                str12 = "";
            }
            String strDecode5 = URLDecoder.decode(str12);
            String str13 = (String) mapM6.get("url");
            if (str13 == null) {
                str13 = "";
            }
            String str14 = (String) mapM6.get("templateid");
            if (str14 == null) {
                str14 = "";
            }
            String strDecode6 = URLDecoder.decode(str14);
            String str15 = (String) mapM6.get("senceid");
            str2 = str;
            strDecode = URLDecoder.decode(str15 != null ? str15 : "");
            str6 = strDecode4;
            str7 = strDecode5;
            str8 = str13;
            str5 = strDecode6;
        }
        str3 = strDecode2;
        str4 = strDecode3;
        if (x8.K0(str8)) {
        }
        m2.s("MicroMsg.WalletSendC2CMsgUI", "url = " + x8.K0(str8) + "templateId=" + x8.K0(str5), null);
        return false;
    }

    public final Map M6() {
        if (this.f171084e == null) {
            String stringExtra = getIntent().getStringExtra("packageExt");
            if (!x8.K0(stringExtra)) {
                String[] strArrSplit = stringExtra.split("&");
                this.f171084e = new HashMap();
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                        if (!x8.K0(strArrSplit[i16])) {
                            String[] strArrSplit2 = strArrSplit[i16].split("=");
                            if (strArrSplit2.length == 2 && !x8.K0(strArrSplit2[0])) {
                                this.f171084e.put(strArrSplit2[0], strArrSplit2[1]);
                            }
                        }
                    }
                }
            }
        }
        return this.f171084e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            intent.toString();
        } else {
            m2.e("MicroMsg.WalletSendC2CMsgUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = null", null);
        }
        if (i16 != 1) {
            m2.e("MicroMsg.WalletSendC2CMsgUI", "onActivityResult, unknown requestCode = " + i16, null);
        } else {
            if (i17 != -1 || intent == null) {
                m2.e("MicroMsg.WalletSendC2CMsgUI", "cancel select contact fail", null);
                setResult(0);
                finish();
                return;
            }
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            boolean z16 = x8.f182599a;
            if (L6(stringExtra)) {
                return;
            }
            m2.e("MicroMsg.WalletSendC2CMsgUI", "doSendC2CMsg fail", null);
            setResult(-1000);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(8);
        this.f171085f = getIntent().getIntExtra("key_scene", 0);
        m2.j("MicroMsg.WalletSendC2CMsgUI", "scene:" + this.f171085f, null);
        if (this.f171085f != 0) {
            if (L6(null)) {
                return;
            }
            setResult(-1000);
            finish();
            return;
        }
        addSceneEndListener(580);
        if (getIntent() != null) {
            doSceneForceProgress(new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), 6, "getSendC2CMessageRequest", getIntent().getIntExtra("pay_channel", 0)));
            return;
        }
        m2.e("MicroMsg.WalletSendC2CMsgUI", "func[doCheckPayNetscene] intent null", null);
        setResult(-1000);
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(580);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = false;
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.d) {
                m2.j("MicroMsg.WalletSendC2CMsgUI", "Check jsapi suc & Go Select Contact", null);
                mq4.x.f306284a = ((jf4.d) n1Var).K();
                m2.j("MicroMsg.WalletSendC2CMsgUI", "doCallSelectConversationUI", null);
                Map mapM6 = M6();
                if (mapM6 != null && mapM6.containsKey("togroup") && "0".equals(mapM6.get("togroup"))) {
                    z16 = true;
                }
                Intent intent = new Intent();
                int i18 = z16 ? 7 : 3;
                intent.putExtra("select_is_ret", true);
                intent.putExtra("Select_Conv_Type", i18);
                oq4.l.v(this, ".ui.transmit.SelectConversationUI", intent, 1);
                return true;
            }
            if (n1Var instanceof eg4.l) {
                m2.j("MicroMsg.WalletSendC2CMsgUI", "Send c2c msg suc", null);
                if (this.f171085f == 1) {
                    e1.S(this, getString(R.string.kzm));
                } else {
                    e1.S(this, getString(R.string.fw6));
                    setResult(-1);
                }
                finish();
                return true;
            }
        } else {
            if (n1Var instanceof jf4.d) {
                m2.e("MicroMsg.WalletSendC2CMsgUI", "Check jsapi fail", null);
                setResult(-1000);
                finish();
                return true;
            }
            if (n1Var instanceof eg4.l) {
                if (this.f171085f == 1) {
                    e1.S(this, str);
                } else {
                    setResult(-1000);
                }
                finish();
                return true;
            }
            setResult(-1000);
            finish();
        }
        return false;
    }
}
