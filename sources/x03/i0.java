package x03;

import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p53.o1;
import p53.p1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class i0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m */
    public static final String f419235m = "https://" + w9.a(R.string.fyl) + "/api?size=%d*%d&center=%f,%f&zoom=%d&referer=weixin";

    /* renamed from: d */
    public final m6 f419236d = new m6(1, "location_worker", 1);

    /* renamed from: e */
    public final LinkedList f419237e = new LinkedList();

    /* renamed from: f */
    public yo4.m f419238f = null;

    /* renamed from: g */
    public final List f419239g = new ArrayList();

    /* renamed from: h */
    public int f419240h = 300;

    /* renamed from: i */
    public int f419241i = 300;

    public i0() {
        j1.d().a(a71.b.CTRL_INDEX, this);
    }

    public static String a(yo4.m mVar) throws NoSuchAlgorithmException {
        String strG = rj.k.g((mVar.toString() + "").getBytes());
        String str = q7.b("StaticMap") + '/' + strG.charAt(0) + strG.charAt(1) + "/" + strG.charAt(3) + strG.charAt(4) + "/";
        if (!w6.k(str)) {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.t(z2VarO.f199953b);
            }
        }
        return str + "static_map_" + strG;
    }

    public final void b(boolean z16, int i16) throws NoSuchAlgorithmException {
        WeakReference weakReference;
        m2.j("MicroMsg.StaticMapServer", "httpgetStaticmapDone %b", Boolean.valueOf(z16));
        List list = this.f419239g;
        if (z16) {
            if (this.f419238f != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    yo4.i iVar = (yo4.i) it.next();
                    if (iVar != null) {
                        String strA = a(this.f419238f);
                        yo4.m mVar = this.f419238f;
                        g0 g0Var = (g0) iVar;
                        if (mVar != null) {
                            HashMap map = g0Var.f419218b;
                            long j16 = mVar.f438237d;
                            if (map.containsKey(Long.valueOf(j16))) {
                                i8 i8Var = (i8) g0Var.f419221e.remove((com.tencent.mm.storage.e8) map.get(Long.valueOf(j16)));
                                if (i8Var != null && (weakReference = (WeakReference) g0Var.f419217a.get(Long.valueOf(i8Var.getMsgId()))) != null && weakReference.get() != null) {
                                    HashMap map2 = g0Var.f419222f;
                                    if (map2.containsKey(Long.valueOf(i8Var.getMsgId()))) {
                                        int iIntValue = ((Integer) map2.remove(Long.valueOf(i8Var.getMsgId()))).intValue();
                                        boolean z17 = i8Var.J0() == 0;
                                        ImageView imageView = (ImageView) weakReference.get();
                                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                                        imageView.setImageBitmap(c2.ya().P3(i8Var.getMsgId(), strA, iIntValue, g0Var.f419224h, g0Var.f419225i, z17));
                                        WeakReference weakReference2 = (WeakReference) g0Var.f419219c.remove(Long.valueOf(i8Var.getMsgId()));
                                        if (weakReference2 != null && weakReference2.get() != null) {
                                            ((ProgressBar) weakReference2.get()).setVisibility(8);
                                        }
                                        WeakReference weakReference3 = (WeakReference) g0Var.f419220d.remove(Long.valueOf(i8Var.getMsgId()));
                                        if (weakReference3 != null && weakReference3.get() != null) {
                                            ((ImageView) weakReference3.get()).setVisibility(0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (this.f419238f != null) {
            Iterator it5 = ((ArrayList) list).iterator();
            while (it5.hasNext()) {
                yo4.i iVar2 = (yo4.i) it5.next();
                if (iVar2 != null) {
                    yo4.m mVar2 = this.f419238f;
                    g0 g0Var2 = (g0) iVar2;
                    if (mVar2 != null) {
                        HashMap map3 = g0Var2.f419218b;
                        long j17 = mVar2.f438237d;
                        if (map3.containsKey(Long.valueOf(j17))) {
                            i8 i8Var2 = (i8) g0Var2.f419221e.remove((com.tencent.mm.storage.e8) map3.get(Long.valueOf(j17)));
                            if (i8Var2 != null) {
                                if (i8Var2.f2() < 0 || i8Var2.f2() > 5) {
                                    sn0.f0 f0Var = sn0.g0.U0;
                                    if (f0Var.h()) {
                                        l8 l8VarD = o1.f324448a.d(i8Var2);
                                        l8VarD.f183608h = 0;
                                        p1.a(l8VarD, i8Var2);
                                    }
                                    i8Var2.M = 0;
                                    i8Var2.f253154r = true;
                                    int iF2 = i8Var2.f2() + 1;
                                    if (f0Var.h()) {
                                        l8 l8VarD2 = o1.f324448a.d(i8Var2);
                                        l8VarD2.f183608h = iF2;
                                        p1.a(l8VarD2, i8Var2);
                                    }
                                    i8Var2.M = iF2;
                                    i8Var2.f253154r = true;
                                    if (j1.a()) {
                                        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8Var2.getMsgId(), i8Var2, true);
                                        m2.j("MicroMsg.StaticMapMsgLogic", "on error count %d", Integer.valueOf(i8Var2.f2()));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f419238f = null;
        d();
    }

    public void c(yo4.i iVar) {
        ArrayList arrayList = (ArrayList) this.f419239g;
        arrayList.remove(iVar);
        m2.j("MicroMsg.StaticMapServer", "removeCallback " + arrayList.size(), null);
        if (arrayList.size() == 0) {
            m2.j("MicroMsg.StaticMapServer", "clean task", null);
            this.f419237e.clear();
            this.f419238f = null;
            m2.j("MicroMsg.StaticMapServer", "stop static map server", null);
            j1.d().s(a71.b.CTRL_INDEX, this);
        }
    }

    public final void d() {
        int iIntValue;
        if (this.f419238f == null) {
            LinkedList linkedList = this.f419237e;
            if (linkedList.size() > 0) {
                this.f419238f = (yo4.m) linkedList.removeFirst();
                try {
                    String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("StaticMapGetClient");
                    boolean z16 = x8.f182599a;
                    if (strD == null) {
                        strD = "";
                    }
                    iIntValue = Integer.valueOf(strD).intValue();
                } catch (Exception unused) {
                    iIntValue = 0;
                }
                m2.j("MicroMsg.StaticMapServer", "run local %d", Integer.valueOf(iIntValue));
                if (iIntValue == 0) {
                    yo4.m mVar = this.f419238f;
                    j1.d().g(new z(mVar.f438234a, mVar.f438235b, mVar.f438236c + 1, 0, this.f419240h, this.f419241i, a(mVar), k2.d()));
                    return;
                }
                int i16 = this.f419240h;
                int i17 = this.f419241i;
                while (i16 * i17 > 270000) {
                    i16 = (int) (i16 / 1.2d);
                    i17 = (int) (i17 / 1.2d);
                }
                boolean zP0 = x8.P0(com.tencent.mm.sdk.platformtools.a3.f181960a);
                m6 m6Var = this.f419236d;
                if (zP0) {
                    m6Var.a(new h0(this, true, String.format("https://maps.googleapis.com/maps/api/staticmap?size=%dx%d&center=%f,%f&zoom=%d&format=jpg&language=%s&sensor=true", Integer.valueOf(i16), Integer.valueOf(i17), Float.valueOf(this.f419238f.f438234a), Float.valueOf(this.f419238f.f438235b), Integer.valueOf(this.f419238f.f438236c), k2.d()), a(this.f419238f)));
                } else {
                    m6Var.a(new h0(this, false, String.format(f419235m, Integer.valueOf(i16), Integer.valueOf(i17), Float.valueOf(this.f419238f.f438235b), Float.valueOf(this.f419238f.f438234a), Integer.valueOf(this.f419238f.f438236c)), a(this.f419238f)));
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws NoSuchAlgorithmException {
        if (n1Var.getType() == 648) {
            if (i16 == 0 && i17 == 0 && this.f419238f != null) {
                b(true, i16);
            } else {
                b(false, i16);
            }
        }
    }
}
