package te2;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import wq4.a34;
import wq4.du0;
import wq4.oy3;
import wq4.v05;
import wq4.x24;
import wq4.xr1;
import x52.nl;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: r */
    public static final a f363896r = new a(null);

    /* renamed from: s */
    public static final int f363897s;

    /* renamed from: t */
    public static final int[] f363898t;

    /* renamed from: u */
    public static final ArrayList f363899u;

    /* renamed from: a */
    public final xr1 f363900a;

    /* renamed from: b */
    public final xr1 f363901b;

    /* renamed from: c */
    public final xr1 f363902c;

    /* renamed from: d */
    public List f363903d;

    /* renamed from: e */
    public List f363904e;

    /* renamed from: f */
    public v05 f363905f;

    /* renamed from: g */
    public final boolean f363906g;

    /* renamed from: h */
    public final boolean f363907h;

    /* renamed from: i */
    public final LinkedList f363908i;

    /* renamed from: j */
    public final LinkedList f363909j;

    /* renamed from: k */
    public final LinkedList f363910k;

    /* renamed from: l */
    public final oh5.g f363911l;

    /* renamed from: m */
    public int f363912m;

    /* renamed from: n */
    public int f363913n;

    /* renamed from: o */
    public List f363914o;

    /* renamed from: p */
    public int f363915p;

    /* renamed from: q */
    public boolean f363916q;

    static {
        nl nlVar = nl.f420402a;
        f363897s = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_lottery_duration, 15);
        f363898t = new int[]{2, 1, 3, 4, 6};
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dpi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dpf);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        b bVar = new b(string, string2, 0, true, true, 0, 0, null, 224, null);
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dpj);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dpg);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        b bVar2 = new b(string3, string4, 1, true, false, 0, 0, null, 224, null);
        String string5 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dpk);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        String string6 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dph);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        f363899u = ph5.c0.d(bVar, bVar2, new b(string5, string6, 2, true, false, 0, 0, null, 224, null));
    }

    public e() throws Resources.NotFoundException {
        du0 du0Var;
        oy3 oy3Var;
        du0 du0Var2;
        oy3 oy3Var2;
        xr1 xr1Var = new xr1();
        xr1Var.set(0, 0);
        this.f363900a = xr1Var;
        xr1 xr1Var2 = new xr1();
        xr1Var2.set(0, 1);
        xr1Var2.set(1, new a34());
        this.f363901b = xr1Var2;
        xr1 xr1Var3 = new xr1();
        xr1Var3.set(0, 2);
        x24 x24Var = new x24();
        x24Var.set(0, -1);
        xr1Var3.set(2, x24Var);
        this.f363902c = xr1Var3;
        this.f363903d = ph5.z.s0(f363898t);
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f363904e = p0Var;
        this.f363908i = new LinkedList();
        this.f363909j = new LinkedList();
        this.f363910k = new LinkedList();
        this.f363911l = oh5.h.a(c.f363878d);
        this.f363912m = 1;
        this.f363913n = 0;
        this.f363914o = p0Var;
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 512);
        this.f363906g = z16;
        tb2.e eVar2 = tb2.e.f363001m;
        boolean z17 = !ah0.v.y(eVar2 != null ? ((zd2.v0) eVar2.a(zd2.v0.class)).f444195p : 0, 8);
        this.f363907h = z17;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarV2 = k12.a.v2(bVar, false, 1, null);
        int i16 = (bVarV2 == null || (du0Var2 = bVarV2.field_liveInfo) == null || (oy3Var2 = (oy3) du0Var2.getCustom(4)) == null) ? 0 : oy3Var2.f406886e;
        this.f363912m = i16 == 0 ? 1 : i16;
        q12.b bVarV22 = k12.a.v2(bVar, false, 1, null);
        long j16 = (bVarV22 == null || (du0Var = bVarV22.field_liveInfo) == null || (oy3Var = (oy3) du0Var.getCustom(4)) == null) ? 0L : oy3Var.f406885d;
        boolean zY = ah0.v.y((int) j16, 1);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "setEnableRepeatLottery enableRepeatLottery:" + zY, null);
        this.f363916q = zY;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "initLiveLotterySetting lotteryType:" + i16 + ", setting_flag:" + j16, null);
        e();
        this.f363913n = 0;
        f(0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "init enableLike:" + z16 + ",enableComment:" + z17 + ",enableRepeatLottery:" + this.f363916q + ",currentLotteryType:" + this.f363912m, null);
    }

    public final b a() throws Resources.NotFoundException {
        LinkedList<b> linkedList = this.f363908i;
        if (linkedList.isEmpty()) {
            e();
        }
        Object obj = null;
        for (b bVar : linkedList) {
            if (bVar.f363867c == this.f363912m) {
                obj = bVar;
            }
        }
        if (obj == null && (!linkedList.isEmpty())) {
            obj = linkedList.get(0);
            this.f363912m = ((b) linkedList.get(0)).f363867c;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "getLastLotteryType currentLotteryTypeItem:" + obj, null);
        return (b) obj;
    }

    public final int b() {
        Object next;
        Iterator it = this.f363904e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b) next).f363867c == this.f363915p) {
                break;
            }
        }
        if (next != null) {
            return this.f363915p;
        }
        b bVar = (b) ph5.n0.X(this.f363904e);
        if (bVar != null) {
            return bVar.f363867c;
        }
        return 0;
    }

    public final int c() {
        Object next;
        Iterator it = this.f363904e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b) next).f363867c == b()) {
                break;
            }
        }
        b bVar = (b) next;
        int i16 = bVar != null ? bVar.f363871g : 0;
        if (i16 > 0) {
            return i16 / 60;
        }
        return 3;
    }

    public final int d() {
        int i16;
        oh5.f0 f0Var;
        oy3 oy3Var;
        tb2.e eVar = tb2.e.f363001m;
        if (eVar == null || (oy3Var = ((qe2.z2) eVar.a(qe2.z2.class)).f336344r) == null) {
            i16 = 0;
            f0Var = null;
        } else {
            if (this.f363916q) {
                int i17 = (int) oy3Var.f406885d;
                Pattern pattern = ah0.v.f3296a;
                i16 = i17 | 1;
            } else {
                int i18 = (int) oy3Var.f406885d;
                Pattern pattern2 = ah0.v.f3296a;
                i16 = i18 & (-2);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var != null) {
            return i16;
        }
        if (this.f363916q) {
            Pattern pattern3 = ah0.v.f3296a;
            return i16 | 1;
        }
        Pattern pattern4 = ah0.v.f3296a;
        return i16 & (-2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.e.e():void");
    }

    public final void f(int i16) {
        this.f363913n = i16;
        for (b bVar : (ArrayList) ((oh5.n) this.f363911l).getValue()) {
            bVar.f363869e = bVar.f363867c == i16;
        }
    }

    public final void g(int i16) {
        this.f363915p = i16;
        for (b bVar : this.f363904e) {
            bVar.f363869e = bVar.f363867c == i16;
        }
    }
}
