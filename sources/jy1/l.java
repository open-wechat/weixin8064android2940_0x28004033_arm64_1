package jy1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class l implements ie0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f284644a;

    public l(m mVar) {
        this.f284644a = mVar;
    }

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        px1.f fVar;
        px1.f fVar2;
        px1.f fVar3;
        px1.f fVar4;
        px1.f fVar5;
        if (str.startsWith("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI") || str.startsWith("com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC")) {
            m mVar = this.f284644a;
            if (mVar.f284647c == null) {
                return;
            }
            if (str4.equals("smoothScrollToPosition")) {
                if (objArr == null || objArr.length < 1) {
                    return;
                }
                f fVar6 = mVar.f284647c;
                int iIntValue = ((Integer) objArr[0]).intValue();
                p pVar = (p) fVar6;
                pVar.getClass();
                m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, smoothScrollToPosition: %d", Integer.valueOf(iIntValue));
                q qVar = pVar.f284675a;
                j jVarB = qVar.b(qVar.f284677d);
                if (jVarB == null || (fVar5 = jVarB.f284639d) == null) {
                    return;
                }
                fVar5.f331659p = iIntValue;
                return;
            }
            if (str4.equals("smoothScrollToPositionFromTop")) {
                if (objArr == null || objArr.length < 2) {
                    return;
                }
                f fVar7 = mVar.f284647c;
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                p pVar2 = (p) fVar7;
                pVar2.getClass();
                m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, smoothScrollToPositionFromTop: %d", Integer.valueOf(iIntValue2));
                q qVar2 = pVar2.f284675a;
                j jVarB2 = qVar2.b(qVar2.f284677d);
                if (jVarB2 == null || (fVar4 = jVarB2.f284639d) == null) {
                    return;
                }
                fVar4.f331659p = iIntValue2;
                return;
            }
            if (str4.equals("scrollToTop")) {
                if (objArr == null || objArr.length < 1) {
                    return;
                }
                f fVar8 = mVar.f284647c;
                p pVar3 = (p) fVar8;
                pVar3.getClass();
                m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, scrollToTop...", null);
                q qVar3 = pVar3.f284675a;
                j jVarB3 = qVar3.b(qVar3.f284677d);
                if (jVarB3 == null || (fVar3 = jVarB3.f284639d) == null) {
                    return;
                }
                fVar3.f331659p = 0;
                return;
            }
            if (str4.equals("scrollToPositionWithOffset")) {
                if (objArr == null || objArr.length < 1) {
                    return;
                }
                f fVar9 = mVar.f284647c;
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                p pVar4 = (p) fVar9;
                pVar4.getClass();
                m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, scrollToPositionWithOffset: %d", Integer.valueOf(iIntValue3));
                q qVar4 = pVar4.f284675a;
                j jVarB4 = qVar4.b(qVar4.f284677d);
                if (jVarB4 == null || (fVar2 = jVarB4.f284639d) == null) {
                    return;
                }
                fVar2.f331659p = iIntValue3;
                return;
            }
            if (!str4.equals("scrollToPosition") || objArr == null || objArr.length < 1) {
                return;
            }
            f fVar10 = mVar.f284647c;
            int iIntValue4 = ((Integer) objArr[0]).intValue();
            p pVar5 = (p) fVar10;
            pVar5.getClass();
            m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, scrollToPosition: %d", Integer.valueOf(iIntValue4));
            q qVar5 = pVar5.f284675a;
            j jVarB5 = qVar5.b(qVar5.f284677d);
            if (jVarB5 == null || (fVar = jVarB5.f284639d) == null) {
                return;
            }
            fVar.f331659p = iIntValue4;
        }
    }
}
