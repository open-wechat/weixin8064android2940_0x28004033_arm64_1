package pp3;

import android.os.CancellationSignal;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsFileListUI;
import com.tencent.mm.ui.widget.dialog.r3;
import ie0.a;
import java.util.ArrayList;
import rd5.t0;
import tw4.e1;

/* loaded from: classes.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsFileListUI f329658d;

    public h(FixToolsFileListUI fixToolsFileListUI) {
        this.f329658d = fixToolsFileListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FixToolsFileListUI fixToolsFileListUI = this.f329658d;
        int i16 = FixToolsFileListUI.f150695f;
        fixToolsFileListUI.getClass();
        CancellationSignal cancellationSignal = new CancellationSignal();
        r3 r3VarP = e1.P(fixToolsFileListUI, fixToolsFileListUI.getString(R.string.yv), fixToolsFileListUI.getString(R.string.zq), true, true, new l(cancellationSignal));
        ((t0) t0.f344539d).a(new k(cancellationSignal, r3VarP, fixToolsFileListUI));
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
