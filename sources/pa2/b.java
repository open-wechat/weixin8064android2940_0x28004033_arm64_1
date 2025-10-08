package pa2;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f326134d;

    public b(j jVar) {
        this.f326134d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget$initSearchLogin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f326134d;
        WeImageView weImageView = jVar.f326150i;
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        TextView textView = jVar.f326151j;
        if (textView != null) {
            textView.setVisibility(4);
        }
        jVar.f326154m.clear();
        jVar.a().notifyDataSetChanged();
        EditText editText = jVar.f326146e;
        if (editText != null) {
            editText.setText("");
            editText.clearFocus();
            x8.s0(editText);
        }
        View view2 = jVar.f326149h;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd(), 0);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new a(view2));
            valueAnimatorOfInt.start();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget$initSearchLogin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
