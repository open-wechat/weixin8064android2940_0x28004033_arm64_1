package uk4;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewSmileyGrid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public class y extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewSmileyGrid f373943d;

    public y(WebViewSmileyGrid webViewSmileyGrid, x xVar) {
        this.f373943d = webViewSmileyGrid;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f373943d.f177157g;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        z zVar;
        Drawable drawableC = null;
        WebViewSmileyGrid webViewSmileyGrid = this.f373943d;
        if (view == null || view.getTag() == null) {
            view = ad.b(webViewSmileyGrid.getContext()).inflate(R.layout.d_1, (ViewGroup) null);
            view.setLayoutParams(new AbsListView.LayoutParams(-1, ((webViewSmileyGrid.f177155e.f373919d - is4.a.h(webViewSmileyGrid.getContext(), R.dimen.f36688hq)) - is4.a.h(webViewSmileyGrid.getContext(), R.dimen.f37195w9)) / webViewSmileyGrid.f177160m));
            zVar = new z(view);
            view.setTag(zVar);
        } else {
            zVar = (z) view.getTag();
        }
        int i17 = webViewSmileyGrid.f177157g;
        if (i16 == i17 - 1) {
            zVar.f373944a.setImageResource(R.drawable.f38151r0);
            zVar.f373944a.setContentDescription(webViewSmileyGrid.getContext().getString(R.string.bof));
        } else {
            int i18 = ((i17 - 1) * webViewSmileyGrid.f177158h) + i16;
            if (i18 > webViewSmileyGrid.f177156f - 1) {
                zVar.f373944a.setImageDrawable(null);
            } else {
                d1 d1Var = (d1) webViewSmileyGrid.f177155e.a();
                SparseArray sparseArray = d1Var.f182753d;
                if (sparseArray == null) {
                    m2.j("MicroMsg.MergerSmileyManager", "getSmileyDrawable smiley panel map is null.", null);
                } else {
                    SmileyPanelConfigInfo smileyPanelConfigInfo = (SmileyPanelConfigInfo) sparseArray.get(i18);
                    if (smileyPanelConfigInfo == null) {
                        m2.j("MicroMsg.MergerSmileyManager", "getSmileyDrawable smiley info is null.", null);
                    } else {
                        drawableC = d1Var.c(smileyPanelConfigInfo.field_key);
                    }
                }
                zVar.f373944a.setImageDrawable(drawableC);
            }
        }
        return view;
    }
}
