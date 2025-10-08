package t65;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes3.dex */
public final class v implements ym3.e {

    /* renamed from: a */
    public final /* synthetic */ AppCompatActivity f361909a;

    /* renamed from: b */
    public final /* synthetic */ f0 f361910b;

    public v(AppCompatActivity appCompatActivity, f0 f0Var) {
        this.f361909a = appCompatActivity;
        this.f361910b = f0Var;
    }

    @Override // ym3.e
    public void a(DialogInterface dialogInterface) {
    }

    @Override // ym3.e
    public void b(DialogInterface dialogInterface) {
        AppCompatActivity activity = this.f361909a;
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).a(l.class);
        lVar.f361874n = true;
        MMViewPager mMViewPager = lVar.f361868e;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            mMViewPager.setSingleMode(false);
        }
    }

    @Override // ym3.e
    public void c(long j16) {
        AppCompatActivity activity = this.f361909a;
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).a(l.class);
        lVar.f361874n = false;
        MMViewPager mMViewPager = lVar.f361868e;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(false);
            mMViewPager.setSingleMode(true);
        }
    }

    @Override // ym3.e
    public void d(DialogInterface dialogInterface) {
        f0 f0Var = this.f361910b;
        f0Var.I3();
        f0Var.f361850r = x0.f361920d;
    }

    @Override // ym3.e
    public void onError(int i16, int i17) {
        f0 f0Var = this.f361910b;
        f0Var.I3();
        f0Var.f361850r = x0.f361920d;
        AppCompatActivity activity = this.f361909a;
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).a(l.class);
        lVar.f361874n = true;
        MMViewPager mMViewPager = lVar.f361868e;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            mMViewPager.setSingleMode(false);
        }
    }
}
