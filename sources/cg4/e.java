package cg4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_index.model.WalletGetA8KeyRedirectListener;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.x8;
import dl.Cdo;
import dl.cf;
import eg4.t;
import java.util.LinkedList;
import mq4.p;
import oq4.l;
import p20.u;
import q20.j;
import rg0.j1;
import tq4.rf;
import tw4.e1;

/* loaded from: classes9.dex */
public class e extends n {

    /* renamed from: d, reason: collision with root package name */
    public final WalletGetA8KeyRedirectListener f23711d;

    public e() {
        super(0);
        this.f23711d = new WalletGetA8KeyRedirectListener();
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean z16 = iEvent instanceof GetA8KeyRedirectEvent;
        WalletGetA8KeyRedirectListener walletGetA8KeyRedirectListener = this.f23711d;
        if (!z16) {
            if (iEvent instanceof PayAuthNativeEvent) {
                PayAuthNativeEvent payAuthNativeEvent = (PayAuthNativeEvent) iEvent;
                walletGetA8KeyRedirectListener.getClass();
                com.tencent.mm.wallet_core.b.a().getClass();
                if (walletGetA8KeyRedirectListener.f171023g == null) {
                    walletGetA8KeyRedirectListener.f171023g = new LinkedList();
                }
                ((LinkedList) walletGetA8KeyRedirectListener.f171023g).offer(payAuthNativeEvent);
                if (!com.tencent.mm.sdk.event.d.f181880d.b(walletGetA8KeyRedirectListener)) {
                    walletGetA8KeyRedirectListener.alive();
                }
                Bundle bundle = new Bundle();
                bundle.putInt("a8key_scene", payAuthNativeEvent.f51956g.f212617b);
                Cdo cdo = payAuthNativeEvent.f51956g;
                bundle.putString("qrcode_url", cdo.f212616a);
                bundle.putInt("channel", cdo.f212618c);
                bundle.putInt("chat_type", cdo.f212620e);
                bundle.putInt("send_type", cdo.f212621f);
                bundle.putInt("qrcode_session_type", cdo.f212622g);
                bundle.putString("qrcode_session_name", cdo.f212623h);
                bundle.putString("qrcode_timeline_objid", cdo.f212624i);
                bundle.putString("qrcodeSenderName", cdo.f212625j);
                String strSubstring = cdo.f212626k;
                if (!x8.K0(strSubstring)) {
                    if (strSubstring.startsWith("msg_")) {
                        strSubstring = strSubstring.substring(4);
                    }
                    bundle.putString("qrcodeSenderMsgId", strSubstring);
                }
                ((p) n0.c(p.class)).startScanQRCodePay(cdo.f212619d, bundle);
            }
            return false;
        }
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = (GetA8KeyRedirectEvent) iEvent;
        walletGetA8KeyRedirectListener.f171022f = getA8KeyRedirectEvent;
        cf cfVar = getA8KeyRedirectEvent.f51721g;
        String str = cfVar.f212490b;
        Bundle bundle2 = cfVar.f212492d;
        if (bundle2 != null) {
            walletGetA8KeyRedirectListener.f171021e = bundle2.getInt("pay_channel", 0);
        }
        switch (walletGetA8KeyRedirectListener.f171022f.f51721g.f212489a) {
            case 10:
            case 11:
                if (!com.tencent.mm.sdk.event.d.f181880d.b(walletGetA8KeyRedirectListener)) {
                    walletGetA8KeyRedirectListener.alive();
                }
                if (str != null) {
                    if (str.startsWith("weixin://wxpay")) {
                        walletGetA8KeyRedirectListener.f171020d = 4;
                        j1.i();
                        j1.n().f345592b.a(233, walletGetA8KeyRedirectListener);
                        j jVar = (j) n0.c(j.class);
                        walletGetA8KeyRedirectListener.f171022f.f51721g.getClass();
                        Object objDa = ((u) jVar).da(str, null, 4, 0, rf.a(), new byte[0]);
                        j1.i();
                        j1.n().f345592b.g((n1) objDa);
                        walletGetA8KeyRedirectListener.f171024h = System.currentTimeMillis();
                        break;
                    } else {
                        walletGetA8KeyRedirectListener.f171020d = 1;
                        walletGetA8KeyRedirectListener.e(str, walletGetA8KeyRedirectListener.f171021e);
                        break;
                    }
                }
                break;
            case 12:
                String strReplace = null;
                String strReplace2 = null;
                String string = null;
                for (String str2 : str.replace(WalletGetA8KeyRedirectListener.f171018i, "").split("&")) {
                    if (str2.startsWith("errcode=")) {
                        strReplace = str2.replace("errcode=", "");
                    } else if (str2.startsWith("errmsg=")) {
                        string = str2.replace("errmsg=", "");
                    } else if (str2.startsWith("importkey=")) {
                        strReplace2 = str2.replace("importkey=", "");
                    }
                }
                if (!"0".equals(strReplace) || x8.K0(strReplace2)) {
                    if (x8.K0(string)) {
                        string = ((Context) walletGetA8KeyRedirectListener.f171022f.f51721g.f212491c.get()).getString(R.string.l0g);
                    }
                    e1.s((Context) walletGetA8KeyRedirectListener.f171022f.f51721g.f212491c.get(), string, "", new t(walletGetA8KeyRedirectListener));
                    break;
                } else {
                    Context context = (Context) walletGetA8KeyRedirectListener.f171022f.f51721g.f212491c.get();
                    Intent intent = new Intent();
                    intent.putExtra("key_import_key", strReplace2);
                    intent.putExtra("key_req_bind_scene", 2);
                    intent.putExtra("key_custom_bind_tips", (String) null);
                    l.j(context, "wallet", ".bind.ui.WalletBindUI", intent, null);
                    GetA8KeyRedirectEvent getA8KeyRedirectEvent2 = walletGetA8KeyRedirectListener.f171022f;
                    Runnable runnable = getA8KeyRedirectEvent2.f181874d;
                    if (runnable != null) {
                        getA8KeyRedirectEvent2.f51722h.f212600a = 1;
                        runnable.run();
                        break;
                    }
                }
                break;
            default:
                return false;
        }
        return true;
    }
}
