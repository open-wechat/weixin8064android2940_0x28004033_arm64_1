package dn2;

import android.os.Bundle;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import ui3.y;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ b f215084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f215084d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16 = ((Number) obj).intValue() == 1;
        b bVar = this.f215084d;
        bVar.f215088g = z16;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", bVar.f215088g);
        bVar.f215086e.l(y.f373260y, bundle);
        return f0.f319900a;
    }
}
