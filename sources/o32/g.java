package o32;

import androidx.lifecycle.j0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import di5.l;
import iw1.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import p32.k;
import ph5.c0;
import ph5.n0;

/* loaded from: classes6.dex */
public class g extends i implements c75.c {

    /* renamed from: r */
    public static final r4 f316314r = r4.H("FINDER_CONFIG_USER_KEY");

    /* renamed from: g */
    public final Object f316315g;

    /* renamed from: h */
    public String f316316h;

    /* renamed from: i */
    public ArrayList f316317i;

    /* renamed from: m */
    public p32.a f316318m;

    /* renamed from: n */
    public l f316319n;

    /* renamed from: o */
    public final j0 f316320o;

    /* renamed from: p */
    public String f316321p;

    /* renamed from: q */
    public boolean f316322q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Object obj, String title) {
        super(title);
        o.g(title, "title");
        this.f316315g = obj;
        this.f316319n = f.f316313d;
        this.f316320o = new j0();
        this.f316321p = "";
    }

    public static /* synthetic */ g d(g gVar, b0 b0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindExpConfig");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        gVar.c(b0Var, z16);
        return gVar;
    }

    public final g a(String keyName, List configDataList, List configDataNameList) {
        oh5.l lVar;
        o.g(keyName, "keyName");
        o.g(configDataList, "configDataList");
        o.g(configDataNameList, "configDataNameList");
        this.f316316h = keyName;
        ArrayList arrayList = new ArrayList(configDataList.size());
        int i16 = 0;
        for (Object obj : configDataList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            String str = (String) n0.Y(configDataNameList, i16);
            if (str == null) {
                str = "";
            }
            arrayList.add(new oh5.l(obj, str));
            i16 = i17;
        }
        if (this.f316317i == null) {
            this.f316317i = new ArrayList(arrayList.size());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oh5.l lVar2 = (oh5.l) it.next();
            ArrayList arrayList2 = this.f316317i;
            if (arrayList2 != null) {
                arrayList2.add(new p32.a(lVar2.f319907d, (String) lVar2.f319908e, null));
            }
        }
        String str2 = this.f316316h;
        if (str2 != null) {
            Integer numValueOf = Integer.valueOf(f316314r.getInt(str2, -1));
            lVar = new oh5.l(numValueOf, "get from mmkv");
            int iIntValue = numValueOf.intValue();
            ArrayList arrayList3 = this.f316317i;
            if (iIntValue >= (arrayList3 != null ? arrayList3.size() : 0)) {
                lVar = new oh5.l(-1, "reset_default");
            }
        } else {
            lVar = new oh5.l(-1, "default");
        }
        StringBuilder sb6 = new StringBuilder("code:");
        sb6.append(hashCode());
        sb6.append("  keyName ");
        sb6.append(this.f316316h);
        sb6.append(" initChosenIndex ");
        Number number = (Number) lVar.f319907d;
        sb6.append(number.intValue());
        sb6.append(" reason ");
        sb6.append((String) lVar.f319908e);
        sb6.append(" defValue:");
        sb6.append(this.f316315g);
        m2.j("Finder.FinderFakeConfig", sb6.toString(), null);
        this.f316325e = number.intValue();
        return this;
    }

    public final g b(String dyConfigKey) {
        o.g(dyConfigKey, "dyConfigKey");
        this.f316318m = new p32.g(this.f316315g, dyConfigKey, new b(this));
        return this;
    }

    public final g c(b0 expKey, boolean z16) {
        o.g(expKey, "expKey");
        this.f316318m = new p32.i(z16, this.f316315g, expKey, new c(this));
        return this;
    }

    public final g e(int i16, String exptKey) {
        o.g(exptKey, "exptKey");
        this.f316318m = new p32.c(this.f316315g, i16, exptKey, new d(this));
        return this;
    }

    public final g f(l clickListener) {
        o.g(clickListener, "clickListener");
        this.f316319n = clickListener;
        return this;
    }

    public final g g(int i16, String exptKey) {
        o.g(exptKey, "exptKey");
        this.f316318m = new k(this.f316315g, i16, exptKey, new e(this));
        return this;
    }

    @Override // c75.c
    public long getItemId() {
        String str = this.f316316h;
        int iHashCode = str != null ? str.hashCode() : 0;
        return iHashCode + (this.f316315g != null ? r2.hashCode() : 0);
    }

    public int h() {
        return 0;
    }

    public List i() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = this.f316317i;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                linkedList.add(((p32.a) it.next()).f324077b);
            }
        }
        p32.a aVar = this.f316318m;
        if (aVar != null) {
            linkedList.add(aVar.f324077b + ':' + aVar.c());
        }
        return linkedList;
    }

    public final g j() {
        p32.a aVar = this.f316318m;
        if (aVar != null) {
            aVar.b();
        }
        return this;
    }

    public void k(int i16) {
        p32.a aVar;
        ArrayList arrayList = this.f316317i;
        int i17 = i16 > (arrayList != null ? arrayList.size() : 0) ? -1 : i16;
        this.f316325e = i17;
        ArrayList arrayList2 = this.f316317i;
        if (arrayList2 != null && (aVar = (p32.a) n0.Y(arrayList2, i17)) != null) {
            this.f316320o.setValue(aVar.c());
        }
        String str = this.f316316h;
        if (str != null) {
            f316314r.putInt(str, i16);
        }
        String str2 = z.f182616a;
        this.f316319n.invoke(Integer.valueOf(i16));
    }

    public void m() {
        m2.j("Finder.FinderFakeConfig", "code:" + hashCode() + "  keyName " + this.f316316h + " reset", null);
        this.f316325e = -1;
        String str = this.f316316h;
        if (str != null) {
            f316314r.putInt(str, -1);
        }
    }

    public String n() {
        p32.a aVar = this.f316318m;
        if (aVar != null) {
            String str = aVar.f324077b + ':' + aVar.c();
            if (str != null) {
                return str;
            }
        }
        return "None";
    }

    public final g o(String tag) {
        o.g(tag, "tag");
        this.f316321p = tag;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p() {
        /*
            r3 = this;
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = vs4.c.a()
            r1 = 0
            if (r0 == 0) goto L38
            int r0 = r3.f316325e
            r2 = -1
            if (r0 == r2) goto L38
            java.util.ArrayList r2 = r3.f316317i
            if (r2 == 0) goto L17
            int r2 = r2.size()
            goto L18
        L17:
            r2 = 0
        L18:
            if (r0 >= r2) goto L38
            int r0 = r3.f316325e
            if (r0 >= 0) goto L1f
            goto L38
        L1f:
            java.util.ArrayList r2 = r3.f316317i
            if (r2 == 0) goto L48
            java.lang.Object r0 = ph5.n0.Y(r2, r0)
            p32.a r0 = (p32.a) r0
            if (r0 == 0) goto L48
            oh5.l r1 = new oh5.l
            java.lang.Object r0 = r0.c()
            java.lang.String r2 = "userConfig"
            r1.<init>(r0, r2)
            goto L48
        L38:
            p32.a r0 = r3.f316318m
            if (r0 == 0) goto L48
            oh5.l r1 = new oh5.l
            java.lang.Object r0 = r0.c()
            java.lang.String r2 = "svrConfig"
            r1.<init>(r0, r2)
        L48:
            if (r1 != 0) goto L53
            oh5.l r1 = new oh5.l
            java.lang.Object r0 = r3.f316315g
            java.lang.String r2 = "defaultValue"
            r1.<init>(r0, r2)
        L53:
            java.lang.Object r0 = r1.f319907d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.g.p():java.lang.Object");
    }
}
