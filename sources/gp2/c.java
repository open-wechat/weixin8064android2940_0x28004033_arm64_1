package gp2;

import android.view.View;
import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.FinderEditTextUI;
import com.tencent.mm.plugin.finder.ui.c5;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditFooter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEditFooter f255140d;

    public c(FinderEditFooter finderEditFooter) {
        this.f255140d = finderEditFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/edit/FinderEditFooter$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderEditFooter finderEditFooter = this.f255140d;
        int i16 = finderEditFooter.f128748i;
        if (i16 == 102) {
            finderEditFooter.f128748i = 101;
            ImageButton imageButton = finderEditFooter.f128746g;
            if (imageButton == null) {
                o.o("alignBtn");
                throw null;
            }
            imageButton.setImageResource(R.raw.icons_outlined_alignment_left);
        } else if (i16 == 101) {
            finderEditFooter.f128748i = 102;
            ImageButton imageButton2 = finderEditFooter.f128746g;
            if (imageButton2 == null) {
                o.o("alignBtn");
                throw null;
            }
            imageButton2.setImageResource(R.raw.icons_outlined_alignment_center);
        }
        a aVar = finderEditFooter.f128749m;
        if (aVar != null) {
            int i17 = finderEditFooter.f128748i;
            FinderEditTextUI finderEditTextUI = ((c5) aVar).f121302a;
            m2.j(finderEditTextUI.f120881s, "alignMode changed to " + i17, null);
            finderEditTextUI.U6(i17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/edit/FinderEditFooter$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
