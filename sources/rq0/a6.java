package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class a6 extends ao0.p {

    /* renamed from: w, reason: collision with root package name */
    public final float f347768w;

    /* renamed from: x, reason: collision with root package name */
    public ao0.g0 f347769x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f347770y;

    /* renamed from: z, reason: collision with root package name */
    public final View f347771z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f347768w = js4.m.a(getContext()).getDimension(R.dimen.f36520d1);
        this.f347769x = new ao0.d0(false);
        this.f347770y = oh5.h.a(new x5(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.dvg, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.s9t);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.s9s);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.rwt);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.rws);
        textView.setText(js4.m.a(viewInflate.getContext()).getString(R.string.nyy));
        textView2.setText(js4.m.a(viewInflate.getContext()).getString(R.string.nyx));
        textView3.setText(js4.m.a(viewInflate.getContext()).getString(R.string.nyv));
        textView4.setText(js4.m.a(viewInflate.getContext()).getString(R.string.nyw));
        textView3.setOnClickListener(new y5(this));
        textView4.setOnClickListener(new z5(this));
        this.f347771z = viewInflate;
    }

    public final void O3() {
        View view = this.f347771z;
        if (view.getParent() == null) {
            return;
        }
        View view2 = this.f347771z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicRecommendedUseUIC", "disAppearView$plugin_mj_template_release", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicRecommendedUseUIC", "disAppearView$plugin_mj_template_release", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setTranslationY(0.0f);
        view.animate().translationY(this.f347768w).alpha(0.0f).setDuration(200L).withEndAction(new w5(this)).start();
        oh5.g gVar = this.f347770y;
        ((c5) ((oh5.n) gVar).getValue()).M4(true);
        ((c5) ((oh5.n) gVar).getValue()).N4(true);
        M3().V3(this.f347769x);
    }
}
