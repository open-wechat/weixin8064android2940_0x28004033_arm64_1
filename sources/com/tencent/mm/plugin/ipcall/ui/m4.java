package com.tencent.mm.plugin.ipcall.ui;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class m4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134467d;

    public m4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134467d = iPCallShareCouponCardUI;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        int i17;
        int itemId = menuItem.getItemId();
        int i18 = IPCallShareCouponCardUI.G;
        StringBuilder sb6 = new StringBuilder();
        IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134467d;
        sb6.append(iPCallShareCouponCardUI.A);
        sb6.append(" ");
        sb6.append(iPCallShareCouponCardUI.D);
        sb6.append(String.format("&rt=%s", Integer.valueOf(itemId)));
        String string = sb6.toString();
        zy2.d dVar = iPCallShareCouponCardUI.f134211u;
        switch (itemId) {
            case 0:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallShareCouponCardUI", "onShare2Friends>title:%s,onShare2Friends>url:%s,onShare2Friends>desc:%s,onShare2Friends>imgPath:%s", iPCallShareCouponCardUI.f134215y, iPCallShareCouponCardUI.f134216z + String.format("&rt=%s", Integer.valueOf(itemId)), iPCallShareCouponCardUI.f134213w, iPCallShareCouponCardUI.f134214x);
                dVar.f448205c = (long) 0;
                dVar.b();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 20L, 1L, true);
                Intent intent = new Intent();
                intent.putExtra("Select_Conv_Type", 259);
                i17 = 1;
                intent.putExtra("select_is_ret", true);
                oq4.l.v(iPCallShareCouponCardUI, ".ui.transmit.SelectConversationUI", intent, 1);
                break;
            case 1:
                String str = iPCallShareCouponCardUI.f134215y;
                String str2 = iPCallShareCouponCardUI.f134216z + String.format("&rt=%s", Integer.valueOf(itemId));
                String str3 = iPCallShareCouponCardUI.f134213w;
                String str4 = iPCallShareCouponCardUI.f134214x;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallShareCouponCardUI", "onShareSnsEvent>title:%s,onShareSnsEvent>url:%s,onShareSnsEvent>content:%s,onShareSnsEvent>content:%s", str, str2, str3, str4);
                dVar.f448205c = 1;
                dVar.b();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 21L, 1L, true);
                Intent intent2 = new Intent();
                intent2.putExtra("Ksnsupload_type", 1);
                intent2.putExtra("need_result", false);
                boolean z16 = x8.f182599a;
                intent2.putExtra("Ksnsupload_title", str != null ? str : "");
                intent2.putExtra("Ksnsupload_imgurl", str4);
                intent2.putExtra("Ksnsupload_link", str2);
                String strA = nt0.k2.a("wechat_out");
                nt0.k2.d().c(strA, true).i("prePublishId", "wechat_out");
                intent2.putExtra("reportSessionId", strA);
                oq4.l.n(iPCallShareCouponCardUI, "sns", ".ui.SnsUploadUI", intent2, 1);
                i17 = 1;
                break;
            case 2:
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.putExtra("sms_body", string);
                intent3.setType("vnd.android-dir/mms-sms");
                if (x8.I0(iPCallShareCouponCardUI, intent3, true, false)) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent3);
                        Collections.reverse(arrayList);
                        ie0.a.d(iPCallShareCouponCardUI, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        iPCallShareCouponCardUI.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(iPCallShareCouponCardUI, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } catch (ActivityNotFoundException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponCardUI", "ActivityNotFoundException:" + e16, null);
                        i17 = 1;
                        co.a.makeText(iPCallShareCouponCardUI, R.string.igz, 1).show();
                        break;
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IPCallShareCouponCardUI", e17, "", new Object[0]);
                    }
                } else {
                    co.a.makeText(iPCallShareCouponCardUI, R.string.igz, 1).show();
                }
                i17 = 1;
                break;
            case 3:
                Intent intent4 = new Intent("android.intent.action.SEND");
                intent4.putExtra("android.intent.extra.SUBJECT", String.format(iPCallShareCouponCardUI.getString(R.string.g6_), nt0.w1.m()));
                intent4.putExtra("android.intent.extra.TEXT", string);
                intent4.setType("plain/text");
                Intent intentCreateChooser = Intent.createChooser(intent4, iPCallShareCouponCardUI.getString(R.string.g1v));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intentCreateChooser);
                Collections.reverse(arrayList2);
                ie0.a.d(iPCallShareCouponCardUI, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                iPCallShareCouponCardUI.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(iPCallShareCouponCardUI, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                i17 = 1;
                break;
            case 4:
                try {
                    Intent intent5 = new Intent();
                    intent5.setAction("android.intent.action.SEND");
                    intent5.putExtra("android.intent.extra.TEXT", string);
                    intent5.setType("text/plain");
                    intent5.setPackage("com.whatsapp");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent5);
                    Collections.reverse(arrayList3);
                    ie0.a.d(iPCallShareCouponCardUI, arrayList3.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    iPCallShareCouponCardUI.startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(iPCallShareCouponCardUI, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponCardUI", "go whatsapp error" + e18.getMessage(), null);
                }
                i17 = 1;
                break;
            case 5:
                if (iPCallShareCouponCardUI.f134205o.f259081b != null) {
                    iPCallShareCouponCardUI.L6(16, string, iPCallShareCouponCardUI.getString(R.string.g1x));
                } else {
                    tw4.e1.n(iPCallShareCouponCardUI.getContext(), R.string.j0_, R.string.f46545yv, new q4(iPCallShareCouponCardUI), new z3(iPCallShareCouponCardUI));
                }
                i17 = 1;
                break;
            case 6:
                if (nt0.w1.v()) {
                    iPCallShareCouponCardUI.L6(8, string, iPCallShareCouponCardUI.getString(R.string.g1t));
                } else {
                    tw4.e1.n(iPCallShareCouponCardUI.getContext(), R.string.iqx, R.string.f46545yv, new a4(iPCallShareCouponCardUI), new b4(iPCallShareCouponCardUI));
                }
                i17 = 1;
                break;
            case 7:
                try {
                    Intent intent6 = new Intent();
                    intent6.setAction("android.intent.action.SEND");
                    intent6.putExtra("android.intent.extra.TEXT", string);
                    intent6.setType("text/plain");
                    intent6.setPackage("com.facebook.orca");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intent6);
                    Collections.reverse(arrayList4);
                    ie0.a.d(iPCallShareCouponCardUI, arrayList4.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    iPCallShareCouponCardUI.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(iPCallShareCouponCardUI, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "handleShareId", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponCardUI", "go facebook msger error" + e19.getMessage(), null);
                }
                i17 = 1;
                break;
            case 8:
                com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, string, null);
                co.a.makeText(iPCallShareCouponCardUI, R.string.g4k, 0).show();
                i17 = 1;
                break;
            default:
                i17 = 1;
                break;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13340, -1, Integer.valueOf(i17), Integer.valueOf(itemId), -1, -1);
    }
}
