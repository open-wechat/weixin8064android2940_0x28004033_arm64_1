package ca2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import xd2.p;

/* loaded from: classes3.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f21272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar) {
        super(1);
        this.f21272d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p it = (p) obj;
        o.g(it, "it");
        String str = it.f422720b;
        if (str == null) {
            str = "";
        }
        String str2 = it.f422721c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = it.f422722d;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = it.f422719a;
        this.f21272d.c(str, str2, str3, str4 != null ? str4 : "");
        return f0.f319900a;
    }
}
