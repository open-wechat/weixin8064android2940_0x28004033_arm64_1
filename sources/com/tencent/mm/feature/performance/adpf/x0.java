package com.tencent.mm.feature.performance.adpf;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* loaded from: classes5.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f63559a;

    /* renamed from: b, reason: collision with root package name */
    public final String f63560b;

    /* renamed from: c, reason: collision with root package name */
    public final String f63561c;

    public x0(int i16, String source, String reason) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f63559a = i16;
        this.f63560b = source;
        this.f63561c = reason;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f63559a == x0Var.f63559a && kotlin.jvm.internal.o.b(this.f63560b, x0Var.f63560b) && kotlin.jvm.internal.o.b(this.f63561c, x0Var.f63561c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f63559a) * 31) + this.f63560b.hashCode()) * 31) + this.f63561c.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("Signal(");
        int i16 = this.f63559a;
        if (i16 == 0) {
            str = TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT;
        } else if (i16 == 1) {
            str = "RED";
        } else if (i16 == 2) {
            str = "GREEN";
        } else {
            if (i16 != 3) {
                throw new IllegalStateException(("Unknown signal: " + i16).toString());
            }
            str = "YELLOW";
        }
        sb6.append(str);
        sb6.append(", source='");
        sb6.append(this.f63560b);
        sb6.append("', reason='");
        sb6.append(this.f63561c);
        sb6.append("')");
        return sb6.toString();
    }

    public /* synthetic */ x0(int i16, String str, String str2, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, str, (i17 & 4) != 0 ? "" : str2);
    }
}
