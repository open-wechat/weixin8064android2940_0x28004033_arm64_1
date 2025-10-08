package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.IPCallNewXmlInfoChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import tq4.lf;
import wq4.ii3;
import wq4.ls6;

/* loaded from: classes10.dex */
public class IPCallShareCouponUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public ProgressDialog A;
    public final zy2.b B = new zy2.b();
    public String C = null;
    public String D = null;
    public String E = null;
    public LinkedList F = null;
    public final IListener G = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
    public boolean H = false;

    /* renamed from: e, reason: collision with root package name */
    public RelativeLayout f134217e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f134218f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f134219g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f134220h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f134221i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f134222m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f134223n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f134224o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f134225p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f134226q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f134227r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f134228s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f134229t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f134230u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f134231v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f134232w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f134233x;

    /* renamed from: y, reason: collision with root package name */
    public View f134234y;

    /* renamed from: z, reason: collision with root package name */
    public IPCallDynamicTextView f134235z;

    /* renamed from: com.tencent.mm.plugin.ipcall.ui.IPCallShareCouponUI$1, reason: invalid class name */
    public class AnonymousClass1 extends IListener<IPCallNewXmlInfoChangeEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 682820784;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.x3.h(new r4(this));
            return true;
        }
    }

    public static void K6(IPCallShareCouponUI iPCallShareCouponUI) throws UnsupportedEncodingException {
        iPCallShareCouponUI.B.f448202e++;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 2L, 1L, true);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48176g42);
        try {
            string = string + "&version=" + lf.f366626g + "&lang=" + com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a) + ("&uin=" + rg0.j1.b().h() + "&deviceName=" + URLEncoder.encode(lf.f366623d, ProtocolPackage.ServerEncoding) + "&timeZone=" + URLEncoder.encode("" + x8.j0(), ProtocolPackage.ServerEncoding) + "&imei=" + URLEncoder.encode(vn.w0.g(true), ProtocolPackage.ServerEncoding) + "&deviceBrand=" + URLEncoder.encode(lf.f366621b, ProtocolPackage.ServerEncoding) + "&deviceModel=" + URLEncoder.encode(lf.f366622c, ProtocolPackage.ServerEncoding) + "&ostype=" + URLEncoder.encode(vn.q.f384896e, ProtocolPackage.ServerEncoding) + "&clientSeqID=" + URLEncoder.encode(rg0.m.e(), ProtocolPackage.ServerEncoding) + "&signature=" + URLEncoder.encode(x8.i0(com.tencent.mm.sdk.platformtools.a3.f181960a), ProtocolPackage.ServerEncoding) + "&scene=0");
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponUI", "[royle]UnsupportedEncodingException:%s", e16.getMessage());
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void L6(IPCallShareCouponUI iPCallShareCouponUI) {
        iPCallShareCouponUI.B.f448203f++;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 3L, 1L, true);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", iPCallShareCouponUI.getString(R.string.g3f));
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public void M6() throws NumberFormatException {
        if (!x8.K0(this.D)) {
            String str = this.C;
            if (str == null) {
                IPCallDynamicTextView iPCallDynamicTextView = this.f134235z;
                String str2 = this.D;
                iPCallDynamicTextView.b(str2, str2);
            } else {
                this.f134235z.b(str, this.D);
            }
            this.C = this.D;
        }
        this.f134232w.getText();
        this.f134232w.setText(this.E);
        if (x8.K0(this.E)) {
            this.f134232w.setVisibility(8);
        } else {
            this.f134232w.setVisibility(0);
        }
        StringBuffer stringBuffer = new StringBuffer("");
        LinkedList linkedList = this.F;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = this.F.iterator();
            while (it.hasNext()) {
                ls6 ls6Var = (ls6) it.next();
                if (ls6Var != null && !x8.K0(ls6Var.f404381d)) {
                    stringBuffer.append(ls6Var.f404381d);
                    stringBuffer.append('\n');
                }
            }
        }
        if (x8.K0(stringBuffer.toString())) {
            this.f134233x.setText("");
            this.f134233x.setVisibility(8);
        } else {
            if (stringBuffer.charAt(stringBuffer.length() - 1) == '\n') {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            this.f134233x.setText(stringBuffer.toString());
            this.f134233x.setVisibility(0);
        }
        if (this.f134232w.getVisibility() == 0 && this.f134233x.getVisibility() == 0) {
            View view = this.f134234y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f134234y;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blq;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01c4  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.ui.IPCallShareCouponUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(CdnLogic.kAppTypeFestivalImage, this);
        this.G.dead();
        zy2.b bVar = this.B;
        bVar.getClass();
        boolean z16 = x8.f182599a;
        bVar.f448200c = System.currentTimeMillis();
        bVar.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (az2.b.f10459b == null) {
            az2.b.f10459b = new az2.b();
        }
        az2.b.f10459b.a(false);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws NumberFormatException {
        if (n1Var instanceof yy2.g) {
            if (i16 != 0 || i17 != 0) {
                ProgressDialog progressDialog = this.A;
                if (progressDialog == null || !progressDialog.isShowing()) {
                    return;
                }
                this.A.dismiss();
                tw4.e1.s(getContext(), getString(R.string.g3x), getString(R.string.g3s), new y4(this));
                return;
            }
            ii3 ii3Var = ((yy2.g) n1Var).f440547e;
            String str2 = ii3Var.f401606d;
            this.D = ii3Var.f401612m;
            this.E = ii3Var.f401613n;
            this.F = ii3Var.f401622w;
            M6();
            ProgressDialog progressDialog2 = this.A;
            if (progressDialog2 == null || !progressDialog2.isShowing()) {
                return;
            }
            this.A.dismiss();
        }
    }
}
