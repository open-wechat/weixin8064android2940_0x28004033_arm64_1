package pi3;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f327523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveBaseEditPhotoLayout f327524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ImproveBaseEditPhotoLayout improveBaseEditPhotoLayout) {
        super(0);
        this.f327523d = context;
        this.f327524e = improveBaseEditPhotoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f327523d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(((AppCompatActivity) context).getViewModel(), new qe0.a0(this.f327524e)).a(qe0.u0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (qe0.u0) c1VarA;
    }
}
