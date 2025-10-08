package io2;

import android.text.Editable;
import com.tencent.mm.plugin.finder.assist.LocalFinderAtContactParcel;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import j42.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import ph5.h0;
import wq4.k04;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public int f271715d;

    /* renamed from: e, reason: collision with root package name */
    public int f271716e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f271712a = new HashMap(5);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f271713b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f271714c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f271717f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f271718g = new HashMap();

    public final void a(k04 k04Var) {
        if (k04Var != null) {
            HashMap map = this.f271712a;
            String string = k04Var.getString(2);
            if (string == null) {
                string = "";
            }
            map.put(string, k04Var);
        }
    }

    public final void b(String curDesc, Editable s16) {
        kotlin.jvm.internal.o.g(curDesc, "curDesc");
        kotlin.jvm.internal.o.g(s16, "s");
        ArrayList arrayList = this.f271713b;
        arrayList.clear();
        ArrayList arrayList2 = this.f271714c;
        arrayList2.clear();
        oh5.l lVarH = q0.h(curDesc, this.f271712a, true, new c(s16));
        arrayList.addAll((Collection) lVarH.f319907d);
        arrayList2.addAll((Collection) lVarH.f319908e);
        h0.A(this.f271717f, new b(this));
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f271713b;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            k04 k04Var = (k04) it.next();
            arrayList.add(k04Var);
            ArrayList arrayList3 = (ArrayList) this.f271718g.get(k04Var.getString(2));
            if (arrayList3 == null) {
                k04Var.set(5, 5);
            } else if (arrayList3.size() > 0) {
                Object objRemove = arrayList3.remove(0);
                kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                k04Var.set(5, Integer.valueOf(((Number) objRemove).intValue()));
            }
        }
        return arrayList2;
    }

    public final void d(int i16, String nickname) {
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f271715d++;
        if (i16 != 0) {
            this.f271716e++;
            this.f271717f.add(new oh5.l(nickname, Integer.valueOf(i16)));
            HashMap map = this.f271718g;
            ArrayList arrayList = (ArrayList) map.get(nickname);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(Integer.valueOf(i16));
            map.put(nickname, arrayList);
        }
    }

    public final k04 e(LocalFinderAtContactParcel localFinderAtContactParcel) {
        k04 k04Var = new k04();
        k04Var.set(0, localFinderAtContactParcel.f96496d);
        k04Var.set(1, localFinderAtContactParcel.f96497e);
        k04Var.set(2, localFinderAtContactParcel.f96498f);
        k04Var.set(7, Integer.valueOf(localFinderAtContactParcel.f96502m));
        byte[] bArr = localFinderAtContactParcel.f96499g;
        if (bArr != null) {
            try {
                FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
                finderAuthInfo.parseFrom(bArr);
                k04Var.set(3, finderAuthInfo);
            } catch (Exception e16) {
                k04Var.set(3, null);
                m2.e("Finder.FinderAtManager", "transformToLocalFinderAtContact FinderAuthInfo parseFrom:%s", e16.getMessage());
            }
        }
        k04Var.set(4, Long.valueOf(localFinderAtContactParcel.f96500h));
        return k04Var;
    }
}
