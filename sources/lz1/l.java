package lz1;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.FaceCharacteristicsResult;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z5;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class l implements i {

    /* renamed from: e, reason: collision with root package name */
    public final String f301498e;

    /* renamed from: f, reason: collision with root package name */
    public final long f301499f;

    /* renamed from: a, reason: collision with root package name */
    public boolean f301494a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f301495b = false;

    /* renamed from: c, reason: collision with root package name */
    public View f301496c = null;

    /* renamed from: d, reason: collision with root package name */
    public View f301497d = null;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f301500g = false;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f301502i = false;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f301503j = false;

    /* renamed from: k, reason: collision with root package name */
    public final e4 f301504k = new e4(Looper.getMainLooper(), (d4) new j(this), true);

    /* renamed from: h, reason: collision with root package name */
    public final Animation f301501h = AnimationUtils.loadAnimation(a3.f181960a, R.anim.f34733ea);

    public l(String str, long j16) {
        this.f301498e = str;
        this.f301499f = j16;
    }

    @Override // lz1.i
    public h a() {
        return this.f301494a ? new h(90025, "user cancelled in intermediate page") : new h(90004, "user cancelled in processing");
    }

    @Override // lz1.i
    public void b(String str) {
        j();
        if (j() == null) {
            return;
        }
        j().setText(str);
    }

    @Override // lz1.i
    public boolean c(FaceCharacteristicsResult faceCharacteristicsResult) {
        return this.f301494a && faceCharacteristicsResult != null && faceCharacteristicsResult.f94411e == 18;
    }

    @Override // lz1.i
    public g d() {
        if (!this.f301494a || this.f301503j) {
            return null;
        }
        this.f301503j = true;
        return new g(1);
    }

    @Override // lz1.i
    public void e(Context context, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f301496c = LayoutInflater.from(context).inflate(R.layout.aab, viewGroup);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aac, viewGroup2);
        this.f301497d = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion", "initMotion", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion", "initMotion", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (j() != null) {
            j().setText(this.f301498e);
        }
        long j16 = this.f301499f;
        m2.j("MicroMsg.NormalFaceMotion", "hy: starting tween timer: tween: %d", Long.valueOf(j16));
        this.f301504k.d();
        this.f301500g = true;
        this.f301504k.c(0L, j16);
    }

    @Override // lz1.i
    public boolean f(int i16, CharSequence charSequence) {
        return false;
    }

    @Override // lz1.i
    public boolean g(FaceCharacteristicsResult faceCharacteristicsResult) throws Resources.NotFoundException {
        if (faceCharacteristicsResult.f94411e == -1) {
            this.f301494a = true;
            if (!this.f301502i) {
                z5.b(a3.f181960a, R.string.hpp);
                TextView textView = (TextView) this.f301496c.findViewById(R.id.h0f);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(a3.f181960a, R.anim.f34626b8);
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(a3.f181960a, R.anim.f34630bc);
                animationLoadAnimation.setDuration(500L);
                animationLoadAnimation2.setDuration(500L);
                textView.startAnimation(animationLoadAnimation);
                textView.setVisibility(4);
                View view = this.f301497d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion", "startTransition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion", "startTransition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f301497d.startAnimation(animationLoadAnimation2);
                this.f301497d.findViewById(R.id.do6).setOnClickListener(new k(this));
                this.f301502i = true;
                return true;
            }
        }
        return false;
    }

    @Override // lz1.i
    public void h() {
        this.f301500g = false;
        this.f301504k.d();
        this.f301494a = false;
        this.f301502i = false;
        this.f301503j = false;
        this.f301495b = false;
    }

    @Override // lz1.i
    public boolean i() {
        return this.f301494a && this.f301495b;
    }

    public TextView j() {
        View view;
        View view2;
        boolean z16 = this.f301494a;
        if (!z16 && (view2 = this.f301496c) != null) {
            return (TextView) view2.findViewById(R.id.h0f);
        }
        if (!z16 || (view = this.f301497d) == null) {
            return null;
        }
        return (TextView) view.findViewById(R.id.h0f);
    }
}
