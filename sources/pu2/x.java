package pu2;

import androidx.lifecycle.c1;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import ph5.p0;

/* loaded from: classes9.dex */
public final class x extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f330780d = new i0();

    /* renamed from: e, reason: collision with root package name */
    public final j0 f330781e = new j0();

    /* renamed from: f, reason: collision with root package name */
    public String f330782f;

    /* renamed from: g, reason: collision with root package name */
    public String f330783g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f330784h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f330785i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f330786m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f330787n;

    public x() {
        oh5.i iVar = oh5.i.f319905f;
        this.f330784h = oh5.h.b(iVar, w.f330779d);
        this.f330785i = new ArrayList();
        this.f330786m = oh5.h.b(iVar, p.f330760d);
        this.f330787n = oh5.h.b(iVar, new n(this));
    }

    public static final void A3(x xVar, fu2.e eVar, boolean z16) {
        xVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (z16) {
            String string = a3.f181960a.getString(R.string.a6k);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            arrayList.add(new fu2.c(null, new fu2.e(FlattProperty.PROC_ALL, string, ""), false, 601, 5, null));
        }
        if (eVar != null) {
            arrayList.add(new fu2.c(null, eVar, false, 602, 5, null));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        xVar.f330780d.postValue(fu2.b.a(xVar.B3(), arrayList, null, null, null, 14, null));
    }

    public final fu2.b B3() {
        fu2.b bVar = (fu2.b) this.f330780d.getValue();
        if (bVar != null) {
            return bVar;
        }
        p0 p0Var = p0.f327427d;
        Boolean bool = Boolean.FALSE;
        return new fu2.b(p0Var, new oh5.l(bool, p0Var), new oh5.l(bool, p0Var), new oh5.l(bool, p0Var));
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        String str = this.f330782f;
        if (str != null) {
            m mVar = m.f330752d;
            mVar.c().remove(str);
            mVar.b().remove(str);
        }
        Log.i("GameChatRoom.ChatroomMemberViewModel", "onCleared");
        super.onCleared();
    }
}
