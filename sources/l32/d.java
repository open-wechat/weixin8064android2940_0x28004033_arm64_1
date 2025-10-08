package l32;

import android.content.Intent;
import bv4.n0;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w f295536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(w wVar) {
        super(1);
        this.f295536d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        w wVar = this.f295536d;
        String str = wVar.f295607w;
        if (str == null) {
            kotlin.jvm.internal.o.o("authorUsername");
            throw null;
        }
        intent.putExtra("finder_username", str);
        ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(wVar.getContext(), intent);
        return oh5.f0.f319900a;
    }
}
