package bh3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class h2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f16014d;

    public h2(MailAddrsViewControl mailAddrsViewControl) {
        this.f16014d = mailAddrsViewControl;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MailAddrsViewControl mailAddrsViewControl = this.f16014d;
        mailAddrsViewControl.b((xg3.u) mailAddrsViewControl.f145671g.f16091d.get(i16));
        mailAddrsViewControl.f145670f.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
