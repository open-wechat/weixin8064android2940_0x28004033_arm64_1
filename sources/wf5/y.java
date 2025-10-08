package wf5;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.MutableContextWrapper;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.xweb.WebView;
import com.tencent.xweb.t0;
import com.tencent.xweb.u0;
import com.tencent.xwebsdk.R;
import gg5.b1;
import gg5.e1;
import gg5.w3;
import gg5.x3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes6.dex */
public class y implements l {

    /* renamed from: a */
    public Context f391834a;

    /* renamed from: b */
    public final ViewGroup f391835b;

    /* renamed from: c */
    public final WebView f391836c;

    /* renamed from: d */
    public k f391837d;

    /* renamed from: e */
    public TextView f391838e;

    /* renamed from: f */
    public TextView f391839f;

    /* renamed from: g */
    public View f391840g;

    /* renamed from: h */
    public ViewPager f391841h;

    /* renamed from: i */
    public Button f391842i;

    public y(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        this.f391838e = null;
        this.f391839f = null;
        this.f391840g = null;
        this.f391841h = null;
        this.f391842i = null;
        this.f391834a = context;
        this.f391835b = viewGroup;
        this.f391836c = null;
        f();
    }

    @Override // wf5.l
    public void a() {
        u0 u0Var = t0.f204586a;
        if (!x3.f().getBoolean("bShowSavePage", false)) {
            w3.f("XWebDebugView", "refreshSavePageView, show save page is disabled");
            Button button = this.f391842i;
            if (button != null) {
                button.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f391836c == null) {
            Button button2 = this.f391842i;
            if (button2 != null) {
                button2.setVisibility(8);
                return;
            }
            return;
        }
        Button button3 = this.f391842i;
        if (button3 != null) {
            button3.setVisibility(0);
            return;
        }
        Button button4 = new Button(getContext());
        this.f391842i = button4;
        button4.setText("\u4fdd\u5b58\u9875\u9762");
        this.f391842i.setOnClickListener(new e0(this));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        this.f391835b.addView(this.f391842i, layoutParams);
    }

    @Override // wf5.l
    public void b() {
        TextView textView = this.f391839f;
        if (textView != null) {
            textView.setVisibility(0);
            return;
        }
        TextView textView2 = new TextView(getContext());
        this.f391839f = textView2;
        textView2.setTextColor(-16777216);
        this.f391839f.setBackgroundColor(-1);
        StringBuilder sb6 = new StringBuilder();
        WebView webView = this.f391836c;
        sb6.append(x.c(webView));
        sb6.append("\n");
        sb6.append(x.b(webView));
        sb6.append("\n");
        sb6.append(u.d());
        String string = sb6.toString();
        this.f391839f.setText(string);
        this.f391839f.setOnLongClickListener(new h0(this, string));
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(this.f391839f);
        this.f391835b.addView(scrollView);
    }

    @Override // wf5.l
    public void c() {
        u0 u0Var = t0.f204586a;
        if (!x3.f().getBoolean("bShowVersion", false)) {
            w3.f("XWebDebugView", "refreshVersionView, show version is disabled");
            TextView textView = this.f391838e;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        WebView webView = this.f391836c;
        if (webView == null) {
            TextView textView2 = this.f391838e;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.f391838e;
        if (textView3 != null) {
            textView3.setVisibility(0);
            return;
        }
        this.f391838e = new TextView(getContext());
        this.f391838e.setText(x.c(webView));
        this.f391838e.setOnLongClickListener(new g0(this));
        this.f391835b.addView(this.f391838e);
    }

    @Override // wf5.l
    public boolean d(String str) {
        w3.f("XWebDebugView", "onInterceptTestUrl, url:" + str);
        Bundle bundle = new Bundle();
        bundle.putInt(oa.b.SOURCE, 1);
        bundle.putString("command", str);
        a aVarB = e1.b(bundle, this);
        return aVarB.f391781a && h(getContext(), aVarB);
    }

    @Override // wf5.l
    public void e(final ValueCallback valueCallback) {
        try {
            new AlertDialog.Builder(getContext()).setTitle("\u6743\u9650\u8bf7\u6c42").setMessage("\u662f\u5426\u6253\u5f00\u5fae\u4fe1\u6d4f\u89c8\u5668\u8c03\u8bd5\u80fd\u529b\uff1f").setPositiveButton("\u786e\u5b9a", new DialogInterface.OnClickListener() { // from class: wf5.y$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    u0 u0Var = t0.f204586a;
                    x3.f().edit().putBoolean("bEnableOpenDebugURL", true).commit();
                    x3.f().edit().putLong("bEnableOpenDebugURLDate", System.currentTimeMillis()).commit();
                    ValueCallback valueCallback2 = valueCallback;
                    if (valueCallback2 != null) {
                        valueCallback2.onReceiveValue(Boolean.TRUE);
                    }
                }
            }).setNegativeButton("\u53d6\u6d88", new DialogInterface.OnClickListener() { // from class: wf5.y$$b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    u0 u0Var = t0.f204586a;
                    x3.f().edit().putBoolean("bEnableOpenDebugURL", false).commit();
                    ValueCallback valueCallback2 = valueCallback;
                    if (valueCallback2 != null) {
                        valueCallback2.onReceiveValue(Boolean.FALSE);
                    }
                }
            }).show();
        } catch (Exception e16) {
            w3.f("XWebDebugView", "showAuthDialog failed." + e16.getMessage());
        }
    }

    @Override // wf5.l
    public void f() throws Resources.NotFoundException {
        View view = this.f391840g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/xweb/debug/XWebDebugView", "refreshDebugView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/xweb/debug/XWebDebugView", "refreshDebugView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Context context = this.f391834a;
        boolean z16 = context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() instanceof AppCompatActivity : context instanceof AppCompatActivity;
        w3.f("XWebDebugView", "refreshDebugView, context:" + this.f391834a + ", isAppCompatActivity:" + z16 + ", appCompatActivity:" + j());
        if (!z16) {
            Toast.makeText(this.f391834a, "\u5f53\u524d\u754c\u9762\u4e0d\u652f\u6301\u663e\u793a\u8c03\u8bd5\u7ec4\u4ef6", 0).show();
            return;
        }
        View viewInflate = View.inflate(this.f391834a, R.layout.xweb_debug_view, null);
        this.f391840g = viewInflate;
        this.f391835b.addView(viewInflate);
        this.f391841h = (ViewPager) this.f391840g.findViewById(R.id.view_pager);
        AppCompatActivity appCompatActivityJ = j();
        Objects.requireNonNull(appCompatActivityJ);
        this.f391841h.setAdapter(new d(appCompatActivityJ.getSupportFragmentManager(), this));
        ((TabLayout) this.f391840g.findViewById(R.id.tab_layout)).setupWithViewPager(this.f391841h);
        ((Button) this.f391840g.findViewById(R.id.button_close_debug)).setOnClickListener(new f0(this));
    }

    @Override // wf5.l
    public void g() {
        u0 u0Var = t0.f204586a;
        if (!x3.f().getBoolean("bShowFps", false)) {
            w3.f("XWebDebugView", "refreshFpsView, show fps is disabled");
            return;
        }
        WebView webView = this.f391836c;
        if (webView != null) {
            webView.evaluateJavascript(b1.d(getContext(), "xweb_show_fps.js"), new b0(this));
        }
    }

    @Override // wf5.l
    public Context getContext() {
        WebView webView = this.f391836c;
        if (webView != null) {
            this.f391834a = webView.getContext();
            AppCompatActivity appCompatActivityJ = j();
            if (appCompatActivityJ != null) {
                this.f391834a = appCompatActivityJ;
                return appCompatActivityJ;
            }
        }
        return this.f391834a;
    }

    @Override // wf5.l
    public WebView getWebView() {
        return this.f391836c;
    }

    @Override // wf5.l
    public boolean h(Context context, a aVar) {
        if (!aVar.f391781a) {
            Toast.makeText(context, "\u6267\u884c\u5931\u8d25", 0).show();
            return false;
        }
        if (aVar.f391782b) {
            new AlertDialog.Builder(getContext()).setTitle("\u6267\u884c\u6210\u529f").setMessage("\u90e8\u5206\u914d\u7f6e\u9700\u91cd\u542f\u751f\u6548\uff0c\u8bf7\u786e\u8ba4\u662f\u5426\u7acb\u5373\u91cd\u542f?").setPositiveButton("\u786e\u5b9a", new a0(this, context)).setNegativeButton("\u53d6\u6d88", new z(this)).show();
            return true;
        }
        Toast.makeText(context, "\u6267\u884c\u6210\u529f", 0).show();
        return true;
    }

    @Override // wf5.l
    public boolean i(String str) {
        HashSet hashSet = e1.f246911a;
        if (str == null) {
            return false;
        }
        return str.startsWith("https://debugxweb.qq.com") || str.startsWith("http://debugxweb.qq.com");
    }

    public AppCompatActivity j() {
        Context context = this.f391834a;
        if (!(context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() instanceof AppCompatActivity : context instanceof AppCompatActivity)) {
            return null;
        }
        Context context2 = this.f391834a;
        return context2 instanceof MutableContextWrapper ? (AppCompatActivity) ((MutableContextWrapper) context2).getBaseContext() : (AppCompatActivity) context2;
    }

    public y(WebView webView) throws Resources.NotFoundException {
        this.f391838e = null;
        this.f391839f = null;
        this.f391840g = null;
        this.f391841h = null;
        this.f391842i = null;
        this.f391836c = webView;
        this.f391834a = webView.getContext();
        this.f391835b = webView.getTopView();
        if (webView != null) {
            c();
            g();
            a();
            return;
        }
        f();
    }
}
