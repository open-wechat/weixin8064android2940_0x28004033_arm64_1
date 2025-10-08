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
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f354261d;

    /* renamed from: e */
    public final /* synthetic */ String f354262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, String str) {
        super(0);
        this.f354261d = sVar;
        this.f354262e = str;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ArrayList arrayList;
        boolean zA = j1.a();
        s sVar = this.f354261d;
        if (zA) {
            String str = j1.u().e() + "music/cover/";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j1.u().e() + "music/cover/");
            sb6.append("mv_default_video/");
            String string = sb6.toString();
            w6.f(string);
            int iR = w6.R(this.f354262e, str);
            String str2 = sVar.f354265d;
            StringBuilder sb7 = new StringBuilder("handleDefaultVideoZip ");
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
        } else {
            m2.e(sVar.f354265d, "handleDefaultVideoZip acc not ready", null);
        }
        return f0.f319900a;
    }
}
