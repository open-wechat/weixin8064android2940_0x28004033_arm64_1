package bh3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16047d;

    public l4(ReadMailUI readMailUI) {
        this.f16047d = readMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ReadMailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = ReadMailUI.P;
        ReadMailUI readMailUI = this.f16047d;
        readMailUI.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("mail_id", readMailUI.f145713g.f423394a);
        bundle.putInt("mail_status", 2);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, bundle, wg3.l.class, new p3(readMailUI));
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
