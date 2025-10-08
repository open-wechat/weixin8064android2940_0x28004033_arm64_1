package com.tencent.mm.app.plugin;

import android.content.Context;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s implements bv4.m {

    /* renamed from: n */
    public static s f51084n;

    /* renamed from: e */
    public e f51086e;

    /* renamed from: f */
    public final URISpanHandlerSet f51087f;

    /* renamed from: g */
    public Context f51088g;

    /* renamed from: d */
    public final u2 f51085d = new u2(128);

    /* renamed from: h */
    public final ArrayList f51089h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f51090i = new ArrayList();

    /* renamed from: m */
    public final ArrayList f51091m = new ArrayList();

    public s() throws NoSuchMethodException, SecurityException {
        this.f51088g = null;
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        Context context = a3.f181960a;
        this.f51088g = context;
        this.f51087f = new URISpanHandlerSet(context);
        for (Class<?> cls : URISpanHandlerSet.class.getDeclaredClasses()) {
            if (cls != null && cls.getSuperclass() != null && cls.isAnnotationPresent(g0.class) && cls.getSuperclass().getName().equals(URISpanHandlerSet.BaseUriSpanHandler.class.getName())) {
                try {
                    g0 g0Var = (g0) cls.getAnnotation(g0.class);
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(URISpanHandlerSet.class);
                    if (declaredConstructor != null) {
                        URISpanHandlerSet.BaseUriSpanHandler baseUriSpanHandler = (URISpanHandlerSet.BaseUriSpanHandler) URISpanHandlerSet.BaseUriSpanHandler.class.cast(declaredConstructor.newInstance(this.f51087f));
                        URISpanHandlerSet.PRIORITY priority = g0Var.priority();
                        if (priority == URISpanHandlerSet.PRIORITY.LOW) {
                            this.f51091m.add(baseUriSpanHandler);
                        } else if (priority == URISpanHandlerSet.PRIORITY.NORMAL) {
                            this.f51090i.add(baseUriSpanHandler);
                        } else if (priority == URISpanHandlerSet.PRIORITY.HIGH) {
                            this.f51089h.add(baseUriSpanHandler);
                        }
                    }
                } catch (Error e16) {
                    m2.n("MicroMsg.URISpanHandler", e16, "", new Object[0]);
                    e16.getMessage();
                } catch (Exception e17) {
                    m2.n("MicroMsg.URISpanHandler", e17, "", new Object[0]);
                    e17.getMessage();
                }
            }
        }
        this.f51090i.add(new PocketMoneyUriSpanHandler());
        System.currentTimeMillis();
    }

    public static s l() {
        if (f51084n == null) {
            f51084n = new s();
        }
        return f51084n;
    }

    public final boolean b(int[] iArr, int i16) {
        for (int i17 : iArr) {
            if (i17 == i16) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:359:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x04e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(wq4.zk5 r41, com.tencent.mm.app.plugin.URISpanHandlerSet.TopicSpanHandler r42, android.view.View r43, xp4.l3 r44, com.tencent.mm.pluginsdk.ui.span.x r45) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.s.f(wq4.zk5, com.tencent.mm.app.plugin.URISpanHandlerSet$TopicSpanHandler, android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(android.content.Context r24, android.view.View r25, xp4.l3 r26, com.tencent.mm.pluginsdk.ui.span.x r27) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.s.n(android.content.Context, android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):boolean");
    }
}
