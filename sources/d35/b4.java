package d35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.t f207822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f207823e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(x25.t tVar, j4 j4Var) {
        super(1);
        this.f207822d = tVar;
        this.f207823e = j4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List<s25.j> snapshotList = (List) obj;
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        ArrayList arrayList = new ArrayList();
        for (s25.j jVar : this.f207822d.f419641d) {
            if (!arrayList.contains(jVar)) {
                arrayList.add(jVar);
            }
        }
        for (s25.j jVar2 : snapshotList) {
            int i16 = jVar2.f351529e;
            if (i16 == s25.j.V || i16 == s25.j.U) {
                if (!arrayList.contains(jVar2)) {
                    arrayList.add(jVar2.F0());
                }
            }
        }
        MvvmList mvvmList = this.f207823e.f207897h;
        if (mvvmList != null) {
            MvvmList.v(mvvmList, arrayList, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
