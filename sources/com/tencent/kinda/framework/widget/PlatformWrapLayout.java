package com.tencent.kinda.framework.widget;

import com.facebook.yoga.android.YogaLayout;
import com.tencent.kinda.framework.animate.KindaAnimatorViewProxy;
import com.tencent.kinda.framework.widget.base.MMKViewLayout;
import com.tencent.kinda.gen.KView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* loaded from: classes12.dex */
public class PlatformWrapLayout extends MMKViewLayout {
    public PlatformWrapLayout(YogaLayout yogaLayout) {
        setView(yogaLayout);
    }

    private Object unwrapProxyObj(Object obj) throws IllegalArgumentException {
        if (!(obj instanceof Proxy)) {
            return obj;
        }
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(obj);
            return invocationHandler instanceof KindaAnimatorViewProxy ? ((KindaAnimatorViewProxy) invocationHandler).getTarget() : obj;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.gen.KViewLayout
    public void addView(KView kView) throws IllegalArgumentException {
        Object objUnwrapProxyObj = unwrapProxyObj(kView);
        m2.j("MMKViewLayout", "PlatformWrapLayout addView: %s %s", kView, objUnwrapProxyObj);
        if (objUnwrapProxyObj != null) {
            kView = (KView) objUnwrapProxyObj;
        }
        super.addView(kView);
    }
}
