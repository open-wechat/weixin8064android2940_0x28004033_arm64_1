package com.tencent.xweb.pinus.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeProvider;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.tencent.xweb.n2;
import gg5.j0;
import j61.q0;
import java.util.Map;

/* loaded from: classes6.dex */
public class d0 implements WebViewInterface {
    public j0 A;
    public j0 A1;
    public j0 B;
    public j0 B1;
    public j0 C;
    public j0 C1;
    public j0 D;
    public j0 D1;
    public j0 E;
    public j0 E1;
    public j0 F;
    public j0 F1;
    public j0 G;
    public j0 G1;
    public j0 H;
    public j0 H1;
    public j0 I;
    public j0 I1;

    /* renamed from: J, reason: collision with root package name */
    public j0 f204373J;
    public j0 J1;
    public j0 K;
    public j0 K1;
    public j0 L;
    public j0 L1;
    public j0 M;
    public j0 M1;
    public j0 N;
    public j0 N1;
    public j0 O1;
    public j0 P;
    public j0 P1;
    public j0 Q;
    public j0 Q1;
    public j0 R;
    public j0 R1;
    public j0 S;
    public j0 S1;
    public j0 T;
    public j0 T1;
    public j0 U;
    public j0 U1;
    public j0 V;
    public j0 V1;
    public j0 W;
    public j0 W1;
    public j0 X;
    public j0 X1;
    public j0 Y;
    public j0 Y1;
    public j0 Z;
    public j0 Z1;

    /* renamed from: a2, reason: collision with root package name */
    public j0 f204374a2;

    /* renamed from: b2, reason: collision with root package name */
    public j0 f204375b2;

    /* renamed from: c2, reason: collision with root package name */
    public j0 f204376c2;

    /* renamed from: d, reason: collision with root package name */
    public final Object f204377d;

    /* renamed from: d2, reason: collision with root package name */
    public j0 f204378d2;

    /* renamed from: e, reason: collision with root package name */
    public j0 f204379e;

    /* renamed from: e2, reason: collision with root package name */
    public j0 f204380e2;

    /* renamed from: f, reason: collision with root package name */
    public j0 f204381f;

    /* renamed from: f2, reason: collision with root package name */
    public j0 f204382f2;

    /* renamed from: g, reason: collision with root package name */
    public j0 f204383g;

    /* renamed from: g2, reason: collision with root package name */
    public j0 f204384g2;

    /* renamed from: h, reason: collision with root package name */
    public j0 f204385h;

    /* renamed from: h2, reason: collision with root package name */
    public j0 f204386h2;

    /* renamed from: i, reason: collision with root package name */
    public j0 f204387i;

    /* renamed from: i2, reason: collision with root package name */
    public j0 f204388i2;

    /* renamed from: j2, reason: collision with root package name */
    public j0 f204389j2;

    /* renamed from: k2, reason: collision with root package name */
    public j0 f204390k2;

    /* renamed from: l1, reason: collision with root package name */
    public j0 f204391l1;

    /* renamed from: l2, reason: collision with root package name */
    public j0 f204392l2;

    /* renamed from: m, reason: collision with root package name */
    public j0 f204393m;

    /* renamed from: m2, reason: collision with root package name */
    public j0 f204394m2;

    /* renamed from: n, reason: collision with root package name */
    public j0 f204395n;

    /* renamed from: n2, reason: collision with root package name */
    public j0 f204396n2;

    /* renamed from: o, reason: collision with root package name */
    public j0 f204397o;

    /* renamed from: o2, reason: collision with root package name */
    public j0 f204398o2;

    /* renamed from: p, reason: collision with root package name */
    public j0 f204399p;

    /* renamed from: p0, reason: collision with root package name */
    public j0 f204400p0;

    /* renamed from: p1, reason: collision with root package name */
    public j0 f204401p1;

    /* renamed from: p2, reason: collision with root package name */
    public j0 f204402p2;

    /* renamed from: q, reason: collision with root package name */
    public j0 f204403q;

    /* renamed from: q1, reason: collision with root package name */
    public j0 f204404q1;

