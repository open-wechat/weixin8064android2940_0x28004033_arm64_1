package hh2;

import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import sf2.j5;
import wq4.ac2;
import wq4.i52;
import wq4.m50;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f261669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f261670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f261671f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f261672g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar, boolean z16, int i16, long j16) {
        super(0);
        this.f261669d = zVar;
        this.f261670e = z16;
        this.f261671f = i16;
        this.f261672g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.g byteString;
        LinkedList linkedList;
        z zVar = this.f261669d;
        int i16 = zVar.f261696f;
        boolean z16 = this.f261670e;
        if (z16) {
            byteString = ((fh2.j) zVar.f261697g).f229341g.f();
        } else {
            ac2 ac2Var = zVar.f261709s;
            byteString = ac2Var != null ? ac2Var.getByteString(6) : null;
        }
        String str = (String) ((oh5.n) zVar.f261712v).getValue();
        if (z16) {
            linkedList = new LinkedList();
            linkedList.add(zVar.f261693c.f270044f);
        } else {
            linkedList = new LinkedList();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = zVar.f261706p;
            int size = arrayList2.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i17 = size - 1;
                    Object obj = arrayList2.get(size);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    j5 j5Var = (j5) obj;
                    if (j5Var instanceof vg2.a) {
                        vg2.a aVar = (vg2.a) j5Var;
                        if (!arrayList.contains(Integer.valueOf(aVar.i()))) {
                            if (j5Var instanceof vg2.b) {
                                m50 m50Var = new m50();
                                m50Var.set(0, Integer.valueOf(aVar.i()));
                                m50Var.set(1, aVar.a());
                                m50Var.getList(2).addAll(zVar.d());
                                linkedList.add(m50Var);
                            } else {
                                m50 m50Var2 = new m50();
                                m50Var2.set(0, Integer.valueOf(aVar.i()));
                                m50Var2.set(1, aVar.a());
                                m50Var2.getList(2).addAll(aVar.g());
                                linkedList.add(m50Var2);
                            }
                            arrayList.add(Integer.valueOf(aVar.i()));
                        }
                    }
                    if (i17 < 0) {
                        break;
                    }
                    size = i17;
                }
            }
        }
        LinkedList linkedList2 = linkedList;
        MMActivity mMActivity = zVar.f261691a;
        kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        int a16 = ((MMFinderUI) mMActivity).getA();
        i52 i52Var = new i52();
        int i18 = zVar.f261694d;
        i52Var.set(0, Integer.valueOf(i18));
        if (zVar.f261705o != null && i18 != zVar.e() && zVar.e() != 0) {
            LinkedList list = i52Var.getList(6);
            i52 i52Var2 = new i52();
            i52Var2.set(0, Integer.valueOf(zVar.e()));
            list.add(i52Var2);
        }
        int i19 = this.f261671f;
        kotlin.jvm.internal.o.d(str);
        zg2.a aVar2 = new zg2.a(i19, i16, byteString, str, linkedList2, a16, this.f261672g, null, i52Var, 0, 0.0f, false, null, null, null, false, 65024, null);
        m2.j(zVar.f261695e, "#loadDataWithCgi req=" + aVar2, null);
        return new zg2.c(aVar2, null, zVar.f261691a, 2, null);
    }
}
