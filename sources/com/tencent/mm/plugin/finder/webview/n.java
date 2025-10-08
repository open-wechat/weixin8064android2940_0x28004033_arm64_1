package com.tencent.mm.plugin.finder.webview;

import android.content.MutableContextWrapper;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f128695d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        synchronized (q.f128715a) {
            synchronized (q.f128720f) {
                if (q.f128716b != null) {
                    BoxWebView boxWebView = q.f128716b;
                    kotlin.jvm.internal.o.d(boxWebView);
                    if (boxWebView.f197979x) {
                    }
                }
                q.f128716b = new BoxWebView(new MutableContextWrapper(a3.f181960a));
            }
        }
        return oh5.f0.f319900a;
    }
}
