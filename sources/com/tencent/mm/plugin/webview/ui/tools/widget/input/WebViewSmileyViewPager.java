package com.tencent.mm.plugin.webview.ui.tools.widget.input;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.ui.base.CustomViewPager;
import eo.h;
import uk4.a0;
import uk4.c0;
import uk4.d0;
import uk4.e0;

/* loaded from: classes13.dex */
public class WebViewSmileyViewPager extends CustomViewPager {

    /* renamed from: d, reason: collision with root package name */
    public int f177170d;

    /* renamed from: e, reason: collision with root package name */
    public int f177171e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f177172f;

    /* renamed from: g, reason: collision with root package name */
    public d0 f177173g;

    public WebViewSmileyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177170d = 0;
        this.f177171e = 0;
        if (h.c(9)) {
            setOverScrollMode(2);
        }
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        super.onSizeChanged(i16, i17, i18, i19);
        c0 c0Var = this.f177172f;
        if (c0Var != null && (((i16 > 0 && i18 != i16) || (i17 > 0 && i19 != i17)) && ((i17 > 0 && i17 != this.f177170d) || (i16 > 0 && i16 != this.f177171e)))) {
            c0Var.f373919d = i17;
            c0Var.f373920e = i16;
            d0 d0Var = this.f177173g;
            if (d0Var != null) {
                WebViewSmileyPanel webViewSmileyPanel = (WebViewSmileyPanel) d0Var;
                if (webViewSmileyPanel.f177167i != null) {
                    webViewSmileyPanel.f177164f.f373921f = d2.j(webViewSmileyPanel.getContext());
                    e0 e0Var = (e0) webViewSmileyPanel.f177167i.getAdapter();
                    if (e0Var != null) {
                        e0Var.f373924d.clear();
                        e0Var.f373925e = webViewSmileyPanel.f177164f;
                        e0Var.notifyDataSetChanged();
                    } else {
                        e0 e0Var2 = new e0();
                        e0Var2.f373925e = webViewSmileyPanel.f177164f;
                        webViewSmileyPanel.f177167i.setAdapter(e0Var2);
                    }
                    webViewSmileyPanel.f177167i.post(new a0(webViewSmileyPanel));
                }
            }
        }
        if (i17 > 0) {
            this.f177170d = i17;
        }
        if (i16 > 0) {
            this.f177171e = i16;
        }
    }

    public void setOnSizeChangedListener(d0 d0Var) {
        this.f177173g = d0Var;
    }

    public void setPanelManager(c0 c0Var) {
        this.f177172f = c0Var;
    }
}
