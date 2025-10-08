package bh3;

import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.plugin.qqmail.ui.EmbedWebView;

/* loaded from: classes6.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmbedWebView f16030d;

    public j1(EmbedWebView embedWebView) {
        this.f16030d = embedWebView;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        EmbedWebView embedWebView = this.f16030d;
        View view2 = (View) embedWebView.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null || !(view instanceof ScrollView)) {
            return;
        }
        embedWebView.G = true;
        view.setOnTouchListener(new i1(this));
    }
}