    /* renamed from: q2, reason: collision with root package name */
    public j0 f204405q2;

    /* renamed from: r, reason: collision with root package name */
    public j0 f204406r;

    /* renamed from: r1, reason: collision with root package name */
    public j0 f204407r1;

    /* renamed from: r2, reason: collision with root package name */
    public j0 f204408r2;

    /* renamed from: s, reason: collision with root package name */
    public j0 f204409s;

    /* renamed from: s1, reason: collision with root package name */
    public j0 f204410s1;

    /* renamed from: s2, reason: collision with root package name */
    public j0 f204411s2;

    /* renamed from: t, reason: collision with root package name */
    public j0 f204412t;

    /* renamed from: t1, reason: collision with root package name */
    public j0 f204413t1;

    /* renamed from: t2, reason: collision with root package name */
    public j0 f204414t2;

    /* renamed from: u, reason: collision with root package name */
    public j0 f204415u;

    /* renamed from: u1, reason: collision with root package name */
    public j0 f204416u1;

    /* renamed from: u2, reason: collision with root package name */
    public j0 f204417u2;

    /* renamed from: v, reason: collision with root package name */
    public j0 f204418v;

    /* renamed from: v1, reason: collision with root package name */
    public j0 f204419v1;

    /* renamed from: v2, reason: collision with root package name */
    public j0 f204420v2;

    /* renamed from: w, reason: collision with root package name */
    public j0 f204421w;

    /* renamed from: w1, reason: collision with root package name */
    public j0 f204422w1;

    /* renamed from: x, reason: collision with root package name */
    public j0 f204423x;

    /* renamed from: x0, reason: collision with root package name */
    public j0 f204424x0;

    /* renamed from: x1, reason: collision with root package name */
    public j0 f204425x1;

    /* renamed from: y, reason: collision with root package name */
    public j0 f204426y;

    /* renamed from: y0, reason: collision with root package name */
    public j0 f204427y0;

    /* renamed from: y1, reason: collision with root package name */
    public j0 f204428y1;

    /* renamed from: z, reason: collision with root package name */
    public j0 f204429z;

    /* renamed from: z1, reason: collision with root package name */
    public j0 f204430z1;

    public d0(Object obj) {
        this.f204377d = obj;
    }

