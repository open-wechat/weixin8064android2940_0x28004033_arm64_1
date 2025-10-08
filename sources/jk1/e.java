package jk1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import hk1.k0;
import java.util.Arrays;
import java.util.GregorianCalendar;
import qp4.m1;
import wq4.nj;

/* loaded from: classes3.dex */
public final class e extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final nj f280497d;

    /* renamed from: e, reason: collision with root package name */
    public final n f280498e;

    /* renamed from: f, reason: collision with root package name */
    public String f280499f;

    public e(nj appMsgInfo, n nVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        String strD;
        n itemType = (i16 & 2) != 0 ? n.f280517f : nVar;
        kotlin.jvm.internal.o.g(appMsgInfo, "appMsgInfo");
        kotlin.jvm.internal.o.g(itemType, "itemType");
        this.f280497d = appMsgInfo;
        this.f280498e = itemType;
        String str = "";
        if (appMsgInfo.f405691h > 0) {
            k0 k0Var = k0.f262371a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long j16 = 1000;
            long j17 = appMsgInfo.f405691h * j16;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            if (j17 >= 3600000) {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
                GregorianCalendar gregorianCalendar3 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
                gregorianCalendar3.setTimeInMillis(j17);
                long timeInMillis = j17 - gregorianCalendar2.getTimeInMillis();
                if (timeInMillis <= 0 || timeInMillis > 86400000) {
                    long j18 = timeInMillis + 86400000;
                    if (j18 <= 0 || j18 > 86400000) {
                        long j19 = timeInMillis + 604800000;
                        if (j19 <= 0 || j19 > 604800000) {
                            boolean zJ = k2.j();
                            if (gregorianCalendar2.get(1) == gregorianCalendar3.get(1)) {
                                if (zJ) {
                                    strD = m1.d(context.getString(R.string.f47982fc2), j17 / j16);
                                    kotlin.jvm.internal.o.d(strD);
                                } else {
                                    strD = String.format("%s %d", Arrays.copyOf(new Object[]{k0Var.a(gregorianCalendar3.get(2)), Integer.valueOf(gregorianCalendar3.get(5))}, 2));
                                    kotlin.jvm.internal.o.f(strD, "format(...)");
                                }
                            } else if (zJ) {
                                strD = m1.d(context.getString(R.string.fcl), j17 / j16);
                                kotlin.jvm.internal.o.d(strD);
                            } else {
                                strD = String.format("%s %d, %d", Arrays.copyOf(new Object[]{k0Var.a(gregorianCalendar3.get(2)), Integer.valueOf(gregorianCalendar3.get(5)), Integer.valueOf(gregorianCalendar3.get(1))}, 3));
                                kotlin.jvm.internal.o.f(strD, "format(...)");
                            }
                        } else {
                            int i17 = gregorianCalendar3.get(7) - 1;
                            strD = a3.f181960a.getResources().getStringArray(R.array.f34874ae)[(i17 != 0 ? i17 : 7) - 1];
                            kotlin.jvm.internal.o.f(strD, "get(...)");
                        }
                    } else {
                        strD = context.getString(R.string.fdi);
                        kotlin.jvm.internal.o.f(strD, "getString(...)");
                    }
                } else {
                    strD = context.getString(R.string.fd_);
                    kotlin.jvm.internal.o.f(strD, "getString(...)");
                }
                str = strD;
            }
        }
        this.f280499f = str;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        nj njVar = this.f280497d;
        String str = njVar.f405689f;
        nj njVar2 = other.f280497d;
        return kotlin.jvm.internal.o.b(str, njVar2.f405689f) && kotlin.jvm.internal.o.b(njVar.f405690g, njVar2.f405690g) && kotlin.jvm.internal.o.b(njVar.f405688e, njVar2.f405688e) && kotlin.jvm.internal.o.b(this.f280499f, other.f280499f);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f280498e.f280519d;
    }

    @Override // pb3.d
    public String v() {
        StringBuilder sb6 = new StringBuilder();
        nj njVar = this.f280497d;
        sb6.append(njVar.f405694n);
        sb6.append(njVar.f405695o);
        sb6.append(njVar.f405696p);
        sb6.append(this.f280499f);
        return sb6.toString();
    }
}
