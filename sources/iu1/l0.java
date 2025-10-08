package iu1;

import androidx.lifecycle.c1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class l0 extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f272493d = y0.b();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f272494e;

    /* renamed from: f, reason: collision with root package name */
    public final u2 f272495f;

    /* renamed from: g, reason: collision with root package name */
    public final u2 f272496g;

    /* renamed from: h, reason: collision with root package name */
    public final t1.i0 f272497h;

    /* renamed from: i, reason: collision with root package name */
    public final u2 f272498i;

    public l0() {
        Boolean bool = Boolean.FALSE;
        this.f272495f = r4.c(bool, null, 2, null);
        this.f272496g = r4.c(bool, null, 2, null);
        this.f272497h = new t1.i0();
        this.f272498i = r4.c(bool, null, 2, null);
        B3();
    }

    public static final List A3(l0 l0Var, List list) {
        l0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            FinderObjectDesc objectDesc = ((FinderObject) next).getObjectDesc();
            if (objectDesc != null && objectDesc.getMediaType() == 4) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            if (((FinderObject) next2).getPrivateFlag() == 0) {
                arrayList2.add(next2);
            }
        }
        return arrayList2;
    }

    public final void B3() {
        this.f272496g.setValue(Boolean.TRUE);
        this.f272498i.setValue(Boolean.FALSE);
        kotlinx.coroutines.l.d(this.f272493d, null, null, new k0(this, null), 3, null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        y0.e(this.f272493d, null, 1, null);
    }
}
