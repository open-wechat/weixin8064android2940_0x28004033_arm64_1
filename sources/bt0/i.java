package bt0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.mj_template.test.TemplateTestUI;
import java.util.ArrayList;
import oq4.l;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TemplateTestUI f17765d;

    public i(TemplateTestUI templateTestUI) {
        this.f17765d = templateTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_template/test/TemplateTestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        new Intent().putExtra("key_can_select_video_and_pic", false);
        TemplateTestUI templateTestUI = this.f17765d;
        l.n(templateTestUI, "gallery", ".ui.GalleryEntryUI", templateTestUI.getIntent(), 2);
        ie0.a.h(this, "com/tencent/mm/mj_template/test/TemplateTestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
