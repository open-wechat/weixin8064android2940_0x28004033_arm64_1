package md2;

import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static final p4 f304158a = new p4();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f304159b;

    static {
        com.tencent.mm.sdk.platformtools.m2.j("LiveLayoutInflater", "initMemoryTrim", null);
        rh.i.f345935c.c(new m4());
        f304159b = oh5.h.a(o4.f304145d);
    }

    public static final void a(p4 p4Var, String str) {
        p4Var.getClass();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LiveLayoutInflater", str + " lruDarkInflaterInfo cache Size:0,lruLightInflaterInfo cache Size:0!", null);
        } catch (Exception e16) {
            j42.c.a(e16, "LiveLayoutInflater-memoryTrim");
        }
    }

    public final View b(int i16, ViewGroup viewGroup, boolean z16, n4 mode, Context context, LayoutInflater layoutInflater) {
        View viewInflate;
        Context contextCreateConfigurationContext;
        kotlin.jvm.internal.o.g(mode, "mode");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(layoutInflater, "layoutInflater");
        try {
            oh5.g gVar = f304159b;
            if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
                int iOrdinal = mode.ordinal();
                if (iOrdinal == 0) {
                    contextCreateConfigurationContext = context;
                } else if (iOrdinal == 1) {
                    Configuration configuration = new Configuration(context.getResources().getConfiguration());
                    js4.j.b(configuration, true);
                    contextCreateConfigurationContext = context.createConfigurationContext(configuration);
                } else {
                    if (iOrdinal != 2) {
                        throw new oh5.j();
                    }
                    Configuration configuration2 = new Configuration(context.getResources().getConfiguration());
                    js4.j.b(configuration2, false);
                    contextCreateConfigurationContext = context.createConfigurationContext(configuration2);
                }
                kotlin.jvm.internal.o.d(contextCreateConfigurationContext);
                c("inflate", context, contextCreateConfigurationContext);
                viewInflate = ad.a(layoutInflater, contextCreateConfigurationContext).inflate(i16, viewGroup, z16);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiveLayoutInflater", "inflate but enableChangeSkin:" + ((Boolean) ((oh5.n) gVar).getValue()).booleanValue() + '!', null);
                viewInflate = layoutInflater.inflate(i16, viewGroup, z16);
            }
            kotlin.jvm.internal.o.d(viewInflate);
            return viewInflate;
        } catch (Exception e16) {
            j42.c.a(e16, "LiveLayoutInflater-inflate-" + mode);
            View viewInflate2 = layoutInflater.inflate(i16, viewGroup, z16);
            kotlin.jvm.internal.o.d(viewInflate2);
            return viewInflate2;
        }
    }

    public final void c(String str, Context context, Context context2) {
        com.tencent.mm.sdk.platformtools.m2.j("LiveLayoutInflater", str + " context:" + context + ",context resources:" + context.getResources() + ",context resources config:" + context.getResources().getConfiguration() + "\napplication context:" + com.tencent.mm.sdk.platformtools.a3.f181960a + ",app resources:" + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources() + ",app resources config:" + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getConfiguration() + "\ncopyContext:" + context2 + ",copy resources:" + context2.getResources() + ",copy resources config:" + context2.getResources().getConfiguration() + '!', null);
    }
}
