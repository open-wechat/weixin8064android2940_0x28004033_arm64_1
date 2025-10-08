package eg5;

import gg5.t0;
import gg5.v0;
import gg5.w3;
import gg5.y3;
import java.io.File;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class a0 extends v0 {

    /* renamed from: f */
    public String f221226f = "0";

    @Override // gg5.v0
    public Object d(Object[] objArr) {
        HashMap[] mapArr = (HashMap[]) objArr;
        if (mapArr != null && mapArr.length > 0) {
            HashMap map = mapArr[0];
            if (map != null) {
                String str = (String) map.get("UpdaterCheckType");
                this.f221226f = str;
                if (str == null) {
                    this.f221226f = "0";
                } else if (str.equals("1")) {
                    p.T().O();
                } else if (this.f221226f.equals("2")) {
                    p.T().O();
                    t0.d(93L, 1);
                } else if (this.f221226f.equals("3")) {
                    p.T().i().f247042i = true;
                    t0.d(94L, 1);
                }
            }
            w3.f("XWebRuntimeUpdateChecker", "initConfigs, notifyType:" + this.f221226f + " [0:timer/1:notify/2:force/4:embed/5:config/7:auto]");
        }
        return k() ? 1 : 0;
    }

    @Override // gg5.v0
    public void g(Object obj) {
        if (((Integer) obj).intValue() != 1) {
            h0.a();
            return;
        }
        r rVar = new r();
        rVar.f221265a = y3.a();
        rVar.f221266b = XWalkEnvironment.f321769c.getDir("xwalkconfig", 0).getAbsolutePath() + File.separator + "updateConfig.xml";
        w3.f("XWebRuntimeUpdateChecker", "fetchConfig start, url:" + rVar.f221265a + ", path:" + rVar.f221266b);
        u.k(rVar, new y(this));
    }

    @Override // gg5.v0
    public void h() {
        w3.f("XWebRuntimeUpdater", "notifyUpdateStart");
        h0.d("start", 0, 0);
        fe5.c.b(new c0());
    }

    public boolean k() {
        if (!gg5.z.b()) {
            w3.f("XWebRuntimeUpdateChecker", "checkNeedFetchConfig, false because no network");
            return false;
        }
        if (!(2000 <= XWalkEnvironment.h()) && !p.T().u()) {
            w3.f("XWebRuntimeUpdateChecker", "checkNeedFetchConfig, true because no scheduler and no availableVersion");
            return true;
        }
        if (p.T().b() && !i0.b()) {
            w3.f("XWebRuntimeUpdateChecker", "checkNeedFetchConfig, true because not in updating process and need fetch config");
            return true;
        }
        boolean zB = p.T().B(false);
        boolean zB2 = o.V().B(false);
        if (!zB && !zB2) {
            return false;
        }
        w3.f("XWebRuntimeUpdateChecker", "checkNeedFetchConfig, true because needUpdateRuntime:" + zB + ", needUpdatePredownRuntime:" + zB2);
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:318|(1:320)(2:321|(1:323)(3:324|(1:326)(1:327)|(1:329)(11:331|(1:(3:590|486|(1:488)(2:489|(1:494)(1:493)))(5:333|(1:341)(6:338|584|339|340|(2:344|593)(3:345|(6:373|374|(2:375|(11:377|568|378|(6:564|380|381|411|(2:432|602)(2:433|(2:435|601)(1:599))|436)(16:382|(1:384)|385|586|386|582|387|388|578|389|(3:574|390|(3:392|(3:605|394|608)(6:604|395|396|(4:398|572|399|(1:407))|408|607)|606)(1:603))|409|410|411|(0)(0)|436)|496|576|497|(1:499)(1:500)|(1:502)|(1:507)(2:508|(1:510)(1:512))|511)(2:600|440))|(1:442)(7:443|580|444|(5:447|(2:609|449)(4:450|(1:452)(1:453)|454|(2:610|456)(2:457|(4:611|459|(1:461)(0)|467)(1:613)))|466|467|445)|612|463|(3:470|(1:472)(2:473|(1:475)(2:476|(1:478)(2:479|(1:481))))|(2:591|483)))|484|592)(8:347|(1:349)(1:350)|(0)(3:354|(3:356|(2:371|595)(6:570|360|361|566|362|(2:364|598)(1:596))|372)|594)|374|(3:375|(0)(0)|436)|(0)(0)|484|592)|(1:517)(2:518|(2:520|521)(2:522|(2:528|(3:530|(1:532)(1:(3:554|(1:556)|557)(4:537|(1:539)(1:540)|541|(2:552|553)(4:543|(1:548)(1:549)|(1:551)(0)|553)))|(1:615)(2:560|614))(2:561|562))(2:526|527))))|485)|342|(0)(0)|485))|495|496|576|497|(0)(0)|(0)|(0)(0)|511|(0)(0))))|330|496|576|497|(0)(0)|(0)|(0)(0)|511|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x04ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x04cf, code lost:
    
        gg5.w3.f("XWebRuntimeInstaller", "reportForUpdateRuntimeFromProvider, report error:" + r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x04a5 A[Catch: all -> 0x04ce, TryCatch #6 {all -> 0x04ce, blocks: (B:497:0x044f, B:499:0x04a5, B:502:0x04b4, B:500:0x04ae), top: B:576:0x044f }] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x04ae A[Catch: all -> 0x04ce, TryCatch #6 {all -> 0x04ce, blocks: (B:497:0x044f, B:499:0x04a5, B:502:0x04b4, B:500:0x04ae), top: B:576:0x044f }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x04b4 A[Catch: all -> 0x04ce, TRY_LEAVE, TryCatch #6 {all -> 0x04ce, blocks: (B:497:0x044f, B:499:0x04a5, B:502:0x04b4, B:500:0x04ae), top: B:576:0x044f }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0519 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x02e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(eg5.p r33) {
        /*
            Method dump skipped, instructions count: 1545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg5.a0.l(eg5.p):void");
    }
}
