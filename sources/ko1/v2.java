package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanChattingChooseUI f292489d;

    /* renamed from: e */
    public final /* synthetic */ boolean f292490e;

    public v2(CleanChattingChooseUI cleanChattingChooseUI, boolean z16) {
        this.f292489d = cleanChattingChooseUI;
        this.f292490e = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanChattingChooseUI cleanChattingChooseUI = this.f292489d;
        Intent intentPutExtra = new Intent(cleanChattingChooseUI, (Class<?>) CleanChattingDetailUI.class).putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2).putExtra("withOrigin", this.f292490e);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        j45.t.e(intentPutExtra, true);
        cleanChattingChooseUI.startActivityForResult(intentPutExtra, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
