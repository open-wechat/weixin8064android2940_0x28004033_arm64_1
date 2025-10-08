package wf3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.d1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import gl.f2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import wk5.n0;
import wq4.b83;
import wq4.pp3;

/* loaded from: classes3.dex */
public final class e implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ f f391605a;

    public e(f fVar) {
        this.f391605a = fVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        m2.j("MVI_Model", "getInfrequentContact() called " + fVar.f66520a + ' ' + fVar.f66521b, null);
        int i16 = fVar.f66520a;
        f fVar2 = this.f391605a;
        if (i16 != 0 || fVar.f66521b != 0) {
            AppCompatActivity activity = fVar2.getActivity();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(activity);
            b4Var.f198353c = fVar2.getString(R.string.k2u);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return fVar;
        }
        b83 b83Var = (b83) fVar.f66523d;
        if (b83Var == null) {
            return fVar;
        }
        StringBuilder sb6 = new StringBuilder("getInfrequentContact() rsp back ok lastContext:");
        String str = fVar2.f391608f;
        int i18 = 0;
        sb6.append(!(str == null || n0.K(str)));
        m2.j("MVI_Model", sb6.toString(), null);
        fVar2.f391608f = b83Var.f395365e;
        LinkedList infrequent_contact_list = b83Var.f395364d;
        o.f(infrequent_contact_list, "infrequent_contact_list");
        ArrayList arrayList = new ArrayList(d0.q(infrequent_contact_list, 10));
        Iterator it = infrequent_contact_list.iterator();
        while (it.hasNext()) {
            arrayList.add(((pp3) it.next()).f407550d);
        }
        ArrayList arrayList2 = new ArrayList();
        ph5.n0.M0(arrayList, arrayList2);
        List listC = zu4.h.f447592a.c(c0.i(f2.L, f2.N, f2.P), arrayList2);
        ArrayList arrayList3 = new ArrayList(d0.q(listC, 10));
        Iterator it5 = ((ArrayList) listC).iterator();
        while (it5.hasNext()) {
            arrayList3.add(Long.valueOf(((p3) it5.next()).F0()));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                c0.p();
                throw null;
            }
            String str2 = (String) next;
            o.d(str2);
            a aVar = new a(str2, 0L, null, 0L, 14, null);
            Long l16 = (Long) ph5.n0.Y(arrayList3, i18);
            if (l16 != null) {
                aVar.f391595b = l16.longValue();
            }
            arrayList4.add(aVar);
            i18 = i19;
        }
        kotlinx.coroutines.l.d(d1.a(fVar2), null, null, new d(fVar2, arrayList4, null), 3, null);
        return fVar;
    }
}
