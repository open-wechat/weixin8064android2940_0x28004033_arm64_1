package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public class k1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppListUI f135774d;

    public k1(WxaLiteAppListUI wxaLiteAppListUI) {
        this.f135774d = wxaLiteAppListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WxaLiteAppListUI wxaLiteAppListUI = this.f135774d;
        WxaLiteAppInfo item = wxaLiteAppListUI.f135693g.getItem(i16);
        if (item != null) {
            Bundle bundle = new Bundle();
            bundle.putString("appId", item.appId);
            if (item.appId.equals("TestFragment")) {
                Intent intent = new Intent(wxaLiteAppListUI.getContext(), (Class<?>) WxaLiteAppTestFragmentUI.class);
                AppCompatActivity context = wxaLiteAppListUI.getContext();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$4", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$4", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (item.appId.equals("widget\u6d4b\u8bd5")) {
                kotlinx.coroutines.x0 x0Var = com.tencent.mm.plugin.lite.v.f135845a;
                AppCompatActivity context2 = wxaLiteAppListUI.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                kotlinx.coroutines.l.d(com.tencent.mm.plugin.lite.v.f135845a, null, null, new com.tencent.mm.plugin.lite.u("wxalite57af7e6c7eea13b5e789762aecade923", context2, null), 3, null);
            } else if (LiteAppCenter.LITE_APP_BASE_LIB.equals(item.appId)) {
                co.a.makeText(wxaLiteAppListUI.getContext(), "Is Base Lib ", 0).show();
            } else {
                if (item.appId.equals("wxalite9f49cc96fb30017059f65139fee9f535")) {
                    bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
                }
                com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
                sVar.d(new h1(this));
                sVar.f135536d = new i1(this, sVar);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(a3.f181960a, bundle, true, false, sVar, new j1(this));
            }
        } else {
            Map map = WxaLiteAppListUI.f135690n;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
