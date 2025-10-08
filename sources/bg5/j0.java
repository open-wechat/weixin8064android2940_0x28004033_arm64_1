package bg5;

import android.webkit.WebSettings;
import com.tencent.xweb.pinus.sdk.WebView;
import com.tencent.xweb.z0;
import java.util.Map;

/* loaded from: classes6.dex */
public class j0 extends z0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.xweb.pinus.sdk.u f15782a;

    public j0(WebView webView) {
        this.f15782a = webView.getSettings();
    }

    @Override // com.tencent.xweb.z0
    public void A(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.N;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setForceDarkBehavior", Integer.TYPE);
                    vVar.N = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void B(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.L;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setForceDarkMode", Integer.TYPE);
                    vVar.L = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void C(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204484v;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setGeolocationEnabled", Boolean.TYPE);
                    vVar.f204484v = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void D(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204485w;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setJavaScriptCanOpenWindowsAutomatically", Boolean.TYPE);
                    vVar.f204485w = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void E(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204486x;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setJavaScriptEnabled", Boolean.TYPE);
                    vVar.f204486x = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void F(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204487y;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setLayoutAlgorithm", WebSettings.LayoutAlgorithm.class);
                    vVar.f204487y = j0Var;
                }
            }
            j0Var.b(layoutAlgorithm);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void G(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204488z;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setLoadWithOverviewMode", Boolean.TYPE);
                    vVar.f204488z = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void H(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.A;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setLoadsImagesAutomatically", Boolean.TYPE);
                    vVar.A = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void I(boolean z16) {
        ((com.tencent.xweb.pinus.sdk.v) this.f15782a).a(z16);
    }

    @Override // com.tencent.xweb.z0
    public void J(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.C;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setMixedContentMode", Integer.TYPE);
                    vVar.C = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void K(WebSettings.RenderPriority renderPriority) {
    }

    @Override // com.tencent.xweb.z0
    public void L(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.D;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setSaveFormData", Boolean.TYPE);
                    vVar.D = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void M(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.E;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setSavePassword", Boolean.TYPE);
                    vVar.E = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void N(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.F;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setSupportZoom", Boolean.TYPE);
                    vVar.F = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void O(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.G;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setTextZoom", Integer.TYPE);
                    vVar.G = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void P(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.H;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setUseWideViewPort", Boolean.TYPE);
                    vVar.H = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void Q(String str) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.I;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setUserAgentString", String.class);
                    vVar.I = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void R(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204462J;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setUsingForAppBrand", Integer.TYPE);
                    vVar.f204462J = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void S(boolean z16) {
        ((com.tencent.xweb.pinus.sdk.v) this.f15782a).b(z16);
    }

    @Override // com.tencent.xweb.z0
    public void a(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.S;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "enableCustomizedLongPressTimeout", Integer.TYPE);
                    vVar.S = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public boolean b() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204464b;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getAllowFileAccess", new Class[0]);
                    vVar.f204464b = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.z0
    public boolean c() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204465c;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getBlockNetworkImage", new Class[0]);
                    vVar.f204465c = j0Var;
                }
            }
            return ((Boolean) j0Var.b(new Object[0])).booleanValue();
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.z0
    public int d() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.O;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getForceDarkBehavior", new Class[0]);
                    vVar.O = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.z0
    public int e() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.M;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getForceDarkMode", new Class[0]);
                    vVar.M = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.z0
    public int f() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204467e;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getTextZoom", new Class[0]);
                    vVar.f204467e = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    @Override // com.tencent.xweb.z0
    public String g() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204468f;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "getUserAgentString", new Class[0]);
                    vVar.f204468f = j0Var;
                }
            }
            return (String) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.z0
    public void h(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204469g;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAllowFileAccess", Boolean.TYPE);
                    vVar.f204469g = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void i(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204470h;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAllowFileAccessFromFileURLs", Boolean.TYPE);
                    vVar.f204470h = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void j(Map map) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.K;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAppBrandInfo", Map.class);
                    vVar.K = j0Var;
                }
            }
            j0Var.b(map);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void k(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204471i;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAppCacheEnabled", Boolean.TYPE);
                    vVar.f204471i = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void l(long j16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204472j;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAppCacheMaxSize", Long.TYPE);
                    vVar.f204472j = j0Var;
                }
            }
            j0Var.b(Long.valueOf(j16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void m(String str) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204473k;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAppCachePath", String.class);
                    vVar.f204473k = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void n(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.P;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setAudioPlaybackRequiresUserGesture", Boolean.TYPE);
                    vVar.P = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void o(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.U;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setBackForwardCacheEnabled", Boolean.TYPE);
                    vVar.U = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void p(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.T;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setBackgroundAudioPause", Boolean.TYPE);
                    vVar.T = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void q(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204474l;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setBlockNetworkImage", Boolean.TYPE);
                    vVar.f204474l = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void r(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204475m;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setBuiltInZoomControls", Boolean.TYPE);
                    vVar.f204475m = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void s(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204476n;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setCacheMode", Integer.TYPE);
                    vVar.f204476n = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void t(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204477o;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDatabaseEnabled", Boolean.TYPE);
                    vVar.f204477o = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void u(String str) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204478p;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDatabasePath", String.class);
                    vVar.f204478p = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void v(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204479q;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDefaultFontSize", Integer.TYPE);
                    vVar.f204479q = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void w(String str) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204480r;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDefaultTextEncodingName", String.class);
                    vVar.f204480r = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void x(int i16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204481s;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDisabledActionModeMenuItems", Integer.TYPE);
                    vVar.f204481s = j0Var;
                }
            }
            j0Var.b(Integer.valueOf(i16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void y(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204482t;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDisplayZoomControls", Boolean.TYPE);
                    vVar.f204482t = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.z0
    public void z(boolean z16) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) this.f15782a;
        vVar.getClass();
        try {
            synchronized (vVar) {
                j0Var = vVar.f204483u;
                if (j0Var == null) {
                    j0Var = new gg5.j0(vVar.f204463a, "setDomStorageEnabled", Boolean.TYPE);
                    vVar.f204483u = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }
}
