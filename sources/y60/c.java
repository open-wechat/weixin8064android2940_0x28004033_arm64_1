package y60;

import com.tencent.mm.pluginsdk.ui.otherway.u;
import java.util.ArrayList;
import kotlin.jvm.internal.q;
import ph5.n0;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f430146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0);
        this.f430146d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f430146d;
        gVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (u uVar : gVar.f430152c) {
            String strA = gVar.a(uVar, i16);
            if (strA != null) {
                gVar.f430159j.put(uVar.b(), Integer.valueOf(i16));
                i16++;
                arrayList.add(strA);
            }
        }
        return n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
    }
}
