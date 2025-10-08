package k83;

import android.content.pm.PackageManager;
import android.view.View;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f287319d;

    public c1(f1 f1Var) {
        this.f287319d = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MeetingLinkFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MeetingLinkFooter", "meeting footer has been click and run it", null);
        r83.c.j(this.f287319d.f287376a, "list");
        r83.d.c(r83.c.i(), 1, 0, 0, 0, 0, 0, 0, 0, "", 0);
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MeetingLinkFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
