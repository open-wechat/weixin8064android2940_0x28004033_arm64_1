package b1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10844a;

    /* renamed from: b, reason: collision with root package name */
    public final u1[] f10845b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10846c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10847d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10848e;

    /* renamed from: f, reason: collision with root package name */
    public final i3.s f10849f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10850g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10851h;

    /* renamed from: i, reason: collision with root package name */
    public final int f10852i;

    /* renamed from: j, reason: collision with root package name */
    public final int f10853j;

    public w1(int i16, u1[] u1VarArr, List list, boolean z16, int i17, i3.s sVar, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this.f10844a = i16;
        this.f10845b = u1VarArr;
        this.f10846c = list;
        this.f10847d = z16;
        this.f10848e = i17;
        this.f10849f = sVar;
        this.f10850g = i18;
        this.f10851h = i19;
        int iMax = 0;
        for (u1 u1Var : u1VarArr) {
            iMax = Math.max(iMax, u1Var.f10831m);
        }
        this.f10852i = iMax;
        this.f10853j = iMax + this.f10850g;
    }

    public final List a(int i16, int i17, int i18) {
        u1[] u1VarArr = this.f10845b;
        ArrayList arrayList = new ArrayList(u1VarArr.length);
        int length = u1VarArr.length;
        int i19 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i19 < length) {
            u1 u1Var = u1VarArr[i19];
            int i29 = i26 + 1;
            int i36 = (int) ((d) this.f10846c.get(i26)).f10628a;
            int i37 = this.f10849f == i3.s.Rtl ? (this.f10848e - i27) - i36 : i27;
            int i38 = this.f10844a;
            boolean z16 = this.f10847d;
            q0 q0VarA = u1Var.a(i16, i28, i17, i18, z16 ? i38 : i37, z16 ? i37 : i38, this.f10852i);
            i28 += u1Var.f10822d + this.f10851h;
            i27 += i36;
            arrayList.add(q0VarA);
            i19++;
            i26 = i29;
            u1VarArr = u1VarArr;
        }
        return arrayList;
    }
}
