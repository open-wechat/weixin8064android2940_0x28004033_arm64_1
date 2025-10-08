package com.tencent.mm.plugin.recharge.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.recharge.ui.form.InstantAutoCompleteTextView;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.jx;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import rg0.j1;
import tw4.u7;

/* loaded from: classes13.dex */
public class PhoneRechargeUI extends MMActivity implements com.tencent.mm.modelbase.u0, jh3.u {
    public static final /* synthetic */ int R = 0;
    public int A;
    public List N;
    public boolean P;

    /* renamed from: e, reason: collision with root package name */
    public View f145885e = null;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f145886f = null;

    /* renamed from: g, reason: collision with root package name */
    public TextView f145887g = null;

    /* renamed from: h, reason: collision with root package name */
    public MallFormView f145888h = null;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145889i = null;

    /* renamed from: m, reason: collision with root package name */
    public TextView f145890m = null;

    /* renamed from: n, reason: collision with root package name */
    public GridView f145891n = null;

    /* renamed from: o, reason: collision with root package name */
    public GridView f145892o = null;

    /* renamed from: p, reason: collision with root package name */
    public TextView f145893p = null;

    /* renamed from: q, reason: collision with root package name */
    public TextView f145894q = null;

    /* renamed from: r, reason: collision with root package name */
    public TextView f145895r = null;

    /* renamed from: s, reason: collision with root package name */
    public TextView f145896s = null;

    /* renamed from: t, reason: collision with root package name */
    public TextView f145897t = null;

    /* renamed from: u, reason: collision with root package name */
    public TextView f145898u = null;

    /* renamed from: v, reason: collision with root package name */
    public r f145899v = null;

    /* renamed from: w, reason: collision with root package name */
    public r f145900w = null;

    /* renamed from: x, reason: collision with root package name */
    public Dialog f145901x = null;

    /* renamed from: y, reason: collision with root package name */
    public MallFunction f145902y = null;

