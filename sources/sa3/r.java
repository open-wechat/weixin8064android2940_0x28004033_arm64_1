package sa3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import ph5.d0;
import rg0.j1;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f354263d;

    /* renamed from: e */
    public final /* synthetic */ s f354264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, s sVar) {
        super(0);
        this.f354263d = str;
        this.f354264e = sVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ArrayList arrayList;
        String str = j1.u().e() + "music/cover/";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().e() + "music/cover/");
        sb6.append("mv_transition/");
        String string = sb6.toString();
        w6.f(string);
        int iR = w6.R(this.f354263d, str);
        String str2 = this.f354264e.f354265d;
        StringBuilder sb7 = new StringBuilder("handlePagZip ");
        sb7.append(iR);
        sb7.append(' ');
        sb7.append(w6.k(string));
        sb7.append(' ');
        Iterable iterableT = w6.t(string, false);
        if (iterableT != null) {
            arrayList = new ArrayList(d0.q(iterableT, 10));
            Iterator it = iterableT.iterator();
            while (it.hasNext()) {
                arrayList.add(((x1) it.next()).f199917a);
            }
        } else {
            arrayList = null;
        }
        sb7.append(arrayList);
        m2.j(str2, sb7.toString(), null);
        xa3.b.f421869e.a(string);
        return f0.f319900a;
    }
}
