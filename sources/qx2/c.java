package qx2;

import android.os.Bundle;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f340867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, long j16) {
        super(1);
        this.f340866d = str;
        this.f340867e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle it = (Bundle) obj;
        o.g(it, "it");
        String key = this.f340866d;
        o.g(key, "key");
        it.putLong(key, this.f340867e);
        return f0.f319900a;
    }
}
