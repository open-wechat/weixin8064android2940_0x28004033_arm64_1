package x03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes7.dex */
public class g0 implements yo4.i {

    /* renamed from: a */
    public final HashMap f419217a = new HashMap();

    /* renamed from: b */
    public final HashMap f419218b = new HashMap();

    /* renamed from: c */
    public final HashMap f419219c = new HashMap();

    /* renamed from: d */
    public final HashMap f419220d = new HashMap();

    /* renamed from: e */
    public final HashMap f419221e = new HashMap();

    /* renamed from: f */
    public final HashMap f419222f = new HashMap();

    /* renamed from: g */
    public final HashSet f419223g = new HashSet();

    /* renamed from: h */
    public int f419224h = 300;

    /* renamed from: i */
    public int f419225i = 300;

    public g0() {
        a();
    }

    public void a() {
        i0 i0VarMa = j0.ma();
        ArrayList arrayList = (ArrayList) i0VarMa.f419239g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (equals((yo4.i) it.next())) {
                return;
            }
        }
        arrayList.add(this);
        m2.j("MicroMsg.StaticMapServer", "addMapCallBack " + arrayList.size(), null);
        if (arrayList.size() == 1) {
            j1.d().a(a71.b.CTRL_INDEX, i0VarMa);
        }
    }
}
