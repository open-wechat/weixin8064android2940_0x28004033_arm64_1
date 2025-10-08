package wo;

import java.util.ArrayList;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f394061d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ArrayList arrayList) {
        super(0);
        this.f394061d = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = (ArrayList) f.f394063a.a().get(0);
        if (arrayList != null) {
            arrayList.addAll(this.f394061d);
        }
        return f0.f319900a;
    }
}
