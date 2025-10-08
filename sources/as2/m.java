package as2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUIOld;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.kc;
import wq4.ei5;
import wq4.iv2;

/* loaded from: classes7.dex */
public final class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyAcceptUIOld f8970a;

    public m(ForceNotifyAcceptUIOld forceNotifyAcceptUIOld) {
        this.f8970a = forceNotifyAcceptUIOld;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        ForceNotifyAcceptUIOld forceNotifyAcceptUIOld = this.f8970a;
        if (i16 == 0 && fVar.f66521b == 0) {
            m2.j(forceNotifyAcceptUIOld.f129136e, "get accept info successfully", null);
            iv2 iv2Var = ((ei5) fVar.f66523d).f398221d;
            yr2.j jVar = new yr2.j();
            jVar.field_UserName = iv2Var.f401904i;
            jVar.field_ExpiredTime = iv2Var.f401901f * 1000;
            jVar.field_CreateTime = iv2Var.f401900e * 1000;
            jVar.field_Status = !((kc.c() > jVar.field_ExpiredTime ? 1 : (kc.c() == jVar.field_ExpiredTime ? 0 : -1)) >= 0) ? 1 : 0;
            jVar.field_ExtInfo = iv2Var.f401905m;
            jVar.field_Description = iv2Var.f401902g;
            jVar.field_UserIcon = iv2Var.f401903h;
            jVar.field_ForcePushId = iv2Var.f401899d;
            m2.j(forceNotifyAcceptUIOld.f129136e, " item:%s", jVar);
            TextView textView = (TextView) forceNotifyAcceptUIOld.findViewById(R.id.f40666cu2);
            String str = jVar.field_Description;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        } else {
            co.a.makeText(forceNotifyAcceptUIOld, fVar.f66522c, 0).show();
            forceNotifyAcceptUIOld.finish();
        }
        r3 r3Var = forceNotifyAcceptUIOld.f129138g;
        if (r3Var == null) {
            return null;
        }
        r3Var.dismiss();
        return oh5.f0.f319900a;
    }
}
