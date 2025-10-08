package t32;

import com.tencent.mm.plugin.finder.storage.a30;
import dz0.w6;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class h0 implements wm.b {

    /* renamed from: a */
    public final String f360439a;

    /* renamed from: b */
    public final int f360440b;

    /* renamed from: c */
    public final int f360441c;

    public h0(String finderDefaultUsername, int i16, int i17) {
        kotlin.jvm.internal.o.g(finderDefaultUsername, "finderDefaultUsername");
        this.f360439a = finderDefaultUsername;
        this.f360440b = i16;
        this.f360441c = i17;
    }

    @Override // wm.b
    public List a(int i16) {
        ht4.l0 l0VarC = c();
        kotlin.jvm.internal.o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderConversationStorage");
        return ((a30) l0VarC).d1(this.f360439a, i16, 60, ph5.n0.P0(d()), this.f360441c);
    }

    @Override // wm.b
    public List b() {
        ht4.l0 l0VarC = c();
        kotlin.jvm.internal.o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderConversationStorage");
        return ((a30) l0VarC).d1(this.f360439a, 0, 15, ph5.n0.P0(d()), this.f360441c);
    }

    @Override // wm.b
    public ht4.l0 c() {
        return ((w6) bv4.n0.c(w6.class)).Jc();
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList(2);
        int i16 = this.f360440b;
        int i17 = this.f360441c;
        if (i17 == 2) {
            if (i16 == 1) {
                arrayList.add(2);
                ht4.l0 l0VarC = c();
                kotlin.jvm.internal.o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderConversationStorage");
                if (((a30) l0VarC).R0(i17, this.f360439a) > 0) {
                    arrayList.add(100);
                }
            } else if (i16 == 2) {
                arrayList.add(1);
            } else if (i16 == 3) {
                arrayList.add(3);
            }
        } else if (i16 == 1) {
            arrayList.add(2);
            arrayList.add(200);
        } else if (i16 != 3) {
            arrayList.add(1);
        } else {
            arrayList.add(3);
        }
        return arrayList;
    }
}
