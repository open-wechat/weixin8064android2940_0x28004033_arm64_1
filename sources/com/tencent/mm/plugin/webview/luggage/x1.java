package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.webview.RepairerConfigThirdPartyDisclaimer;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class x1 extends w1 {

    /* renamed from: u, reason: collision with root package name */
    public final View f172647u;

    /* renamed from: v, reason: collision with root package name */
    public final View f172648v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f172649w;

    public x1(Context context, View view) {
        super(context);
        this.f172647u = view;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d9x, (ViewGroup) this, false);
        this.f172648v = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setBackgroundResource(R.color.aak);
        f(viewInflate, view);
        this.f172649w = (TextView) viewInflate.findViewById(R.id.pip);
    }

    public void g() {
        setPullDownEnabled(false);
        View view = this.f172648v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "setTransparent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "setTransparent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f172647u.setBackgroundColor(0);
        setBackgroundColor(0);
    }

    public void setBgColor(int i16) {
        ((ViewGroup) this.f172648v.getParent()).setBackgroundColor(i16);
    }

    public void setCurrentUrl(String str) {
        if (x8.K0(str)) {
            this.f172649w.setVisibility(8);
            return;
        }
        String host = Uri.parse(str).getHost();
        if (x8.K0(host) || qy1.d.g().c(new RepairerConfigThirdPartyDisclaimer()) == 1) {
            this.f172649w.setVisibility(8);
            return;
        }
        String string = getContext().getString(R.string.l6m, host);
        this.f172649w.setVisibility(0);
        this.f172649w.setText(string);
    }

    public void setPullDownViewVisibility(int i16) {
        View view = this.f172648v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "setPullDownViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/luggage/LuggagePullDownWebView", "setPullDownViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