    public final synchronized j0 a() {
        j0 j0Var;
        j0Var = this.f204426y;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "addDocumentStartJavaScript", String.class, String[].class);
            this.f204426y = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int addDocumentStartJavaScript(String str, String[] strArr) {
        try {
            return ((Integer) a().b(str, strArr)).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void addJavascriptInterface(Object obj, String str) {
        try {
            b().b(obj, str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 b() {
        j0 j0Var;
        j0Var = this.f204379e;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "addJavascriptInterface", Object.class, String.class);
            this.f204379e = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 c() {
        j0 j0Var;
        j0Var = this.f204417u2;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "captureLongScreenshot", Rect.class, ValueCallback.class);
            this.f204417u2 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean canGoBack() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204381f;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "canGoBack", new Class[0]);
                    this.f204381f = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean canGoBackOrForward(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204383g;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "canGoBackOrForward", Integer.TYPE);
                    this.f204383g = j0Var;
                }
            }
            return ((Boolean) j0Var.b(Integer.valueOf(i16))).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean canGoForward() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204385h;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "canGoForward", new Class[0]);
                    this.f204385h = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void captureLongScreenshot(Rect rect, ValueCallback valueCallback) {
        try {
            c().b(rect, valueCallback);
        } catch (Exception unused) {
            valueCallback.onReceiveValue(new n2(-1));
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearCache(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204387i;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearCache", Boolean.TYPE);
                    this.f204387i = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearFormData() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204393m;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearFormData", new Class[0]);
                    this.f204393m = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearHistory() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204395n;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearHistory", new Class[0]);
                    this.f204395n = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearMatches() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204399p;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearMatches", new Class[0]);
                    this.f204399p = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearSslPreferences() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204403q;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearSslPreferences", new Class[0]);
                    this.f204403q = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearView() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204406r;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "clearView", new Class[0]);
                    this.f204406r = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public WebBackForwardList copyBackForwardList() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204409s;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "copyBackForwardList", new Class[0]);
                    this.f204409s = j0Var;
                }
            }
            return (WebBackForwardList) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204412t;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "createPrintDocumentAdapter", String.class);
                    this.f204412t = j0Var;
                }
            }
            return (PrintDocumentAdapter) j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final synchronized j0 d() {
        j0 j0Var;
        j0Var = this.f204423x;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "evaluateJavascript", String.class, ValueCallback.class);
            this.f204423x = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void destroy() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204415u;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "destroy", new Class[0]);
                    this.f204415u = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204418v;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "dispatchKeyEvent", KeyEvent.class);
                    this.f204418v = j0Var;
                }
            }
            return ((Boolean) j0Var.b(keyEvent)).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void documentHasImages(Message message) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204421w;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "documentHasImages", Message.class);
                    this.f204421w = j0Var;
                }
            }
            j0Var.b(message);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 e() {
        j0 j0Var;
        j0Var = this.V1;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "getImageBitmapToFile", String.class, String.class, String.class, Object.class);
            this.V1 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        try {
            d().b(str, valueCallback);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 f() {
        j0 j0Var;
        j0Var = this.f204420v2;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "getImageFromDiskCache", String.class, ValueCallback.class);
            this.f204420v2 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void findAllAsync(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.A;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "findAllAsync", String.class);
                    this.A = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void findNext(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.B;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "findNext", Boolean.TYPE);
                    this.B = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void flingScroll(int i16, int i17) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.C;
                if (j0Var == null) {
                    Object obj = this.f204377d;
                    Class cls = Integer.TYPE;
                    j0Var = new j0(obj, "flingScroll", cls, cls);
                    this.C = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 g() {
        j0 j0Var;
        j0Var = this.V;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "loadData", String.class, String.class, String.class);
            this.V = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.E;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getAccessibilityNodeProvider", new Class[0]);
                    this.E = j0Var;
                }
            }
            return (AccessibilityNodeProvider) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public SslCertificate getCertificate() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.F;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getCertificate", new Class[0]);
                    this.F = j0Var;
                }
            }
            return (SslCertificate) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int getContentHeight() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.G;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getContentHeight", new Class[0]);
                    this.G = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public ViewGroup getContentView() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.M1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getContentView", new Class[0]);
                    this.M1 = j0Var;
                }
            }
            return (ViewGroup) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public Bitmap getFavicon() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.H;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getFavicon", new Class[0]);
                    this.H = j0Var;
                }
            }
            return (Bitmap) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public Object getHitTestResultInner() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.I;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getHitTestResultInner", new Class[0]);
                    this.I = j0Var;
                }
            }
            return j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean getImageBitmapToFile(String str, String str2, String str3, Object obj) {
        try {
            return ((Boolean) e().b(str, str2, str3, obj)).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void getImageFromDiskCache(String str, ValueCallback valueCallback) {
        try {
            f().b(str, valueCallback);
        } catch (Exception unused) {
            valueCallback.onReceiveValue(null);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public String getOriginalUrl() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204373J;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getOriginalUrl", new Class[0]);
                    this.f204373J = j0Var;
                }
            }
            return (String) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int getProgress() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.K;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getProgress", new Class[0]);
                    this.K = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public float getScale() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.L;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getScale", new Class[0]);
                    this.L = j0Var;
                }
            }
            return ((Float) j0Var.b(new Object[0])).floatValue();
        } catch (UnsupportedOperationException unused) {
            return 0.0f;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public Object getSettingsInner() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.M;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getSettingsInner", new Class[0]);
                    this.M = j0Var;
                }
            }
            return j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean getSnapshotFromBrowser(ValueCallback valueCallback) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204414t2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getSnapshotFromBrowser", ValueCallback.class);
                    this.f204414t2 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(valueCallback)).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public String getTitle() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.N;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getTitle", new Class[0]);
                    this.N = j0Var;
                }
            }
            return (String) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void getTranslateSampleString(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204380e2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getTranslateSampleString", Integer.TYPE);
                    this.f204380e2 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public String getUrl() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.P;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getUrl", new Class[0]);
                    this.P = j0Var;
                }
            }
            return (String) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public Object getXWebVirtualTextureContentView() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204408r2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "getXWebVirtualTextureContentView", new Class[0]);
                    this.f204408r2 = j0Var;
                }
            }
            return j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void goBack() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Q;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "goBack", new Class[0]);
                    this.Q = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void goBackOrForward(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.R;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "goBackOrForward", Integer.TYPE);
                    this.R = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void goForward() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.S;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "goForward", new Class[0]);
                    this.S = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 h() {
        j0 j0Var;
        j0Var = this.W;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "loadDataWithBaseURL", String.class, String.class, String.class, String.class, String.class);
            this.W = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 i() {
        j0 j0Var;
        j0Var = this.Y;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "loadUrl", String.class, Map.class);
            this.Y = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void invokeZoomPicker() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.T;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "invokeZoomPicker", new Class[0]);
                    this.T = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean isPrivateBrowsingEnabled() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.U;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "isPrivateBrowsingEnabled", new Class[0]);
                    this.U = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    public final synchronized j0 j() {
        j0 j0Var;
        j0Var = this.T1;
        if (j0Var == null) {
            Object obj = this.f204377d;
            Class cls = Boolean.TYPE;
            j0Var = new j0(obj, "onExtendInputKeyboardHeightChanged", cls, Integer.TYPE, cls);
            this.T1 = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 k() {
        j0 j0Var;
        j0Var = this.R1;
        if (j0Var == null) {
            Object obj = this.f204377d;
            Class cls = Boolean.TYPE;
            j0Var = new j0(obj, "onExtendTextAreaKeyboardHeightChanged", cls, Integer.TYPE, cls);
            this.R1 = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 l() {
        j0 j0Var;
        j0Var = this.f204404q1;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "postUrl", String.class, byte[].class);
            this.f204404q1 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void loadData(String str, String str2, String str3) {
        try {
            g().b(str, str2, str3);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            h().b(str, str2, str3, str4, str5);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void loadUrl(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.X;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "loadUrl", String.class);
                    this.X = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 m() {
        j0 j0Var;
        j0Var = this.f204392l2;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "savePage", String.class, String.class, Integer.TYPE);
            this.f204392l2 = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 n() {
        j0 j0Var;
        j0Var = this.f204430z1;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "saveWebArchive", String.class, Boolean.TYPE, ValueCallback.class);
            this.f204430z1 = j0Var;
        }
        return j0Var;
    }

    public final synchronized j0 o() {
        j0 j0Var;
        j0Var = this.O1;
        if (j0Var == null) {
            Object obj = this.f204377d;
            Class cls = Float.TYPE;
            j0Var = new j0(obj, "setPluginTextureScale", String.class, Integer.TYPE, cls, cls);
            this.O1 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean onCheckIsTextEditor() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Z;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onCheckIsTextEditor", new Class[0]);
                    this.Z = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onExtendInputKeyboardHeightChanged(boolean z16, int i16, boolean z17) {
        try {
            j().b(Boolean.valueOf(z16), Integer.valueOf(i16), Boolean.valueOf(z17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onExtendTextAreaKeyboardHeightChanged(boolean z16, int i16, boolean z17) {
        try {
            k().b(Boolean.valueOf(z16), Integer.valueOf(i16), Boolean.valueOf(z17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onHide() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204388i2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onHide", new Class[0]);
                    this.f204388i2 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onPause() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204400p0;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onPause", new Class[0]);
                    this.f204400p0 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onResume() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204424x0;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onResume", new Class[0]);
                    this.f204424x0 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void onShow() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204386h2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onShow", new Class[0]);
                    this.f204386h2 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204390k2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "onTouchEvent", MotionEvent.class);
                    this.f204390k2 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(motionEvent)).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    public final synchronized j0 p() {
        j0 j0Var;
        j0Var = this.f204378d2;
        if (j0Var == null) {
            Object obj = this.f204377d;
            Class cls = Integer.TYPE;
            j0Var = new j0(obj, "smoothScroll", cls, cls, Long.TYPE);
            this.f204378d2 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean pageDown(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204427y0;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "pageDown", Boolean.TYPE);
                    this.f204427y0 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(Boolean.valueOf(z16))).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean pageUp(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204391l1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "pageUp", Boolean.TYPE);
                    this.f204391l1 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(Boolean.valueOf(z16))).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void pauseTimers() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204401p1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "pauseTimers", new Class[0]);
                    this.f204401p1 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void postUrl(String str, byte[] bArr) {
        try {
            l().b(str, bArr);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 q() {
        j0 j0Var;
        j0Var = this.P1;
        if (j0Var == null) {
            j0Var = new j0(this.f204377d, "takePluginScreenshot", String.class, Integer.TYPE);
            this.P1 = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void reload() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204407r1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "reload", new Class[0]);
                    this.f204407r1 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void removeDocumentStartJavaScript(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204429z;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "removeDocumentStartJavaScript", Integer.TYPE);
                    this.f204429z = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void removeJavascriptInterface(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204410s1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "removeJavascriptInterface", String.class);
                    this.f204410s1 = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void replaceTranslatedString(Map map) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204384g2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "replaceTranslatedString", Map.class);
                    this.f204384g2 = j0Var;
                }
            }
            j0Var.b(map);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void requestFocusNodeHref(Message message) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204413t1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "requestFocusNodeHref", Message.class);
                    this.f204413t1 = j0Var;
                }
            }
            j0Var.b(message);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void requestImageRef(Message message) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204416u1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "requestImageRef", Message.class);
                    this.f204416u1 = j0Var;
                }
            }
            j0Var.b(message);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public WebBackForwardList restoreState(Bundle bundle) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204419v1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "restoreState", Bundle.class);
                    this.f204419v1 = j0Var;
                }
            }
            return (WebBackForwardList) j0Var.b(bundle);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void resumeTimers() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204422w1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "resumeTimers", new Class[0]);
                    this.f204422w1 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean savePage(String str, String str2, int i16) {
        try {
            return ((Boolean) m().b(str, str2, Integer.valueOf(i16))).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public WebBackForwardList saveState(Bundle bundle) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204425x1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "saveState", Bundle.class);
                    this.f204425x1 = j0Var;
                }
            }
            return (WebBackForwardList) j0Var.b(bundle);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void saveWebArchive(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204428y1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "saveWebArchive", String.class);
                    this.f204428y1 = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setAudioMuted(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204405q2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setAudioMuted", Boolean.TYPE);
                    this.f204405q2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setBackgroundColor(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.A1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, q0.NAME, Integer.TYPE);
                    this.A1 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setBottomHeight(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204389j2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setBottomHeight", Integer.TYPE);
                    this.f204389j2 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setDownloadListener(DownloadListener downloadListener) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.B1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setDownloadListener", DownloadListener.class);
                    this.B1 = j0Var;
                }
            }
            j0Var.b(downloadListener);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setExtendInputClient(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.S1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setExtendInputClient", Object.class);
                    this.S1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setExtendPluginClient(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.N1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setExtendPluginClient", Object.class);
                    this.N1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setExtendTextAreaClient(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Q1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setExtendTextAreaClient", Object.class);
                    this.Q1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setFindListener(WebView.FindListener findListener) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.C1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setFindListener", WebView.FindListener.class);
                    this.C1 = j0Var;
                }
            }
            j0Var.b(findListener);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setHorizontalScrollBarEnable(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204396n2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setHorizontalScrollBarEnable", Boolean.TYPE);
                    this.f204396n2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setInitialScale(int i16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.D1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setInitialScale", Integer.TYPE);
                    this.D1 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setInputOutOfKeyboardEnable(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204398o2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setInputOutOfKeyboardEnable", Boolean.TYPE);
                    this.f204398o2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setNetworkAvailable(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.E1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setNetworkAvailable", Boolean.TYPE);
                    this.E1 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.D;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setOnTouchListener", View.OnTouchListener.class);
                    this.D = j0Var;
                }
            }
            j0Var.b(onTouchListener);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setPluginTextureScale(String str, int i16, float f16, float f17) {
        try {
            o().b(str, Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setProxyWebViewClientExtension(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.U1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setProxyWebViewClientExtension", Object.class);
                    this.U1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setTranslateMode(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204382f2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setTranslateMode", Boolean.TYPE);
                    this.f204382f2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setVerticalScrollBarEnable(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204394m2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setVerticalScrollBarEnable", Boolean.TYPE);
                    this.f204394m2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setWebChromeClient(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.F1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setWebChromeClient", Object.class);
                    this.F1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setWebContentsDebuggingEnabled(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.G1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setWebContentsDebuggingEnabled", Boolean.TYPE);
                    this.G1 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setWebContentsSize(int i16, int i17) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204402p2;
                if (j0Var == null) {
                    Object obj = this.f204377d;
                    Class cls = Integer.TYPE;
                    j0Var = new j0(obj, "setWebContentsSize", cls, cls);
                    this.f204402p2 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setWebViewClient(Object obj) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.H1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setWebViewClient", Object.class);
                    this.H1 = j0Var;
                }
            }
            j0Var.b(obj);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void setWithoutViewMode(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204411s2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "setWithoutViewMode", Boolean.TYPE);
                    this.f204411s2 = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void smoothScroll(int i16, int i17, long j16) {
        try {
            p().b(Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void stopLoading() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.I1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "stopLoading", new Class[0]);
                    this.I1 = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void takePluginScreenshot(String str, int i16) {
        try {
            q().b(str, Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int view_computeHorizontalScrollOffset() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.W1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "view_computeHorizontalScrollOffset", new Class[0]);
                    this.W1 = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int view_computeHorizontalScrollRange() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.X1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "view_computeHorizontalScrollRange", new Class[0]);
                    this.X1 = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int view_computeVerticalScrollExtent() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Y1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "view_computeVerticalScrollExtent", new Class[0]);
                    this.Y1 = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int view_computeVerticalScrollOffset() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Z1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "view_computeVerticalScrollOffset", new Class[0]);
                    this.Z1 = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public int view_computeVerticalScrollRange() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204374a2;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "view_computeVerticalScrollRange", new Class[0]);
                    this.f204374a2 = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void view_scrollBy(int i16, int i17) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204376c2;
                if (j0Var == null) {
                    Object obj = this.f204377d;
                    Class cls = Integer.TYPE;
                    j0Var = new j0(obj, "view_scrollBy", cls, cls);
                    this.f204376c2 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void view_scrollTo(int i16, int i17) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204375b2;
                if (j0Var == null) {
                    Object obj = this.f204377d;
                    Class cls = Integer.TYPE;
                    j0Var = new j0(obj, "view_scrollTo", cls, cls);
                    this.f204375b2 = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void zoomBy(float f16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.J1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "zoomBy", Float.TYPE);
                    this.J1 = j0Var;
                }
            }
            j0Var.b(Float.valueOf(f16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean zoomIn() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.K1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "zoomIn", new Class[0]);
                    this.K1 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public boolean zoomOut() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.L1;
                if (j0Var == null) {
                    j0Var = new j0(this.f204377d, "zoomOut", new Class[0]);
                    this.L1 = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void clearHistory(int i16, int i17) {
        j0 j0Var;
        synchronized (this) {
            j0Var = this.f204397o;
            if (j0Var == null) {
                Object obj = this.f204377d;
                Class cls = Integer.TYPE;
                j0Var = new j0(obj, "clearHistory", cls, cls);
                this.f204397o = j0Var;
            }
        }
        try {
            j0Var.b(Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void loadUrl(String str, Map map) {
        try {
            i().b(str, map);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewInterface
    public void saveWebArchive(String str, boolean z16, ValueCallback valueCallback) {
        try {
            n().b(str, Boolean.valueOf(z16), valueCallback);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
