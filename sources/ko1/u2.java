package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanChattingChooseUI f292480d;

    /* renamed from: e */
    public final /* synthetic */ boolean f292481e;

    public u2(CleanChattingChooseUI cleanChattingChooseUI, boolean z16) {
        this.f292480d = cleanChattingChooseUI;
        this.f292481e = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanChattingChooseUI cleanChattingChooseUI = this.f292480d;
        Intent intentPutExtra = new Intent(cleanChattingChooseUI, (Class<?>) CleanChattingNewUI.class).putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2).putExtra("withOrigin", this.f292481e);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        j45.t.e(intentPutExtra, true);
        cleanChattingChooseUI.startActivityForResult(intentPutExtra, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
