package qx2;

import android.os.Bundle;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2) {
        super(1);
        this.f340868d = str;
        this.f340869e = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle it = (Bundle) obj;
        o.g(it, "it");
        e.d(it, this.f340868d, this.f340869e);
        return f0.f319900a;
    }
}
