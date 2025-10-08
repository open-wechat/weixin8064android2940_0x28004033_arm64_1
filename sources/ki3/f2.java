package ki3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f2 implements r2, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f290038d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290039e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f290040f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f290041g;

    /* renamed from: h, reason: collision with root package name */
    public final InsectRelativeLayout f290042h;

    /* renamed from: i, reason: collision with root package name */
    public c2 f290043i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f290044m;

    public f2(ViewGroup view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290038d = view;
        this.f290039e = status;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.ghn);
        this.f290040f = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.cmw);
        this.f290041g = viewGroup2;
        ImageView imageView = (ImageView) view.findViewById(R.id.cmt);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.cmv);
        Button button = (Button) view.findViewById(R.id.f40617cn1);
        View viewFindViewById = view.findViewById(R.id.d6p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        InsectRelativeLayout insectRelativeLayout = (InsectRelativeLayout) viewFindViewById;
        this.f290042h = insectRelativeLayout;
        this.f290043i = c2.f289988f;
        this.f290044m = view.getContext();
        insectRelativeLayout.setPadding(0, 0, 0, nk.c(view.getContext()) + insectRelativeLayout.getPaddingBottom());
        imageView2.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_check_mark, -1));
        imageView.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_close, -1));
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        button.setOnClickListener(this);
        this.f290043i = c2.f289987e;
        viewGroup.setVisibility(0);
        viewGroup2.setVisibility(4);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (this.f290043i != c2.f289986d) {
            return false;
        }
        this.f290043i = c2.f289988f;
        ui3.z.p(this.f290039e, ui3.y.K1, null, 2, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotControlPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.f290041g;
        ViewGroup viewGroup2 = this.f290040f;
        ui3.z zVar = this.f290039e;
        if (numValueOf != null && numValueOf.intValue() == R.id.cmt) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            ui3.z.p(zVar, ui3.y.K1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.cmv) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            this.f290043i = c2.f289987e;
            ui3.z.p(zVar, ui3.y.L1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f40617cn1) {
            ui3.z.p(zVar, ui3.y.N1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotControlPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onPause() {
    }

    @Override // ki3.r2
    public void onResume() {
    }

    @Override // ki3.r2
    public void release() {
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f290042h.setForbidLayout(configProvider.M.getBoolean("key_forbit_edit_inset_layout", false));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f290038d;
        if (viewGroup.getVisibility() == i16) {
            return;
        }
        viewGroup.setVisibility(i16);
        viewGroup.clearAnimation();
        Context context = this.f290044m;
        if (i16 == 0) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34568k);
            animationLoadAnimation.setAnimationListener(new d2(this, i16));
            viewGroup.startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.f34569l);
            animationLoadAnimation2.setAnimationListener(new e2(this, i16));
            viewGroup.startAnimation(animationLoadAnimation2);
        }
    }
}
