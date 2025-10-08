package qx2;

import android.os.Bundle;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f340865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, int i16) {
        super(1);
        this.f340864d = str;
        this.f340865e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle it = (Bundle) obj;
        o.g(it, "it");
        e.c(it, this.f340864d, this.f340865e);
        return f0.f319900a;
    }
}
