package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class e extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f179978d;

    /* renamed from: e, reason: collision with root package name */
    public final int f179979e;

    /* renamed from: f, reason: collision with root package name */
    public final int f179980f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f179981g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f179982h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AppGrid f179983i;

    public e(AppGrid appGrid, Context context, List list, Map map, ArrayList arrayList) {
        this.f179983i = appGrid;
        ArrayList arrayList2 = new ArrayList();
        this.f179978d = arrayList2;
        this.f179981g = null;
        this.f179982h = false;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(list == null ? -1 : list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppGrid", "AppGridAdapter infoList size:%s ", objArr);
        arrayList2.clear();
        arrayList2.addAll(list);
        arrayList2.addAll(arrayList);
        this.f179981g = map;
        this.f179979e = com.tencent.mm.sdk.platformtools.j.d(context, 56.0f);
        this.f179980f = com.tencent.mm.sdk.platformtools.j.d(context, 53.3f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y yVarB = AppGrid.b((x) it.next());
            if (yVarB != null && !com.tencent.mm.sdk.platformtools.x8.K0(yVarB.f180332b)) {
                this.f179982h = true;
                return;
            }
        }
    }

    public final void a(d dVar, String str, String str2) {
        Map map = this.f179981g;
        if (map == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppGrid", "func[attachHarcodeServiceApp] harcodeServiceAppInfoMap null", null);
            return;
        }
        com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) map.get(str);
        if (mVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppGrid", "func[attachHarcodeServiceApp] info null", null);
            return;
        }
        ht4.e0 e0Var = com.tencent.mm.pluginsdk.model.app.m.Y1;
        if ("wxce6f23b478a3a2a2".equals(mVar.field_appId)) {
            dVar.f179958g.setImageResource(R.raw.panel_icon_transfer);
        } else if ("wx6fa7e3bab7e15415".equals(mVar.field_appId)) {
            dVar.f179958g.setImageResource(R.raw.panel_icon_luckymoney);
        } else if ("wx7302cee7c7d6d7d6".equals(mVar.field_appId)) {
            dVar.f179958g.setImageResource(R.raw.panel_icon_card);
        } else if ("wx3cc22b542de028d4".equals(mVar.field_appId)) {
            dVar.f179958g.setImageResource(R.raw.panel_icon_aa);
        } else {
            dVar.f179958g.setImageResource(R.drawable.bvu);
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str2);
        AppGrid appGrid = this.f179983i;
        if (zK0) {
            dVar.f179956e.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ya(appGrid.f179628e, mVar));
        } else {
            TextView textView = dVar.f179956e;
            Context context = appGrid.f179628e;
            if (context != null) {
                String strL = com.tencent.mm.pluginsdk.model.app.w.l(context);
                String str3 = strL.equalsIgnoreCase("zh_CN") ? mVar.field_appName : null;
                if (strL.equalsIgnoreCase("en")) {
                    str3 = com.tencent.mm.sdk.platformtools.x8.K0(mVar.field_appName_en) ? mVar.field_appName : mVar.field_appName_en;
                }
                if (strL.equalsIgnoreCase("zh_TW") || strL.equalsIgnoreCase("zh_HK")) {
                    if (strL.equalsIgnoreCase("zh_HK")) {
                        str3 = com.tencent.mm.sdk.platformtools.x8.K0(mVar.field_appName_hk) ? mVar.field_appName_tw : mVar.field_appName_hk;
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                        str3 = com.tencent.mm.sdk.platformtools.x8.K0(mVar.field_appName_tw) ? mVar.field_appName : mVar.field_appName_tw;
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    str2 = str3;
                }
            }
            textView.setText(str2);
        }
        if (mVar.O0()) {
            if ((mVar.field_serviceAppInfoFlag & 2) != 0) {
                if (appGrid.f179635o == null) {
                    appGrid.f179635o = appGrid.f179628e.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
                }
                if (appGrid.f179635o.getBoolean("SP_KEY_SERVICE_APP_PREFIX_" + mVar.field_appId, true)) {
                    dVar.f179960i.setVisibility(0);
                }
            }
        }
        if ("wxce6f23b478a3a2a2".equals(mVar.field_appId)) {
            int iIntValue = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (iIntValue <= 1) {
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.P1(((String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REMITTANCE_STRING_SYNC, "")).split(";")).contains(iIntValue + "")) {
                return;
            }
            dVar.f179960i.setVisibility(0);
            return;
        }
        if ("wx6fa7e3bab7e15415".equals(mVar.field_appId)) {
            int iIntValue2 = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (iIntValue2 <= 1) {
                dVar.f179960i.setVisibility(8);
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.P1(((String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_STRING_SYNC, "")).split(";")).contains(iIntValue2 + "")) {
                return;
            }
            dVar.f179960i.setVisibility(0);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.pluginsdk.model.app.m getItem(int i16) {
        AppGrid appGrid = this.f179983i;
        int i17 = appGrid.f179633m;
        if (i16 < i17 && appGrid.f179632i == 0) {
            return null;
        }
        int i18 = appGrid.f179632i;
        int i19 = appGrid.f179630g;
        if ((i18 * i19) + i16 < i17) {
            return null;
        }
        int i26 = (i16 - i17) + (i18 * i19);
        List list = this.f179978d;
        if (i26 >= ((ArrayList) list).size()) {
            return null;
        }
        return (com.tencent.mm.pluginsdk.model.app.m) ((ArrayList) list).get((i16 - appGrid.f179633m) + (appGrid.f179632i * appGrid.f179630g));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        AppGrid appGrid = this.f179983i;
        int i16 = appGrid.f179632i;
        return i16 == appGrid.f179631h + (-1) ? appGrid.f179629f - (i16 * appGrid.f179630g) : appGrid.f179630g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x048b  */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v94 */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r26, android.view.View r27, android.view.ViewGroup r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.e.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
