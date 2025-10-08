package a12;

import android.view.View;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import java.util.Collections;
import vz1.o1;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: b */
    public View f439b;

    /* renamed from: c */
    public TextView f440c;

    /* renamed from: d */
    public Button f441d;

    /* renamed from: f */
    public c f443f;

    /* renamed from: a */
    public boolean f438a = false;

    /* renamed from: e */
    public long f442e = o1.H();

    public void a() {
        if (this.f438a && this.f439b.getVisibility() != 8) {
            View view = this.f439b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f439b;
            view2.startAnimation(AnimationUtils.loadAnimation(view2.getContext(), R.anim.bd));
        }
    }

    public void b() {
        if (!this.f438a) {
            View view = this.f439b;
            if (view == null) {
                return;
            }
            if (view instanceof ViewStub) {
                this.f439b = ((ViewStub) view).inflate();
            }
            this.f440c = (TextView) this.f439b.findViewById(R.id.dts);
            if (!k2.j()) {
                this.f440c.setTextSize(1, 14.0f);
            }
            this.f441d = (Button) this.f439b.findViewById(R.id.dtr);
            c();
            this.f441d.setOnClickListener(new b(this));
            this.f438a = true;
        }
        if (this.f439b.getVisibility() != 0) {
            View view2 = this.f439b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f439b;
            view3.startAnimation(AnimationUtils.loadAnimation(view3.getContext(), R.anim.bc));
        }
    }

    public void c() {
        TextView textView = this.f440c;
        textView.setText(textView.getContext().getString(R.string.c9h, o1.S(this.f442e)));
        this.f441d.setEnabled(false);
    }
}
