package dq4;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fl6;

/* loaded from: classes7.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl6 f215580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f215581e;

    public i(d dVar, fl6 fl6Var) {
        this.f215581e = dVar;
        this.f215580d = fl6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        k kVar = this.f215581e.f215568i;
        if (kVar != null) {
            com.tencent.mm.plugin.profile.y yVar = (com.tencent.mm.plugin.profile.y) kVar;
            com.tencent.mm.plugin.profile.l lVar = yVar.f145524b;
            fl6 fl6Var = this.f215580d;
            if (fl6Var == null || !TextUtils.equals(lVar.f144802e.h1(), fl6Var.f399155d) || TextUtils.isEmpty(fl6Var.f399159h)) {
                lVar.g(lVar.f144801d, lVar.f144802e, lVar.f144804g, false, "");
                return;
            }
            m2.j("MicroMsg.NewContactWidgetNormal", "dealAddContact with antispamTicket: %s, username: %s", fl6Var.f399159h, fl6Var.f399155d);
            com.tencent.mm.plugin.profile.l lVar2 = yVar.f145524b;
            lVar2.g(lVar2.f144801d, lVar2.f144802e, yVar.f145523a, false, fl6Var.f399159h);
        }
    }
}
