package rv2;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class k4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f349878d;

    /* renamed from: e */
    public final /* synthetic */ String f349879e;

    /* renamed from: f */
    public final /* synthetic */ l4 f349880f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f349881g;

    /* renamed from: h */
    public final /* synthetic */ int f349882h;

    /* renamed from: i */
    public final /* synthetic */ vt2.i1 f349883i;

    public k4(List list, String str, l4 l4Var, ArrayList arrayList, int i16, vt2.i1 i1Var) {
        this.f349878d = list;
        this.f349879e = str;
        this.f349880f = l4Var;
        this.f349881g = arrayList;
        this.f349882h = i16;
        this.f349883i = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l4 l4Var;
        ArrayList<yu2.a> arrayList;
        String strJ = rg0.j1.b().j();
        yu2.b bVarFa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa();
        kotlin.jvm.internal.o.d(strJ);
        ArrayList arrayList2 = (ArrayList) ((yu2.d) bVarFa).R0(strJ);
        int size = arrayList2.size();
        Iterator it = this.f349878d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            l4Var = this.f349880f;
            arrayList = this.f349881g;
            if (!zHasNext) {
                break;
            }
            vt2.k1 k1Var = (vt2.k1) it.next();
            if (w6.k(k1Var.f386086c)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.f349879e);
                String str = File.separator;
                sb6.append(str);
                String string = sb6.toString();
                if (!x8.K0(k1Var.f386084a)) {
                    string = string + k1Var.f386084a + str;
                }
                yu2.a aVarA = l4Var.a(k1Var, string, strJ);
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MiniGameVideoProcessor", "gamelog.saveToGameCenterLocal, GameExternalService, file not exist path= " + k1Var.f386086c, null);
            }
        }
        int size2 = arrayList.size() + size;
        int i16 = this.f349882h;
        if (size2 > i16) {
            List listSubList = arrayList2.subList(0, (size + arrayList.size()) - i16);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listSubList, 10));
            Iterator it5 = listSubList.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((yu2.a) it5.next()).field_fileId);
            }
            ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).G0(arrayList3);
        }
        ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).O0(arrayList);
        l4Var.b(arrayList, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniGameVideoProcessor", "gamelog.saveToGameCenterLocal, GameExternalService, after insert count  = " + ((ArrayList) ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).R0(strJ)).size(), null);
        vt2.i1 i1Var = this.f349883i;
        if (i1Var != null) {
            i1Var.onSuccess();
        }
        for (yu2.a aVar : arrayList) {
            wv2.b.c(new vd0.b(aVar.field_appId, 0L, 1L, 3, 3, 0, 0, 0, aVar.field_extJsonData, com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX, null));
        }
    }
}
