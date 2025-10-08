package r75;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.x2c.RepairerConfigX2CClearLayoutStrategy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.x2c.X2CMergeView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import nt0.kc;
import r75.e1;
import r75.f1;
import r75.x0;
import wq4.x37;

/* loaded from: classes11.dex */
public final class e1 implements z {

    /* renamed from: a */
    public static final e1 f343024a = new e1();

    /* renamed from: b */
    public static final ConcurrentHashMap f343025b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final X2CMergeView f343026c = new X2CMergeView(a3.f181960a);

    /* renamed from: d */
    public static final Handler f343027d;

    /* renamed from: e */
    public static final HashMap f343028e;

    /* renamed from: f */
    public static r4 f343029f;

    static {
        HandlerThread handlerThread = new HandlerThread("X2C_LAYOUT_THREAD");
        handlerThread.start();
        f343027d = new Handler(handlerThread.getLooper());
        f343028e = new HashMap();
    }

    @Override // r75.z
    public View a(Context context, int i16, ViewGroup viewGroup, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        ConcurrentHashMap concurrentHashMap = f343025b;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.hashCode());
        sb6.append('_');
        sb6.append(i16);
        sb6.append('_');
        sb6.append(viewGroup != null ? 1 : 0);
        a1 a1Var = (a1) concurrentHashMap.get(sb6.toString());
        if (a1Var != null) {
            List list = a1Var.f343007a;
            if (true ^ list.isEmpty()) {
                b1 b1Var = (b1) eo.l.b(list);
                View view = b1Var.f343012a;
                if (viewGroup != null) {
                    p0 p0Var = q0.f343063a;
                    ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = viewGroup.generateLayoutParams(q0.f343066d);
                    Object tag = view.getTag(R.id.psd);
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tag;
                    kotlin.jvm.internal.o.d(layoutParamsGenerateLayoutParams);
                    layoutParamsGenerateLayoutParams.width = ((ViewGroup.LayoutParams) marginLayoutParams).width;
                    layoutParamsGenerateLayoutParams.height = ((ViewGroup.LayoutParams) marginLayoutParams).height;
                    if (layoutParamsGenerateLayoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParamsGenerateLayoutParams;
                        marginLayoutParams2.rightMargin = marginLayoutParams.rightMargin;
                        marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
                        marginLayoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        marginLayoutParams2.bottomMargin = marginLayoutParams.bottomMargin;
                        marginLayoutParams2.setMarginStart(marginLayoutParams.getMarginStart());
                        marginLayoutParams2.setMarginEnd(marginLayoutParams.getMarginEnd());
                    }
                    view.setLayoutParams(layoutParamsGenerateLayoutParams);
                    if (z16) {
                        viewGroup.addView(view);
                    }
                }
                return b1Var.f343012a;
            }
        }
        return null;
    }

    @Override // r75.z
    public void b(x37 preloadData) {
        kotlin.jvm.internal.o.g(preloadData, "preloadData");
        f343027d.post(new f1(new z0(preloadData)));
    }

    @Override // r75.z
    public void c() {
        m2.j("MicroMsg.X2C.X2CLayoutCachePool", "clearLayoutCache", null);
        f343027d.removeCallbacksAndMessages(null);
        f343025b.clear();
    }

    @Override // r75.z
    public void d(final Context context, androidx.lifecycle.y lifecycleOwner, final String actName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(actName, "actName");
        String str = x8.u1(actName, context.getClass().getSimpleName()) + '_' + kc.c();
        f343027d.post(new f1(new y0(str, new WeakReference(context), actName)));
        m2.j("MicroMsg.X2C.X2CLayoutCachePool", "onCreate ".concat(str), null);
        lifecycleOwner.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.view.x2c.X2CLayoutCachePool$preload$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                o.g(owner, "owner");
                e1 e1Var = e1.f343024a;
                Context context2 = context;
                o.g(context2, "context");
                String actName2 = actName;
                o.g(actName2, "actName");
                String str2 = x8.u1(actName2, context2.getClass().getSimpleName()) + '_' + kc.c();
                Handler handler = e1.f343027d;
                int iHashCode = context2.hashCode();
                String strU1 = x8.u1(actName2, context2.getClass().getSimpleName());
                o.f(strU1, "nullOrNilAs(...)");
                handler.post(new f1(new x0(str2, iHashCode, strU1)));
                m2.j("MicroMsg.X2C.X2CLayoutCachePool", "onDestroy ".concat(str2), null);
            }
        });
    }

    public final r4 e() {
        r4 r4Var;
        if (f343029f == null) {
            r4 r4VarH = r4.H("X2CPreloadLayoutData");
            f343029f = r4VarH;
            String strS = r4VarH != null ? r4VarH.s("BuildInfo.TIME") : null;
            boolean z16 = v55.c1.f378898a.g(new RepairerConfigX2CClearLayoutStrategy()) == 1;
            if ((!kotlin.jvm.internal.o.b(strS, com.tencent.mm.sdk.platformtools.z.f182618c) || z16) && (r4Var = f343029f) != null) {
                r4Var.d();
            }
            r4 r4Var2 = f343029f;
            if (r4Var2 != null) {
                r4Var2.A("BuildInfo.TIME", com.tencent.mm.sdk.platformtools.z.f182618c);
            }
        }
        return f343029f;
    }
}
