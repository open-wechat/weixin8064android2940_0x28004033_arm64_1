package com.tencent.mm.legacy.app;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.app.h5;
import com.tencent.mm.app.p5;
import com.tencent.mm.app.q5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

@cv4.b
/* loaded from: classes11.dex */
public class t extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) throws IllegalAccessException, IllegalArgumentException {
        boolean zI;
        super.onCreate(context);
        vy0.a.f387153p = new nn.a();
        if (a3.s() || !h5.a(context).f50854f) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.app.z.f51270a.getApplication();
        m2.j("MicroMsg.SVGInit", "SVG initSVGPreload", null);
        p5 p5Var = new p5();
        fv4.h hVar = fv4.k.f233880a;
        gv4.d.f256425a = p5Var;
        fv4.k.f233890k = q5.f51142a;
        Application application = q5.f51144c;
        Resources resources = q5.f51145d;
        fv4.k.e(application, q5.f51143b);
        if (fv4.k.f233891l) {
            gv4.d.b("MicroMsg.SVGResourceLoader", "svg loaded, skip this time.", new Object[0]);
        } else {
            try {
                try {
                } catch (StackOverflowError e16) {
                    gv4.d.c("MicroMsg.SVGResourceLoader", e16, "", new Object[0]);
                    try {
                        zI = fv4.k.i(application, resources);
                    } catch (StackOverflowError unused) {
                        gv4.d.a("MicroMsg.SVGResourceLoader", "StackOverflowError again.", new Object[0]);
                        zI = false;
                    }
                    if (!zI) {
                        gv4.d.b("MicroMsg.SVGResourceLoader", "SVG initSVGPreloadFallback", new Object[0]);
                        long jNanoTime = System.nanoTime();
                        fv4.k.j(application);
                        try {
                            fv4.k.h(application, resources);
                        } catch (ClassNotFoundException e17) {
                            gv4.d.c("MicroMsg.SVGResourceLoader", e17, "", new Object[0]);
                        }
                        gv4.d.b("MicroMsg.SVGResourceLoader", "SVG fallback Register spent %s", Long.valueOf((System.nanoTime() - jNanoTime) / 1000));
                    }
                }
                if (fv4.k.i(application, resources)) {
                    fv4.k.f233891l = true;
                } else {
                    gv4.d.b("MicroMsg.SVGResourceLoader", "SVG initSVGPreloadFallback", new Object[0]);
                    long jNanoTime2 = System.nanoTime();
                    fv4.k.j(application);
                    try {
                        fv4.k.h(application, resources);
                    } catch (ClassNotFoundException e18) {
                        gv4.d.c("MicroMsg.SVGResourceLoader", e18, "", new Object[0]);
                    }
                    gv4.d.b("MicroMsg.SVGResourceLoader", "SVG fallback Register spent %s", Long.valueOf((System.nanoTime() - jNanoTime2) / 1000));
                }
            } catch (Throwable th6) {
                gv4.d.b("MicroMsg.SVGResourceLoader", "SVG initSVGPreloadFallback", new Object[0]);
                long jNanoTime3 = System.nanoTime();
                fv4.k.j(application);
                try {
                    fv4.k.h(application, resources);
                } catch (ClassNotFoundException e19) {
                    gv4.d.c("MicroMsg.SVGResourceLoader", e19, "", new Object[0]);
                }
                gv4.d.b("MicroMsg.SVGResourceLoader", "SVG fallback Register spent %s", Long.valueOf((System.nanoTime() - jNanoTime3) / 1000));
                throw th6;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        ArrayList arrayList = ol.a.f320389u;
        arrayList.add(new long[]{783, 4, jCurrentTimeMillis2});
        arrayList.add(new long[]{783, 5, 1});
        m2.j("MicroMsg.DefaultBootStep", "SVG newInstance done, spent %s", Long.valueOf(jCurrentTimeMillis2));
    }
}
