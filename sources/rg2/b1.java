package rg2;

import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sf2.j5;
import wq4.a02;
import wq4.ac2;
import wq4.m50;

/* loaded from: classes9.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f345660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f345662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f345663g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f345664h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f345665i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f345666m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(boolean z16, z1 z1Var, com.tencent.mm.protobuf.g gVar, int i16, boolean z17, int i17, long j16) {
        super(0);
        this.f345660d = z16;
        this.f345661e = z1Var;
        this.f345662f = gVar;
        this.f345663g = i16;
        this.f345664h = z17;
        this.f345665i = i17;
        this.f345666m = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // di5.a
    public Object invoke() {
        ?? arrayList;
        ac2 ac2Var;
        z1 z1Var = this.f345661e;
        boolean z16 = this.f345660d;
        com.tencent.mm.protobuf.g byteString = (z16 || (ac2Var = z1Var.f345901y) == null) ? null : ac2Var.getByteString(6);
        String str = (String) ((oh5.n) z1Var.O).getValue();
        if (z16) {
            arrayList = ph5.p0.f327427d;
        } else {
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = z1Var.f345887m;
            int size = arrayList3.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i16 = size - 1;
                    Object obj = arrayList3.get(size);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    j5 j5Var = (j5) obj;
                    if (j5Var instanceof vg2.a) {
                        vg2.a aVar = (vg2.a) j5Var;
                        if (!arrayList2.contains(Integer.valueOf(aVar.i()))) {
                            m50 m50Var = new m50();
                            m50Var.set(0, Integer.valueOf(aVar.i()));
                            m50Var.set(1, aVar.a());
                            if (j5Var instanceof vg2.b) {
                                m50Var.getList(2).addAll(z1Var.p());
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    j5 j5Var2 = (j5) it.next();
                                    int iH = j5Var2.h();
                                    if (iH == -9996 || iH == -9994 || iH == -9989 || iH == -9985 || iH == -9984) {
                                        arrayList4.add(j5Var2);
                                    }
                                }
                                m50Var.set(3, Integer.valueOf(arrayList4.size()));
                            } else {
                                m50Var.getList(2).addAll(aVar.g());
                                m50Var.set(3, Integer.valueOf(aVar.c()));
                            }
                            arrayList.add(m50Var);
                            arrayList2.add(Integer.valueOf(aVar.i()));
                        }
                    }
                    if (i16 < 0) {
                        break;
                    }
                    size = i16;
                }
            }
        }
        List list = arrayList;
        MMActivity mMActivity = z1Var.f345863a;
        kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        int a16 = ((MMFinderUI) mMActivity).getA();
        a02 a02Var = z1Var.Z;
        String str2 = z1Var.R;
        com.tencent.mm.protobuf.g gVar = this.f345662f;
        com.tencent.mm.protobuf.g gVar2 = gVar == null ? (z16 && this.f345663g == 0) ? z1Var.N : null : gVar;
        boolean z17 = this.f345664h;
        com.tencent.mm.protobuf.g gVarC = z17 ? bh2.k.f15920a.c() : null;
        int i17 = this.f345663g;
        int i18 = this.f345665i;
        kotlin.jvm.internal.o.d(str);
        zg2.a aVar2 = new zg2.a(i17, i18, byteString, str, list, a16, this.f345666m, a02Var, null, 0, 0.0f, false, str2, gVar2, gVarC, false, 36608, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#loadDataWithCgi needRequestWithMoreObjects=" + z17 + ", req=" + aVar2, null);
        return new zg2.b(aVar2, null, z1Var.f345863a, 2, null);
    }
}
