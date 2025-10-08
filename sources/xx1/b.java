package xx1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import h65.j;
import iw1.i0;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.a2;
import wq4.iw2;
import wq4.q96;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: h */
    public static volatile b f428202h;

    /* renamed from: b */
    public i0 f428204b;

    /* renamed from: e */
    public boolean f428207e = false;

    /* renamed from: f */
    public boolean f428208f = false;

    /* renamed from: g */
    public boolean f428209g = true;

    /* renamed from: a */
    public final a f428203a = new a();

    /* renamed from: c */
    public final List f428205c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final List f428206d = new CopyOnWriteArrayList();

    public static b d() {
        if (f428202h == null) {
            synchronized (b.class) {
                if (f428202h == null) {
                    f428202h = new b();
                }
            }
        }
        return f428202h;
    }

    /* JADX WARN: Removed duplicated region for block: B:334:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x045e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(int r20, java.lang.String r21, int r22, long r23) {
        /*
            Method dump skipped, instructions count: 1308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xx1.b.f(int, java.lang.String, int, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xx1.b.a(java.lang.String, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r18, int r19, long r20) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xx1.b.b(java.lang.String, int, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r18, int r19, long r20) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xx1.b.c(java.lang.String, int, long):void");
    }

    public final h65.c e(String str, int i16) {
        a2 a2VarG;
        jx1.c cVarD = jx1.c.d();
        try {
            h65.b bVarF = cVarD.f();
            h65.b bVarE = cVarD.e();
            if (str == null) {
                m2.e("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop: illeagal Event", null);
                return null;
            }
            String str2 = (String) bVarF.a(0);
            if ("com.tencent.mm.plugin.setting.ui.setting.FakeSwitchAccountUI".equals(str2)) {
                m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFakeSwitchAccountUI true", null);
                return null;
            }
            m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop: Resume: %s, Pause: %s, Stop: %s", bVarF, bVarE, str);
            Integer num = (Integer) bVarF.a(1);
            Integer num2 = (Integer) bVarE.a(1);
            boolean z16 = (str.equals(str2) && str.equals(bVarE.a(0))) && (num != null && num2 != null && i16 == num.intValue() && i16 == num2.intValue());
            m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop, case-1\uff1a%b", Boolean.valueOf(z16));
            if (z16 && !"com.tencent.mm.plugin.voip.ui.VideoActivity".equals(str) && !"com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity".equals(str) && (a2VarG = cVarD.g()) != null) {
                q96 q96Var = a2VarG.f394362d;
                m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop isEvent8: %s, %s", q96Var.f408147d, Integer.valueOf(q96Var.f408148e));
                if (a2VarG.f394362d.f408147d.startsWith("com.tencent.mm")) {
                    q96 q96Var2 = a2VarG.f394362d;
                    if (q96Var2.f408148e <= 0 && !q96Var2.f408147d.equals(str)) {
                        m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop isEvent8-1: false", null);
                        z16 = false;
                    }
                } else {
                    m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop: NOT wx activity", null);
                }
            }
            m2.j("HABBYGE-MALI.HellFrontBackMonitor", "isFront2BackOnStop case1 && case2\uff1a%b", Boolean.valueOf(z16));
            return j.d(str, Integer.valueOf(i16), Boolean.valueOf(z16));
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellFrontBackMonitor", e16, "isFront2BackOnStop", new Object[0]);
            g0.INSTANCE.idkeyStat(932L, 43L, 1L, false);
            return null;
        }
    }

    public void g(int i16) {
        a aVar = this.f428203a;
        iw2 iw2VarA = aVar.a();
        if (iw2VarA == null) {
            iw2VarA = new iw2();
        }
        iw2VarA.f401918d = i16;
        aVar.b(iw2VarA);
    }
}
