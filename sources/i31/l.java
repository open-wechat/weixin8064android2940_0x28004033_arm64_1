package i31;

import java.util.ArrayList;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f266590d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ArrayList arrayList) {
        super(1);
        this.f266590d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f266590d.add(Integer.valueOf(((Number) obj).intValue()));
        return f0.f319900a;
    }
}
