package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sj1.b0 f175890d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(sj1.b0 b0Var) {
        super(1);
        this.f175890d = b0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (obj instanceof String) {
            if (((CharSequence) obj).length() > 0) {
                this.f175890d.f356760k.add(obj);
            }
        }
        return oh5.f0.f319900a;
    }
}
