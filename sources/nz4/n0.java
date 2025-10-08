package nz4;

import com.tencent.mm.R;
import java.util.List;
import tw4.g4;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f315720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f315721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(List list, List list2) {
        super(2);
        this.f315720d = list;
        this.f315721e = list2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g4 menu = (g4) obj2;
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = 0;
        while (true) {
            List list = this.f315720d;
            if (i16 >= list.size()) {
                break;
            }
            List list2 = this.f315721e;
            if (i16 >= list2.size()) {
                break;
            }
            menu.g(((Number) list2.get(i16)).intValue(), (CharSequence) list.get(i16), R.raw.icons_filled_open);
            i16++;
        }
        return oh5.f0.f319900a;
    }
}