    /* renamed from: z, reason: collision with root package name */
    public String f145903z = "";
    public ArrayList B = null;
    public ArrayList C = null;
    public me4.e D = null;
    public me4.e E = null;
    public me4.e F = null;
    public me4.e G = null;
    public me4.e H = null;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public boolean f145884J = false;
    public jh3.j K = null;
    public me4.a1 L = null;
    public boolean M = false;
    public final IListener Q = new IListener<WalletPayResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI.22
        {
            this.__eventId = 520089918;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r7) throws org.json.JSONException {
            /*
                r6 = this;
                com.tencent.mm.autogen.events.WalletPayResultEvent r7 = (com.tencent.mm.autogen.events.WalletPayResultEvent) r7
                boolean r0 = r7 instanceof com.tencent.mm.autogen.events.WalletPayResultEvent
                r1 = 0
                r2 = 0
                java.lang.String r3 = "MicroMsg.PhoneRechargeUI"
                if (r0 == 0) goto L54
                dl.r10 r7 = r7.f52306g
                boolean r0 = r7.f213973e
                if (r0 == 0) goto L16
                java.lang.String r7 = "WalletPayResultEvent is from kinda, ScanQRCodePay"
                com.tencent.mm.sdk.platformtools.m2.f(r3, r7, r2)
                goto L59
            L16:
                int r7 = r7.f213971c
                r0 = -1
                r4 = 1
                if (r7 != r0) goto L4d
                com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI r7 = com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI.this
                boolean r0 = r7.f145884J
                if (r0 != 0) goto L52
                java.lang.String r0 = "hy: MallRecharge pay result : ok"
                com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
                ih3.a r0 = new ih3.a
                com.tencent.mm.plugin.recharge.ui.form.MallFormView r2 = r7.f145888h
                java.lang.String r2 = r2.getText()
                jh3.j r3 = r7.K
                ih3.a r3 = r3.f280050b
                if (r3 == 0) goto L3b
                java.lang.String r3 = r3.f270050b
                boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a
                if (r3 != 0) goto L3d
            L3b:
                java.lang.String r3 = ""
            L3d:
                r0.<init>(r2, r3, r1)
                hh3.e r1 = hh3.e.da()
                r1.aa(r0)
                r7.finish()
                r7.f145884J = r4
                goto L52
            L4d:
                java.lang.String r7 = "hy: MallRecharge pay result : cancel"
                com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r2)
            L52:
                r1 = r4
                goto L59
            L54:
                java.lang.String r7 = "hy: mismatched event"
                com.tencent.mm.sdk.platformtools.m2.f(r3, r7, r2)
            L59:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI.AnonymousClass22.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K6(com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI r13, me4.b1 r14) {
        /*
            jh3.j r0 = r13.K
            ih3.a r0 = r0.f280050b
            r1 = 1
            if (r0 == 0) goto Le5
            com.tencent.mm.plugin.recharge.ui.form.MallFormView r2 = r13.f145888h
            java.lang.String r2 = r2.getText()
            int r3 = r13.A
            r4 = 3
            r5 = 0
            if (r3 != r1) goto L1b
            r0 = 2131780081(0x7f1061f1, float:1.9191737E38)
            java.lang.String r0 = r13.getString(r0)
            goto L80
        L1b:
            int r6 = r0.f270052d
            r7 = 2131780091(0x7f1061fb, float:1.9191758E38)
            r8 = 2131771296(0x7f103fa0, float:1.917392E38)
            r9 = 2
            if (r3 != r9) goto L39
            if (r6 == r4) goto L39
            java.lang.String r0 = r13.getString(r7)
            java.lang.String r3 = r14.f304487e
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r3}
            java.lang.String r0 = r13.getString(r8, r0)
            r7 = r0
            goto Lb9
        L39:
            r3 = 2131771295(0x7f103f9f, float:1.9173917E38)
            if (r6 != r1) goto L5a
            java.lang.String r9 = r0.f270050b
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r9 == 0) goto L5a
            com.tencent.mm.plugin.recharge.ui.form.MallFormView r0 = r13.f145888h
            java.lang.String r0 = r0.getText()
            java.lang.String r2 = r13.getString(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            java.lang.String r0 = r13.getString(r3, r0)
            r4 = 4
            goto L80
        L5a:
            if (r6 != 0) goto L83
            java.lang.String r0 = r0.f270051c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L70
            r0 = 2131771297(0x7f103fa1, float:1.9173921E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = r13.getString(r0, r2)
            goto L7f
        L70:
            r0 = 2131780088(0x7f1061f8, float:1.9191751E38)
            java.lang.String r0 = r13.getString(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r0 = r13.getString(r3, r0)
        L7f:
            r4 = 5
        L80:
            r7 = r0
            r9 = r4
            goto Lb9
        L83:
            r3 = 0
            if (r6 == r4) goto Lb7
            int r4 = r14.f304496q
            if (r4 != r1) goto Lb7
            java.lang.String r4 = r0.f270050b
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L95
            java.lang.String r0 = r0.f270050b
            goto La2
        L95:
            java.lang.String r4 = r0.f270051c
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto La0
            java.lang.String r0 = r0.f270051c
            goto La2
        La0:
            java.lang.String r0 = ""
        La2:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 != 0) goto Lb3
            java.lang.String r3 = r14.f304487e
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r3}
            java.lang.String r0 = r13.getString(r8, r0)
            goto Lb4
        Lb3:
            r0 = r3
        Lb4:
            r7 = r0
            r9 = r1
            goto Lb9
        Lb7:
            r7 = r3
            r9 = r5
        Lb9:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 != 0) goto Le5
            java.lang.String r8 = ""
            r0 = 2131771298(0x7f103fa2, float:1.9173923E38)
            java.lang.String r0 = r13.getString(r0)
            r1 = 2131759108(0x7f101004, float:1.9149199E38)
            java.lang.String r10 = r13.getString(r1)
            com.tencent.mm.plugin.recharge.ui.n0 r11 = new com.tencent.mm.plugin.recharge.ui.n0
            r11.<init>(r13, r14, r9)
            com.tencent.mm.plugin.recharge.ui.o0 r12 = new com.tencent.mm.plugin.recharge.ui.o0
            r12.<init>(r13, r9)
            r6 = r13
            r9 = r0
            com.tencent.mm.ui.widget.dialog.g0 r13 = tw4.e1.z(r6, r7, r8, r9, r10, r11, r12)
            if (r13 == 0) goto Le4
            r13.setCanceledOnTouchOutside(r5)
        Le4:
            r1 = r5
        Le5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI.K6(com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI, me4.b1):boolean");
    }

    public static void L6(PhoneRechargeUI phoneRechargeUI, me4.b1 b1Var) {
        String str = phoneRechargeUI.f145903z;
        String str2 = phoneRechargeUI.f145902y.f169789d;
        String str3 = b1Var.f304486d;
        StringBuilder sb6 = new StringBuilder("mobile=");
        sb6.append(ih3.b.a(phoneRechargeUI.f145888h.getText()));
        sb6.append("&markup=");
        ih3.a aVar = phoneRechargeUI.K.f280050b;
        sb6.append(aVar != null ? aVar.f270050b : "");
        phoneRechargeUI.P6(new ih3.h(str, str2, str3, sb6.toString()), true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17620, b1Var.f304487e, b1Var.f304488f, 3);
    }

    public static boolean M6(PhoneRechargeUI phoneRechargeUI, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        ih3.a aVar;
        phoneRechargeUI.getClass();
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        jh3.j jVar = phoneRechargeUI.K;
        if (jVar == null || (aVar = jVar.f280050b) == null) {
            str5 = "";
            str6 = str5;
            str7 = str6;
        } else {
            str6 = aVar.f270050b;
            int i16 = aVar.f270052d;
            str5 = aVar.f270049a;
            str7 = i16 == 3 ? "1" : "0";
        }
        String strReplace = str2.replace("{phone}", str5).replace("{remark}", str6).replace("{isbind}", str7);
        m2.j("MicroMsg.PhoneRechargeUI", "weappID: %s, weappPath: %s", str, strReplace);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        jxVar.f213337b = strReplace != null ? strReplace : "";
        jxVar.f213339d = 1098;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17620, str3, str4, 2, str);
        return true;
    }

    public static String N6(PhoneRechargeUI phoneRechargeUI, String str) throws UnsupportedEncodingException {
        ih3.a aVar;
        phoneRechargeUI.getClass();
        if (x8.K0(str)) {
            return "";
        }
        try {
            jh3.j jVar = phoneRechargeUI.K;
            String str2 = (jVar == null || (aVar = jVar.f280050b) == null || x8.K0(aVar.f270050b)) ? "" : phoneRechargeUI.K.f280050b.f270050b;
            if (str2.equals(phoneRechargeUI.getString(R.string.kxw))) {
                str2 = "WeChatAccountBindNumber";
            }
            String text = phoneRechargeUI.f145888h.getText();
            String strEncode = URLEncoder.encode(URLEncoder.encode(str2, ProtocolPackage.ServerEncoding), ProtocolPackage.ServerEncoding);
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                m2.j("MicroMsg.PhoneRechargeUI", "old url", null);
                return URLDecoder.decode(str, ProtocolPackage.ServerEncoding) + String.format("?phone=%s&remark=%s", text, strEncode);
            }
            m2.j("MicroMsg.PhoneRechargeUI", "new url", null);
            String strReplace = str.indexOf("%7Bphone%7D") > 0 ? str.replace("%7Bphone%7D", text) : str.replace("{phone}", text);
            return strReplace.indexOf("%7Bremark%7D") > 0 ? strReplace.replace("%7Bremark%7D", strEncode) : strReplace.replace("{remark}", strEncode);
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.PhoneRechargeUI", e16, "", new Object[0]);
            return str;
        }
    }

    public static void O6(PhoneRechargeUI phoneRechargeUI, String str, String str2, String str3) {
        phoneRechargeUI.getClass();
        try {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            r1.W(phoneRechargeUI.getContext(), intent);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17620, str2, str3, 1, str);
        } catch (Exception unused) {
            m2.e("MicroMsg.PhoneRechargeUI", "hy: url decode failed: raw url: %s", str);
        }
    }

    public final void P6(n1 n1Var, boolean z16) {
        Dialog dialog = this.f145901x;
        if (dialog == null || (dialog != null && !dialog.isShowing())) {
            if (z16) {
                this.f145901x = b2.h(getContext(), true, new s(this, n1Var));
            } else {
                this.f145901x = b2.e(getContext(), true, false, new t(this, n1Var));
            }
        }
        j1.d().g(n1Var);
    }

    public final void Q6() {
        this.B = new ArrayList();
        me4.b1 b1Var = new me4.b1();
        b1Var.f304487e = getString(R.string.kxf);
        b1Var.f304489g = 0;
        me4.b1 b1Var2 = new me4.b1();
        b1Var2.f304487e = getString(R.string.kxg);
        b1Var2.f304489g = 0;
        me4.b1 b1Var3 = new me4.b1();
        b1Var3.f304487e = getString(R.string.kxh);
        b1Var3.f304489g = 0;
        me4.b1 b1Var4 = new me4.b1();
        b1Var4.f304487e = getString(R.string.kxi);
        b1Var4.f304489g = 0;
        me4.b1 b1Var5 = new me4.b1();
        b1Var5.f304487e = getString(R.string.kxj);
        b1Var5.f304489g = 0;
        me4.b1 b1Var6 = new me4.b1();
        b1Var6.f304487e = getString(R.string.kxk);
        b1Var6.f304489g = 0;
        this.B.add(b1Var);
        this.B.add(b1Var2);
        this.B.add(b1Var3);
        this.B.add(b1Var4);
        this.B.add(b1Var5);
        this.B.add(b1Var6);
        this.C = new ArrayList();
        me4.b1 b1Var7 = new me4.b1();
        b1Var7.f304487e = getString(R.string.kxl);
        b1Var7.f304489g = 0;
        me4.b1 b1Var8 = new me4.b1();
        b1Var8.f304487e = getString(R.string.kxm);
        b1Var8.f304489g = 0;
        me4.b1 b1Var9 = new me4.b1();
        b1Var9.f304487e = getString(R.string.kxn);
        b1Var9.f304489g = 0;
        this.C.add(b1Var7);
        this.C.add(b1Var8);
        this.C.add(b1Var9);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R6(boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recharge.ui.PhoneRechargeUI.R6(boolean, boolean):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c9j;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException {
        String str = null;
        if (i16 != 1) {
            if (i16 == 2) {
                if (i17 != -1) {
                    m2.j("MicroMsg.PhoneRechargeUI", "hy: MallRecharge pay result : cancel", null);
                } else if (!this.f145884J) {
                    m2.j("MicroMsg.PhoneRechargeUI", "hy: MallRecharge pay result : ok", null);
                    hh3.e.da().aa(new ih3.a(this.f145888h.getText(), this.f145888h.getTipsTv().getText().toString(), 0));
                    finish();
                    this.f145884J = true;
                }
            }
        } else if (i17 == -1) {
            this.M = true;
            ArrayList arrayList = new ArrayList();
            Uri data = intent.getData();
            if (data == null) {
                m2.e("MicroMsg.PhoneRechargeUI", "hy: uri == null", null);
                return;
            }
            try {
                Cursor cursorQuery = getContentResolver().query(data, null, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.moveToFirst();
                    int columnIndex = cursorQuery.getColumnIndex("has_phone_number");
                    if (columnIndex <= 0 || cursorQuery.getInt(columnIndex) > 0) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                        Cursor cursorQuery2 = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = " + string, null, null);
                        if (cursorQuery2 != null && cursorQuery2.moveToFirst()) {
                            while (!cursorQuery2.isAfterLast()) {
                                int columnIndex2 = cursorQuery2.getColumnIndex("data1");
                                int columnIndex3 = cursorQuery2.getColumnIndex("display_name");
                                String string2 = cursorQuery2.getString(columnIndex2);
                                String string3 = cursorQuery2.getString(columnIndex3);
                                if (string2 != null) {
                                    String strA = ih3.b.a(string2);
                                    if (PhoneNumberUtils.isGlobalPhoneNumber(strA) && strA.length() == 11) {
                                        arrayList.add(strA);
                                    }
                                }
                                cursorQuery2.moveToNext();
                                str = string3;
                            }
                        }
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                    }
                }
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                if (arrayList.size() > 1) {
                    com.tencent.mm.ui.widget.dialog.g0 g0VarR = tw4.e1.R(this, getString(R.string.kxy), arrayList, -1, null, new g0(this, arrayList, str));
                    if (g0VarR != null) {
                        g0VarR.setCanceledOnTouchOutside(true);
                    }
                } else if (arrayList.size() == 1) {
                    this.K.b(new ih3.a((String) arrayList.get(0), str, 1));
                    j1.d().g(new ih3.g(this.f145888h.getText(), 0));
                } else {
                    tw4.e1.r(this, getString(R.string.gsu), "");
                }
            } catch (SecurityException e16) {
                m2.e("MicroMsg.PhoneRechargeUI", "hy: permission denied: %s", e16.toString());
                tw4.e1.r(this, getString(R.string.gsw), "");
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getActionbarColor());
        j1.d().a(1571, this);
        j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX, this);
        this.f145902y = (MallFunction) getIntent().getParcelableExtra("key_func_info");
        this.P = getIntent().getBooleanExtra("key_need_show_remind_dialog", true);
        Q6();
        MallFunction mallFunction = this.f145902y;
        if (mallFunction == null) {
            m2.e("MicroMsg.PhoneRechargeUI", "hy: function info is null", null);
            u7.makeText(this, "function info is null", 1).show();
            finish();
            return;
        }
        setMMTitle(mallFunction.f169790e);
        setBackBtn(new c0(this));
        me4.e eVar = new me4.e();
        this.H = eVar;
        eVar.f304509e = getString(R.string.kxt);
        this.H.f304508d = "http%3A%2F%2Fkf.qq.com%2Ftouch%2Fproduct%2Fwechatrecharge_app.html";
        this.f145885e = findViewById(R.id.kuv);
        this.f145886f = (ImageView) findViewById(R.id.kaj);
        this.f145887g = (TextView) findViewById(R.id.kal);
        MallFormView mallFormView = (MallFormView) findViewById(R.id.lmg);
        this.f145888h = mallFormView;
        if (mallFormView == null) {
            m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            mallFormView.setLogicDelegate(new jh3.c());
        }
        jh3.j jVar = new jh3.j(this.f145888h);
        this.K = jVar;
        jh3.e eVar2 = new jh3.e(jVar);
        MallFormView mallFormView2 = jVar.f280051c;
        EditText editText = mallFormView2.f145946f;
        if (editText != null) {
            editText.addTextChangedListener(eVar2);
        }
        InstantAutoCompleteTextView instantAutoCompleteTextView = (InstantAutoCompleteTextView) mallFormView2.getContentEditText();
        ot4.d.b(new jh3.f(jVar), "fetch_phone_book");
        jh3.y yVar = new jh3.y(mallFormView2, jVar.f280049a);
        jVar.f280052d = yVar;
        yVar.f280074p = this;
        instantAutoCompleteTextView.setShowAlways(true);
        instantAutoCompleteTextView.setAdapter(jVar.f280052d);
        instantAutoCompleteTextView.setOnItemClickListener(new jh3.g(jVar, instantAutoCompleteTextView));
        mallFormView2.setOnFocusChangeListener(new jh3.h(jVar, instantAutoCompleteTextView));
        instantAutoCompleteTextView.setOnClickListener(new jh3.i(jVar, instantAutoCompleteTextView));
        this.f145891n = (GridView) findViewById(R.id.lmy);
        this.f145893p = (TextView) findViewById(R.id.ln6);
        this.f145894q = (TextView) findViewById(R.id.ln7);
        this.f145895r = (TextView) findViewById(R.id.lme);
        this.f145896s = (TextView) findViewById(R.id.lmu);
        this.f145889i = (TextView) findViewById(R.id.f42841ln0);
        this.f145890m = (TextView) findViewById(R.id.f42843ln2);
        this.f145892o = (GridView) findViewById(R.id.lmh);
        this.f145897t = (TextView) findViewById(R.id.lmz);
        this.f145898u = (TextView) findViewById(R.id.f42842ln1);
        this.f145888h.setOnInputValidChangeListener(new h0(this));
        this.f145888h.getInfoIv().setOnClickListener(new i0(this));
        r rVar = new r();
        this.f145899v = rVar;
        rVar.f146002e = new j0(this);
        r rVar2 = new r();
        this.f145900w = rVar2;
        rVar2.f146002e = new k0(this);
        this.f145891n.setAdapter((ListAdapter) this.f145899v);
        this.f145892o.setAdapter((ListAdapter) this.f145900w);
        this.f145886f.setOnClickListener(new l0(this));
        this.f145887g.setOnClickListener(new m0(this));
        this.f145888h.c();
        int iB = (is4.a.B(this) / 4) - 20;
        m2.j("MicroMsg.PhoneRechargeUI", "max width: %s", Integer.valueOf(iB));
        this.f145893p.setMaxWidth(iB);
        this.f145894q.setMaxWidth(iB);
        this.f145895r.setMaxWidth(iB);
        this.f145896s.setMaxWidth(iB);
        getResources().getColor(R.color.a0c);
        ih3.a aVar = this.K.f280050b;
        if (aVar != null && !x8.K0(aVar.f270050b)) {
            String str = this.K.f280050b.f270050b;
        }
        this.f145888h.getContentEditText().setHintTextColor(getResources().getColor(R.color.a2c));
        if (x8.K0(this.f145888h.getText())) {
            P6(new ih3.g("", 0), false);
        } else {
            P6(new ih3.g(this.f145888h.getText(), 0), false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(1571, this);
        j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX, this);
        this.Q.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        R6(false, true);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException, Resources.NotFoundException {
        boolean z16;
        if (!(n1Var instanceof ih3.g)) {
            if (n1Var instanceof ih3.h) {
                Dialog dialog = this.f145901x;
                if (dialog != null && dialog.isShowing() && n1Var.getType() != 497) {
                    this.f145901x.dismiss();
                    this.f145901x = null;
                }
                if (i16 == 0 && i17 == 0) {
                    com.tencent.mm.wallet_core.b.a().getClass();
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startWxpayQueryCashierPay(((ih3.h) n1Var).f270096f.f181654m, 6, 0);
                    this.Q.alive();
                    return;
                } else {
                    if (x8.K0(str)) {
                        str = getString(R.string.l0g);
                    }
                    tw4.e1.F(this, str, "", false, new b0(this));
                    return;
                }
            }
            return;
        }
        ih3.g gVar = (ih3.g) n1Var;
        Dialog dialog2 = this.f145901x;
        if (dialog2 != null && dialog2.isShowing() && n1Var.getType() != 497) {
            this.f145901x.dismiss();
            this.f145901x = null;
        }
        if (gVar.f270093y != 0) {
            m2.j("MicroMsg.PhoneRechargeUI", "do delete phone number", null);
            return;
        }
        String str2 = gVar.f270077f;
        if (!x8.K0(str2) && !str2.equals(this.f145888h.getText())) {
            m2.j("MicroMsg.PhoneRechargeUI", "hy: mobiel num not match.abourt, %s, %s", str2, this.f145888h.getText());
            return;
        }
        if (gVar.f270079h) {
            m2.e("MicroMsg.PhoneRechargeUI", "hy: cgi failed.", null);
            tw4.e1.F(this, gVar.f270091w, "", false, new b0(this));
            this.f145903z = "";
            Q6();
            return;
        }
        this.f145903z = gVar.f270078g;
        this.A = gVar.f270081m;
        this.B = gVar.f270082n;
        this.D = gVar.f270084p;
        this.E = gVar.f270085q;
        this.F = gVar.f270086r;
        this.G = gVar.f270087s;
        String str3 = gVar.f270080i;
        this.I = str3;
        m2.j("MicroMsg.PhoneRechargeUI", "desc: %s, mobile: %s", str3, this.f145888h.getText());
        if (x8.K0(this.I)) {
            getResources().getColor(R.color.a0c);
        } else {
            ih3.a aVar = this.K.f280050b;
            if (aVar != null && aVar.f270049a.trim().equals(this.f145888h.getText())) {
                jh3.j jVar = this.K;
                ih3.a aVar2 = jVar.f280050b;
                aVar2.f270051c = this.I;
                jVar.b(aVar2);
            }
        }
        this.L = gVar.f270089u;
        ArrayList arrayList = gVar.f270083o;
        this.C = arrayList;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                me4.b1 b1Var = (me4.b1) this.C.get(size);
                if (b1Var.f304487e.isEmpty()) {
                    this.C.remove(b1Var);
                }
            }
        }
        me4.e eVar = gVar.f270088t;
        if (eVar == null || (eVar.f304509e.equals(this.H.f304509e) && gVar.f270088t.f304508d.equals(this.H.f304508d) && gVar.f270088t.f304510f.equals(this.H.f304510f) && gVar.f270088t.f304511g.equals(this.H.f304511g))) {
            z16 = false;
        } else {
            m2.j("MicroMsg.PhoneRechargeUI", "need to update head", null);
            this.H = gVar.f270088t;
            z16 = true;
        }
        R6(!this.I.equals(""), z16);
        hh3.e.da().ma(gVar.f270092x);
        if (this.K != null) {
            if (x8.K0(this.f145888h.getText())) {
                this.K.a(true);
            } else {
                this.K.a(false);
            }
        }
        this.f145888h.postDelayed(new f0(this), 300L);
    }
}
