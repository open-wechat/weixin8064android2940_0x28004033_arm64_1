package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f174139a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f174140b;

    public e(int i16, Bundle bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        this.f174139a = i16;
        this.f174140b = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f174139a == eVar.f174139a && kotlin.jvm.internal.o.b(this.f174140b, eVar.f174140b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f174139a) * 31) + this.f174140b.hashCode();
    }

    public String toString() {
        return "JSApiInfo(id=" + this.f174139a + ", bundle=" + this.f174140b + ')';
    }
}
