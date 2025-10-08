package c81;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes6.dex */
public class q implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f20751a;

    public q(v vVar) {
        this.f20751a = vVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        v vVar = this.f20751a;
        Activity activityL0 = vVar.f20795e.getPageView() != null ? vVar.f20795e.getPageView().L0() : null;
        if (activityL0 == null) {
            return false;
        }
        com.tencent.mm.plugin.webview.modeltools.r rVar = vVar.f20797g;
        if (rVar.f173288f == null) {
            if (i16 != 201) {
                return false;
            }
            rVar.f(activityL0, i16, i17, intent);
        }
        return true;
    }
}
