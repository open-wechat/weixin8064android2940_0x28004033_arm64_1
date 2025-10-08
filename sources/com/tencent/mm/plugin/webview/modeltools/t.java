package com.tencent.mm.plugin.webview.modeltools;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.autogen.events.ScanBankCardConfirmResultEvent;
import com.tencent.mm.autogen.events.ScanCardResultEvent;
import com.tencent.mm.autogen.events.ScanQRCodeOprationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ps;
import dl.rs;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public String f173292a = null;

    /* renamed from: b, reason: collision with root package name */
    public s f173293b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f173294c;

    /* renamed from: d, reason: collision with root package name */
    public final IListener f173295d;

    /* renamed from: e, reason: collision with root package name */
    public final IListener f173296e;

    public t() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f173294c = new IListener<ScanQRCodeOprationEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.modeltools.LicenceScanner$1
            {
                this.__eventId = 2058274619;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanQRCodeOprationEvent scanQRCodeOprationEvent = (ScanQRCodeOprationEvent) iEvent;
                if (!(scanQRCodeOprationEvent instanceof ScanQRCodeOprationEvent) || scanQRCodeOprationEvent.f52080g.f214601a != 1) {
                    return false;
                }
                t tVar = this.f173173d;
                String str = tVar.f173292a;
                s sVar = tVar.f173293b;
                if (sVar != null) {
                    sVar.b(str);
                }
                t.a(tVar);
                return false;
            }
        };
        this.f173295d = new IListener<ScanBankCardConfirmResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.modeltools.LicenceScanner$2
            {
                this.__eventId = 582289590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                ScanBankCardConfirmResultEvent scanBankCardConfirmResultEvent = (ScanBankCardConfirmResultEvent) iEvent;
                if (!(scanBankCardConfirmResultEvent instanceof ScanBankCardConfirmResultEvent)) {
                    return false;
                }
                t tVar = this.f173174d;
                if (!APMidasPayAPI.PAY_CHANNEL_BANK.equals(tVar.f173292a)) {
                    return false;
                }
                ps psVar = scanBankCardConfirmResultEvent.f52072g;
                int i16 = psVar.f213872b;
                if (i16 == 0) {
                    String str = tVar.f173292a;
                    s sVar = tVar.f173293b;
                    if (sVar != null) {
                        sVar.b(str);
                    }
                } else if (i16 == 1) {
                    if (x8.K0(psVar.f213871a)) {
                        String str2 = tVar.f173292a;
                        s sVar2 = tVar.f173293b;
                        if (sVar2 != null) {
                            sVar2.a(str2);
                        }
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("bankcard_number", scanBankCardConfirmResultEvent.f52072g.f213871a);
                            String str3 = tVar.f173292a;
                            s sVar3 = tVar.f173293b;
                            if (sVar3 != null) {
                                sVar3.c(str3, jSONObject, null);
                            }
                        } catch (JSONException e16) {
                            m2.e("MicroMsg.LicenceScanner", "type = bankcard, add cardNum into json, exp = %s ", e16);
                            String str4 = tVar.f173292a;
                            s sVar4 = tVar.f173293b;
                            if (sVar4 != null) {
                                sVar4.a(str4);
                            }
                        }
                    }
                }
                t.a(tVar);
                return false;
            }
        };
        this.f173296e = new IListener<ScanCardResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.modeltools.LicenceScanner$3
            {
                this.__eventId = 630715104;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanCardResultEvent scanCardResultEvent = (ScanCardResultEvent) iEvent;
                if (!(scanCardResultEvent instanceof ScanCardResultEvent)) {
                    return false;
                }
                t tVar = this.f173175d;
                if (!tVar.f173292a.equalsIgnoreCase(scanCardResultEvent.f52074g.f214014a)) {
                    return false;
                }
                rs rsVar = scanCardResultEvent.f52074g;
                int i16 = rsVar.f214015b;
                if (i16 == 0) {
                    String str = tVar.f173292a;
                    s sVar = tVar.f173293b;
                    if (sVar != null) {
                        sVar.a(str);
                    }
                } else if (i16 == 2) {
                    String str2 = tVar.f173292a;
                    s sVar2 = tVar.f173293b;
                    if (sVar2 != null) {
                        sVar2.b(str2);
                    }
                } else {
                    try {
                        if (x8.K0(null)) {
                            String str3 = tVar.f173292a;
                            Bitmap bitmap = rsVar.f214016c;
                            s sVar3 = tVar.f173293b;
                            if (sVar3 != null) {
                                sVar3.c(str3, null, bitmap);
                            }
                        } else {
                            JSONObject jSONObject = new JSONObject((String) null);
                            String str4 = tVar.f173292a;
                            Bitmap bitmap2 = rsVar.f214016c;
                            s sVar4 = tVar.f173293b;
                            if (sVar4 != null) {
                                sVar4.c(str4, jSONObject, bitmap2);
                            }
                        }
                    } catch (Exception e16) {
                        m2.e("MicroMsg.LicenceScanner", "Failed to parse json string: %s", e16.getMessage());
                        String str5 = tVar.f173292a;
                        s sVar5 = tVar.f173293b;
                        if (sVar5 != null) {
                            sVar5.a(str5);
                        }
                    }
                }
                t.a(tVar);
                return false;
            }
        };
    }

    public static void a(t tVar) {
        tVar.f173293b = null;
        tVar.f173294c.dead();
        tVar.f173295d.dead();
        tVar.f173296e.dead();
    }

    public boolean b(String str, Context context, s sVar) {
        boolean zEqualsIgnoreCase = APMidasPayAPI.PAY_CHANNEL_BANK.equalsIgnoreCase(str);
        IListener iListener = this.f173294c;
        if (zEqualsIgnoreCase) {
            Intent intent = new Intent();
            intent.putExtra("BaseScanUI_select_scan_mode", 7);
            intent.putExtra("scan_bankcard_with_confirm_ui", true);
            intent.addFlags(268435456);
            oq4.l.j(context, "scanner", ".ui.ScanCardUI", intent, null);
            this.f173293b = sVar;
            this.f173292a = APMidasPayAPI.PAY_CHANNEL_BANK;
            iListener.alive();
            this.f173295d.alive();
            return true;
        }
        if (!"identity_pay_auth".equalsIgnoreCase(str)) {
            return false;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("BaseScanUI_select_scan_mode", 11);
        oq4.l.j(context, "scanner", ".ui.ScanCardUI", intent2, null);
        this.f173293b = sVar;
        this.f173292a = "identity_pay_auth";
        iListener.alive();
        this.f173296e.alive();
        return true;
    }
}
