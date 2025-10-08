package uk4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.webview.luggage.g0;
import com.tencent.mm.plugin.webview.luggage.h0;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewSmileyGrid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewSmileyGrid f373942d;

    public x(WebViewSmileyGrid webViewSmileyGrid) {
        this.f373942d = webViewSmileyGrid;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String strD;
        g gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyGrid$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WebViewSmileyGrid webViewSmileyGrid = this.f373942d;
        if (i16 == webViewSmileyGrid.f177154d.f373943d.f177157g - 1) {
            b0 b0Var = webViewSmileyGrid.f177155e.f373918c;
            if (b0Var != null) {
                WebViewInputFooter webViewInputFooter = ((c) b0Var).f373915a;
                if (!webViewInputFooter.f177131s || (gVar = webViewInputFooter.f177120e) == null) {
                    MMEditText mMEditText = webViewInputFooter.f177127o;
                    if (mMEditText != null) {
                        mMEditText.r();
                    }
                } else {
                    h0 h0Var = (h0) gVar;
                    h0Var.f172183a.f443451i.c(new g0(h0Var, "[DELETE_EMOTION]"));
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyGrid$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int i17 = ((webViewSmileyGrid.f177157g - 1) * webViewSmileyGrid.f177158h) + i16;
        if (i17 >= webViewSmileyGrid.f177156f) {
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyGrid$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        c0 c0Var = webViewSmileyGrid.f177155e;
        b0 b0Var2 = c0Var.f373918c;
        if (b0Var2 != null) {
            d1 d1Var = (d1) c0Var.a();
            synchronized (d1Var.f182752c) {
                if (i17 >= 0) {
                    if (i17 < d1Var.f182752c.size()) {
                        SmileyPanelConfigInfo smileyPanelConfigInfo = (SmileyPanelConfigInfo) d1Var.f182752c.get(i17);
                        strD = smileyPanelConfigInfo != null ? d1Var.d(smileyPanelConfigInfo.field_key) : "";
                    }
                }
                m2.s("MicroMsg.MergerSmileyManager", "get text, error index", null);
                strD = "";
            }
            try {
                WebViewInputFooter webViewInputFooter2 = ((c) b0Var2).f373915a;
                if (webViewInputFooter2.f177131s) {
                    h0 h0Var2 = (h0) webViewInputFooter2.f177120e;
                    h0Var2.f172183a.f443451i.c(new g0(h0Var2, strD));
                } else {
                    webViewInputFooter2.f177127o.m(strD);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewInputFooter", "appendText, exp = %s", e16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyGrid$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
