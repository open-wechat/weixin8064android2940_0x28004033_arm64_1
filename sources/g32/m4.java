package g32;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f235558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f235559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.u f235560f;

    public m4(String str, al2 al2Var, di5.u uVar) {
        this.f235558d = str;
        this.f235559e = al2Var;
        this.f235560f = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("verify ");
        String str = this.f235558d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingVerifier", sb6.toString(), null);
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderExtendedReadingPrefix");
            if (x8.K0(strD)) {
                strD = "https://" + w9.a(R.string.fy9) + ';';
            }
            kotlin.jvm.internal.o.d(strD);
            List listA0 = wk5.n0.a0(wk5.n0.q0(strD).toString(), new char[]{';'}, false, 0, 6, null);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listA0) {
                if (!x8.K0(wk5.n0.q0((String) obj).toString())) {
                    arrayList.add(obj);
                }
            }
            boolean z16 = false;
            for (String str2 : arrayList) {
                String lowerCase = str.toLowerCase();
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                if (wk5.i0.w(lowerCase, wk5.n0.q0(str2).toString(), false)) {
                    z16 = true;
                }
            }
            if (z16) {
                new s3(1, this.f235558d, 0, null, this.f235559e, null, null, 108, null).j().K(new l4(this.f235560f, str));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingVerifier", "scheme or host not valid", null);
            di5.u uVar = this.f235560f;
            Map map = n4.f235582a;
            uVar.K(Integer.valueOf(n4.f235583b), "", this.f235558d, "", 0, 2, null);
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderExtendReadingVerifier", e16, "MalformedURLException", new Object[0]);
            di5.u uVar2 = this.f235560f;
            Map map2 = n4.f235582a;
            uVar2.K(Integer.valueOf(n4.f235583b), "", this.f235558d, "", 0, 2, null);
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderExtendReadingVerifier", e17, "IOException", new Object[0]);
            di5.u uVar3 = this.f235560f;
            Map map3 = n4.f235582a;
            uVar3.K(Integer.valueOf(n4.f235584c), "", this.f235558d, "", 0, 2, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderExtendReadingVerifier", th6, "Throwable", new Object[0]);
            di5.u uVar4 = this.f235560f;
            Map map4 = n4.f235582a;
            uVar4.K(Integer.valueOf(n4.f235584c), "", this.f235558d, "", 0, 2, null);
        }
    }
}
