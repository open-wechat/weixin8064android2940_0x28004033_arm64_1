package r92;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class d {

    /* renamed from: a */
    public f f343552a;

    public View a(int i16) {
        e eVar = (e) this;
        l92.a aVarE = eVar.e(i16);
        int iF = eVar.f(aVarE);
        String str = aVarE.b() + '@' + eVar.f(aVarE) + '@' + aVarE.f296807b.f296835e;
        String strG = eVar.g();
        StringBuilder sb6 = new StringBuilder("getItemView pos: ");
        sb6.append(i16);
        sb6.append(" key: ");
        sb6.append(str);
        sb6.append(" micType: ");
        sb6.append(iF);
        sb6.append(" viewCache: ");
        HashMap map = eVar.f343556e;
        sb6.append(map);
        m2.j(strG, sb6.toString(), null);
        View viewD = (View) map.get(str);
        if (viewD == null) {
            viewD = eVar.d(aVarE, iF);
        }
        o.d(viewD);
        map.put(str, viewD);
        return viewD;
    }

    public abstract g b();

    public abstract void c(int i16, View view);
}
