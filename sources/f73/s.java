package f73;

import android.content.ClipboardManager;
import android.view.View;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f226550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226551e;

    public s(u uVar, FinderStreamMonitorView finderStreamMonitorView) {
        this.f226550d = uVar;
        this.f226551e = finderStreamMonitorView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/monitor/FinderStreamMonitorView$TestAdapter$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object systemService = a3.f181960a.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setText(this.f226550d.f226563d.getText());
        co.a.makeText(this.f226551e.getContext(), "copy done", 0).show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$TestAdapter$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
