package ki3;

import android.content.Context;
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
public final class t0 implements r2, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f290268d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290269e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f290270f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f290271g;

    /* renamed from: h, reason: collision with root package name */
    public final Button f290272h;

    /* renamed from: i, reason: collision with root package name */
    public final Button f290273i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f290274m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f290275n;

    /* renamed from: o, reason: collision with root package name */
    public final InsectRelativeLayout f290276o;

    /* renamed from: p, reason: collision with root package name */
    public q0 f290277p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f290278q;

    public t0(ViewGroup view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290268d = view;
        this.f290269e = status;
        this.f290270f = (ViewGroup) view.findViewById(R.id.ghn);
        this.f290271g = (ViewGroup) view.findViewById(R.id.cmw);
        Button button = (Button) view.findViewById(R.id.cmt);
        this.f290272h = button;
        Button button2 = (Button) view.findViewById(R.id.cmv);
        this.f290273i = button2;
        ImageView imageView = (ImageView) view.findViewById(R.id.f40617cn1);
        this.f290274m = imageView;
        ImageView imageView2 = (ImageView) view.findViewById(R.id.cmz);
        this.f290275n = imageView2;
        View viewFindViewById = view.findViewById(R.id.d6p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        InsectRelativeLayout insectRelativeLayout = (InsectRelativeLayout) viewFindViewById;
        this.f290276o = insectRelativeLayout;
        this.f290277p = q0.f290200f;
        this.f290278q = view.getContext();
        insectRelativeLayout.setPadding(0, 0, 0, nk.c(view.getContext()) + insectRelativeLayout.getPaddingBottom());
        imageView.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_undo, -1));
        imageView2.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_rotate, -1));
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        a();
    }

    public final void a() {
        this.f290277p = q0.f290199e;
        this.f290270f.setVisibility(0);
        this.f290271g.setVisibility(4);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (this.f290277p != q0.f290198d) {
            return false;
        }
        this.f290277p = q0.f290200f;
        ui3.z.p(this.f290269e, ui3.y.K1, null, 2, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditPhotoControlPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.f290271g;
        ViewGroup viewGroup2 = this.f290270f;
        ui3.z zVar = this.f290269e;
        if (numValueOf != null && numValueOf.intValue() == R.id.cmt) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            ui3.z.p(zVar, ui3.y.K1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.cmv) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            this.f290277p = q0.f290199e;
            ui3.z.p(zVar, ui3.y.L1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f40617cn1) {
            ui3.z.p(zVar, ui3.y.N1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.cmz) {
            ui3.z.p(zVar, ui3.y.M1, null, 2, null);
            this.f290275n.announceForAccessibility(is4.a.r(this.f290268d.getContext(), R.string.f45941h3));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditPhotoControlPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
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
        this.f290276o.setForbidLayout(configProvider.M.getBoolean("key_forbit_edit_inset_layout", false));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        ViewGroup viewGroup = this.f290268d;
        if (viewGroup.getVisibility() == i16) {
            return;
        }
        viewGroup.setVisibility(i16);
        viewGroup.clearAnimation();
        Context context = this.f290278q;
        if (i16 == 0) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34568k);
            animationLoadAnimation.setAnimationListener(new r0(this, i16));
            viewGroup.startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.f34569l);
            animationLoadAnimation2.setAnimationListener(new s0(this, i16));
            viewGroup.startAnimation(animationLoadAnimation2);
        }
    }
}
