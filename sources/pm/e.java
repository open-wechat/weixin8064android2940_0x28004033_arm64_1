package pm;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh3.u1;
import r53.t3;

/* loaded from: classes7.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f328681d;

    /* renamed from: e */
    public final /* synthetic */ ns4.d f328682e;

    /* renamed from: f */
    public final /* synthetic */ List f328683f;

    /* renamed from: g */
    public final /* synthetic */ List f328684g;

    /* renamed from: h */
    public final /* synthetic */ List f328685h;

    public e(n nVar, ns4.d dVar, List list, List list2, List list3) {
        this.f328681d = nVar;
        this.f328682e = dVar;
        this.f328683f = list;
        this.f328684g = list2;
        this.f328685h = list3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f328681d;
        if (d3.A4(nVar.f328695b)) {
            String str = this.f328682e.f314064i;
            o.f(str, "getChatroomName(...)");
            nVar.e(str, this.f328683f);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f328684g);
        arrayList.addAll(this.f328685h);
        nVar.getClass();
        r80.e eVar = (r80.e) ((s80.e) n0.c(s80.e.class));
        String str2 = nVar.f328695b;
        com.tencent.mm.roomsdk.model.factory.a aVarA = eVar.aa(str2).a(str2, arrayList, 0, nVar.f328697d);
        aVarA.f181769b = new i(nVar);
        aVarA.f181770c = new j(nVar);
        aVarA.c(nVar.f328694a, nVar.c(R.string.yv), nVar.c(R.string.i4z), true, true, new k(aVarA));
        ((ap3.e) ((t3) n0.c(t3.class))).aa(1);
        ((u1) ((a80.i) n0.c(a80.i.class))).fa(nVar.f328698e, nVar.f328695b);
    }
}
