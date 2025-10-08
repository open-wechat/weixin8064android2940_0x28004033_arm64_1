package a12;

import android.view.View;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public boolean f460a = false;

    /* renamed from: b, reason: collision with root package name */
    public View f461b;

    /* renamed from: c, reason: collision with root package name */
    public ImageButton f462c;

    /* renamed from: d, reason: collision with root package name */
    public ImageButton f463d;

    /* renamed from: e, reason: collision with root package name */
    public ImageButton f464e;

    /* renamed from: f, reason: collision with root package name */
    public View f465f;

    /* renamed from: g, reason: collision with root package name */
    public View f466g;

    /* renamed from: h, reason: collision with root package name */
    public View f467h;

    /* renamed from: i, reason: collision with root package name */
    public i f468i;

    public void a(View view) {
        this.f460a = false;
        this.f461b = view;
    }

    public void b(boolean z16) {
        if (this.f460a) {
            this.f462c.setEnabled(z16);
            this.f463d.setEnabled(z16);
            this.f464e.setEnabled(z16);
        }
    }

    public void c() {
        if (this.f460a && this.f461b.getVisibility() != 8) {
            View view = this.f461b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f461b;
            view2.startAnimation(AnimationUtils.loadAnimation(view2.getContext(), R.anim.f34631bd));
        }
    }

    public void d(boolean z16, boolean z17, boolean z18) {
        if (!this.f460a) {
            View view = this.f461b;
            if (view == null) {
                return;
            }
            if (view instanceof ViewStub) {
                this.f461b = ((ViewStub) view).inflate();
            }
            this.f465f = this.f461b.findViewById(R.id.dvz);
            this.f466g = this.f461b.findViewById(R.id.f40907dw0);
            this.f467h = this.f461b.findViewById(R.id.f40908dw1);
            ImageButton imageButton = (ImageButton) this.f461b.findViewById(R.id.du8);
            this.f462c = imageButton;
            imageButton.setEnabled(false);
            ImageButton imageButton2 = this.f462c;
            imageButton2.setContentDescription(imageButton2.getContext().getString(R.string.f49145k20));
            this.f462c.setOnClickListener(new f(this));
            if (z16) {
                View view2 = this.f465f;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f462c.setVisibility(8);
            }
            ImageButton imageButton3 = (ImageButton) this.f461b.findViewById(R.id.du5);
            this.f463d = imageButton3;
            imageButton3.setEnabled(false);
            ImageButton imageButton4 = this.f463d;
            imageButton4.setContentDescription(imageButton4.getContext().getString(R.string.btj));
            this.f463d.setOnClickListener(new g(this));
            if (z17) {
                View view3 = this.f466g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f463d.setVisibility(8);
            }
            ImageButton imageButton5 = (ImageButton) this.f461b.findViewById(R.id.du6);
            this.f464e = imageButton5;
            imageButton5.setEnabled(false);
            ImageButton imageButton6 = this.f464e;
            imageButton6.setContentDescription(imageButton6.getContext().getString(R.string.boe));
            this.f464e.setOnClickListener(new h(this));
            if (z18) {
                View view4 = this.f467h;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f464e.setVisibility(8);
            }
            this.f460a = true;
        }
        if (this.f461b.getVisibility() != 0) {
            View view5 = this.f461b;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter", "show", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f461b;
            view6.startAnimation(AnimationUtils.loadAnimation(view6.getContext(), R.anim.f34630bc));
        }
    }
}
