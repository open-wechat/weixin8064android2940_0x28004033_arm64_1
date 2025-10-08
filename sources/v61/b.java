package v61;

import java.util.ArrayList;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f379232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ArrayList arrayList) {
        super(1);
        this.f379232d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (!(str == null || str.length() == 0)) {
            this.f379232d.add(str);
        }
        return f0.f319900a;
    }
}
