package t42;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class n3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f361113d;

    public n3(o3 o3Var) {
        this.f361113d = o3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        o3 o3Var = this.f361113d;
        y42.l0 l0Var = o3Var.f12658g;
        View view = o3Var.f12655d;
        if (l0Var == null || view == null) {
            return;
        }
        ArrayList arrayList = l0Var.Y;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((y42.l0) next).f429629s == 35 ? 1 : 0) != 0) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() != o3Var.f361133x) {
            com.tencent.mm.sdk.platformtools.m2.j("TAG", "pag size err, need " + o3Var.f361133x + ", but get " + arrayList2.size(), null);
            return;
        }
        for (Object obj : arrayList2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            y42.l0 l0Var2 = (y42.l0) obj;
            Integer num = (Integer) o3Var.f361135z.get(Integer.valueOf(i16));
            PAGView pAGView = (PAGView) view.findViewById(num != null ? num.intValue() : R.id.svy);
            kotlin.jvm.internal.o.d(pAGView);
            o3Var.F(l0Var2, pAGView);
            i16 = i17;
        }
    }
}
