package wd;

import di5.l;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f390556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(1);
        this.f390556d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (!(str == null || str.length() == 0)) {
            HashMap map = this.f390556d.f390558a;
            String strJ = a.f390555a != null ? qy1.d.g().j(str, "", true, true) : null;
            map.put(str, strJ != null ? strJ : "");
        }
        return f0.f319900a;
    }
}
