package com.tencent.mm.plugin.textstatus.ui;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f164248a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f164249b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f164250c;

    public q(int i16, ArrayList labelIdList, ArrayList userNameList) {
        kotlin.jvm.internal.o.g(labelIdList, "labelIdList");
        kotlin.jvm.internal.o.g(userNameList, "userNameList");
        this.f164248a = i16;
        this.f164249b = labelIdList;
        this.f164250c = userNameList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f164248a == qVar.f164248a && kotlin.jvm.internal.o.b(this.f164249b, qVar.f164249b) && kotlin.jvm.internal.o.b(this.f164250c, qVar.f164250c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f164248a) * 31) + this.f164249b.hashCode()) * 31) + this.f164250c.hashCode();
    }

    public String toString() {
        return "LastRecentVisibleRange(state=" + this.f164248a + ", labelIdList=" + this.f164249b + ", userNameList=" + this.f164250c + ')';
    }
}
