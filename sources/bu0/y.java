package bu0;

import java.util.List;
import nt0.n9;

/* loaded from: classes7.dex */
public class y implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f17993d;

    public y(List list) {
        this.f17993d = list;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        List list = this.f17993d;
        if (list != null) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                String str = (String) list.get(i16);
                if (z.f(str)) {
                    cu0.r.b(str, true, null);
                }
                x2.Ka().e(str);
            }
        }
    }
}
