package uz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.ho;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.f5;

/* loaded from: classes2.dex */
public abstract class k0 implements ho {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f377077d;

    /* renamed from: e, reason: collision with root package name */
    public final BaseFinderFeed f377078e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f377079f;

    public k0(AppCompatActivity activity, BaseFinderFeed baseFinderFeed) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f377077d = activity;
        this.f377078e = baseFinderFeed;
    }

    @Override // w65.d
    public void b() {
        m2.j("FinderDrawerAnimateListener", "[onDrawerDetach]", null);
        if (this.f377079f) {
            if (g()) {
                k();
            } else {
                h();
            }
        }
        this.f377079f = false;
    }

    @Override // w65.d
    public void d() {
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void e() {
        if (g()) {
            k();
        } else {
            h();
        }
    }

    @Override // w65.d
    public void f() {
    }

    public final boolean g() {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc;
        BaseFinderFeed baseFinderFeed = this.f377078e;
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (objectDesc = feedObject2.getObjectDesc()) == null || objectDesc.getMediaType() != 4) ? false : true;
    }

    public final void h() {
        AppCompatActivity activity = this.f377077d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((tf2.v) d05.z.f207384a.a(activity).a(tf2.v.class)).G3();
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void i() {
        m2.j("FinderDrawerAnimateListener", "[onBackFromFullScreen]", null);
        if (this.f377079f) {
            if (g()) {
                k();
            } else {
                h();
            }
        }
        this.f377079f = false;
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void j() {
        m2.j("FinderDrawerAnimateListener", "[onReachTop]", null);
        this.f377079f = true;
        boolean zG = g();
        AppCompatActivity activity = this.f377077d;
        if (zG) {
            ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(f5.class).c(ia0.class))).P3(activity);
        } else {
            kotlin.jvm.internal.o.g(activity, "activity");
            ((tf2.v) d05.z.f207384a.a(activity).a(tf2.v.class)).F3();
        }
    }

    public final void k() {
        ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(f5.class).c(ia0.class))).S3(this.f377077d);
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void m() {
        boolean zG = g();
        AppCompatActivity activity = this.f377077d;
        if (zG) {
            ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(f5.class).c(ia0.class))).P3(activity);
        } else {
            kotlin.jvm.internal.o.g(activity, "activity");
            ((tf2.v) d05.z.f207384a.a(activity).a(tf2.v.class)).F3();
        }
    }
}
