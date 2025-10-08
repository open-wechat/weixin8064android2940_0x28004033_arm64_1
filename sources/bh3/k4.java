package bh3;

import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16041d;

    public k4(ReadMailUI readMailUI) {
        this.f16041d = readMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ReadMailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ReadMailUI readMailUI = this.f16041d;
        readMailUI.f145716m.setVisibility(8);
        readMailUI.f145715i.setVisibility(0);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(readMailUI.f145713g.f423394a), wg3.h.class, new g4(readMailUI));
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
