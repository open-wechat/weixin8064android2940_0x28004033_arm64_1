package bf;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f15005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t21.h f15006e;

    public x0(c1 c1Var, t21.h hVar) {
        this.f15005d = c1Var;
        this.f15006e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set stringSet;
        StringBuilder sb6 = new StringBuilder("VideoCastDeviceManager.saveDevice");
        c1 c1Var = this.f15005d;
        sb6.append(c1Var.f14865a);
        String string = sb6.toString();
        r4 r4VarD = c1Var.d();
        List listT0 = (r4VarD == null || (stringSet = r4VarD.getStringSet(string, null)) == null) ? null : ph5.n0.T0(stringSet);
        t21.c cVar = this.f15006e.f360317a;
        String str = cVar != null ? cVar.f360311i : null;
        if (listT0 == null) {
            r4 r4VarD2 = c1Var.d();
            if (r4VarD2 != null) {
                t0.d dVar = new t0.d(0);
                dVar.add(str);
                ((r4) r4VarD2.putStringSet(string, dVar)).putLong(str, System.currentTimeMillis());
                return;
            }
            return;
        }
        if (listT0.contains(str)) {
            r4 r4VarD3 = c1Var.d();
            if (r4VarD3 != null) {
                r4VarD3.putLong(str, System.currentTimeMillis());
                return;
            }
            return;
        }
        if (2 <= listT0.size()) {
            if (listT0.size() > 1) {
                ph5.g0.t(listT0, new w0(c1Var));
            }
            r4 r4VarD4 = c1Var.d();
            if (r4VarD4 != null) {
                r4VarD4.R((String) listT0.get(0));
            }
            listT0.remove(0);
        }
        listT0.add(str);
        r4 r4VarD5 = c1Var.d();
        if (r4VarD5 != null) {
            ((r4) r4VarD5.putStringSet(string, ph5.n0.V0(listT0))).putLong(str, System.currentTimeMillis());
        }
    }
}
