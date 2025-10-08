package y62;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import wq4.ov1;
import wq4.rv1;

/* loaded from: classes.dex */
public final class lr implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ pr f431207d;

    public lr(pr prVar) {
        this.f431207d = prVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.f0 f0Var;
        String string;
        String string2;
        String string3;
        ov1 ov1Var = (ov1) obj;
        if (ov1Var != null) {
            com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
            pr prVar = this.f431207d;
            String str = ((zd2.v0) prVar.business(zd2.v0.class)).f444185n;
            rv1 rv1Var = (rv1) ov1Var.getCustom(1);
            if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
                string = "";
            }
            rv1 rv1VarE = j1Var.e(str, string);
            if (rv1VarE == null) {
                rv1VarE = (rv1) ov1Var.getCustom(1);
            }
            if (rv1VarE == null) {
                com.tencent.mm.sdk.platformtools.m2.e("LiveReserveNoticeGuideController", "observe: error, noticeInfo is null", null);
                return;
            }
            if (rv1VarE.getInteger(1) == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("LiveReserveNoticeGuideController", "observe: notice has been reserved", null);
                return;
            }
            if (prVar.f431498t) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", "observe: bubble has shown once, noticeId=" + rv1VarE.getString(4), null);
                return;
            }
            String str2 = ((zd2.v0) prVar.business(zd2.v0.class)).f444185n;
            rv1 rv1Var2 = (rv1) ov1Var.getCustom(1);
            if (rv1Var2 == null || (string2 = rv1Var2.getString(4)) == null) {
                string2 = "";
            }
            rv1 rv1VarE2 = j1Var.e(str2, string2);
            if (rv1VarE2 != null) {
                rv1VarE2.set(1, Integer.valueOf(rv1VarE.getInteger(1)));
            }
            StringBuilder sb6 = new StringBuilder("showBubble: noticeId=");
            rv1 rv1Var3 = (rv1) ov1Var.getCustom(1);
            sb6.append(rv1Var3 != null ? rv1Var3.getString(4) : null);
            sb6.append(", notice_starttime_type=");
            rv1 rv1Var4 = (rv1) ov1Var.getCustom(1);
            sb6.append(rv1Var4 != null ? Integer.valueOf(rv1Var4.getInteger(20)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", sb6.toString(), null);
            rv1 rv1Var5 = (rv1) ov1Var.getCustom(1);
            if (rv1Var5 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("LiveReserveNoticeGuideController", "showBubble: notice info is null", null);
            } else {
                prVar.W3(prVar);
                String string4 = rv1Var5.getString(4);
                prVar.b4(1, string4 != null ? string4 : "");
                prVar.c4(false);
                md2.j4 j4Var = md2.j4.f304079a;
                long integer = rv1Var5.getInteger(0) * 1000;
                int i16 = new GregorianCalendar().get(6);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(new Date(integer));
                int i17 = calendar.get(6);
                CharSequence charSequenceP = com.tencent.mm.plugin.finder.assist.w2.p(com.tencent.mm.sdk.platformtools.a3.f181960a, integer);
                int i18 = i16 - i17;
                if (i18 == -2) {
                    string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fd1) + ((Object) charSequenceP);
                } else if (i18 == -1) {
                    string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fda) + ((Object) charSequenceP);
                } else if (i18 != 0) {
                    string3 = DateFormat.format(com.tencent.mm.sdk.platformtools.a3.j(R.string.fc2), integer).toString();
                } else {
                    string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fd_) + ((Object) charSequenceP);
                }
                View view = prVar.f430813m;
                TextView textView = view != null ? (TextView) view.findViewById(R.id.ruf) : null;
                if (textView != null) {
                    textView.setText(rv1Var5.getInteger(20) == 1 ? prVar.B3().getResources().getString(R.string.mo9) : prVar.B3().getResources().getString(R.string.mo7, string3));
                }
                prVar.U3(new mr(prVar, rv1Var5));
                prVar.T3(new nr(prVar, rv1Var5, ov1Var));
                Integer numValueOf = Integer.valueOf(ov1Var.getInteger(2));
                if (!(numValueOf.intValue() > 0)) {
                    numValueOf = null;
                }
                long jIntValue = numValueOf != null ? numValueOf.intValue() : 30000;
                kotlinx.coroutines.q2 q2Var = prVar.f431496r;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                prVar.f431496r = ld2.u.p(prVar, null, null, new or(jIntValue, prVar, null), 3, null);
            }
            prVar.f431498t = true;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", "observe: post null", null);
        }
    }
}
