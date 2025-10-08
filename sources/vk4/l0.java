package vk4;

import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.y2;
import com.tencent.xweb.z2;

/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: q */
    public static boolean f384044q = true;

    /* renamed from: r */
    public static int f384045r;

    /* renamed from: a */
    public long f384046a;

    /* renamed from: b */
    public final int f384047b;

    /* renamed from: c */
    public final int f384048c;

    /* renamed from: d */
    public long f384049d;

    /* renamed from: e */
    public boolean f384050e;

    /* renamed from: f */
    public long f384051f;

    /* renamed from: g */
    public long f384052g;

    /* renamed from: h */
    public long f384053h;

    /* renamed from: i */
    public long f384054i;

    /* renamed from: j */
    public boolean f384055j;

    /* renamed from: k */
    public boolean f384056k;

    /* renamed from: l */
    public long f384057l;

    /* renamed from: m */
    public boolean f384058m;

    /* renamed from: n */
    public boolean f384059n;

    /* renamed from: o */
    public boolean f384060o;

    /* renamed from: p */
    public int f384061p;

    public l0() {
        int i16;
        if (t3.f179157b >= 0) {
            m2.j("XWeb.MM.WebViewKernelTestSwitcher", "webViewKernelMode, value:" + t3.f179157b + " (0-render&gpu/1-origin/2-render)", null);
            i16 = t3.f179157b;
        } else {
            y2 y2VarI = z2.i();
            m2.j("XWeb.MM.WebViewKernelTestSwitcher", "webViewKernelMode, webviewMode:" + y2VarI, null);
            if (y2VarI == y2.RENDER_SANDBOX || y2VarI == y2.RENDER_UNSANDBOX) {
                i16 = 2;
                t3.f179157b = 2;
            } else if (y2VarI == y2.GPU_RENDER_SANDBOX || y2VarI == y2.GPU_RENDER_UNSANDBOX) {
                i16 = 0;
                t3.f179157b = 0;
            } else {
                i16 = 1;
                t3.f179157b = 1;
            }
        }
        this.f384047b = i16;
        this.f384048c = t3.c();
    }
}
