package com.tencent.mm.plugin.card.ui.v3;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.t4;
import wq4.fr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class t1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f89997e;

    public t1(VipCardListUI vipCardListUI, List list) {
        this.f89996d = vipCardListUI;
        this.f89997e = list;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        fr frVar = (fr) this.f89997e.get(i16);
        int i17 = VipCardListUI.T;
        VipCardListUI vipCardListUI = this.f89996d;
        vipCardListUI.getClass();
        if (frVar != null) {
            int i18 = frVar.f399315e;
            if (i18 == 1) {
                String str2 = frVar.f399316f;
                if (str2 != null) {
                    um1.d.j(vipCardListUI, str2, 0);
                    return;
                }
                return;
            }
            if (i18 == 2) {
                qr qrVar = frVar.f399317g;
                if (qrVar != null) {
                    um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                    return;
                }
                return;
            }
            if (i18 == 3 && (str = frVar.f399318h) != null && kotlin.jvm.internal.o.b(str, "weixin://mktcard/membercardhistory")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 2);
                String str3 = frVar.f399314d;
                m2.j(vipCardListUI.f89889m, "go to vip history card list", null);
                Intent intent = new Intent(vipCardListUI.getContext(), (Class<?>) HistoryCardListUI.class);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
                intent.putExtra("card_type", 3);
                AppCompatActivity context = vipCardListUI.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v3/VipCardListUI", "gotoVipHistoryCardListUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI", "gotoVipHistoryCardListUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }
}
