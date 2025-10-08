package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f326464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326465e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(List list, MvvmList mvvmList) {
        super(0);
        this.f326464d = list;
        this.f326465e = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f326464d.iterator();
        while (it.hasNext()) {
            this.f326465e.w((o0) it.next());
        }
        return oh5.f0.f319900a;
    }
}
