package oo2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f321174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321175e;

    public a0(Bitmap bitmap, SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        this.f321174d = bitmap;
        this.f321175e = snsFinderVideoBackPreview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o65.d dVar = new o65.d();
        Bitmap resource = this.f321174d;
        kotlin.jvm.internal.o.f(resource, "$resource");
        dVar.b(resource);
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321175e;
        int width = snsFinderVideoBackPreview.getThumbView().getWidth();
        int height = snsFinderVideoBackPreview.getThumbView().getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        dVar.f316908e.f316957b.d();
        dVar.a(new z(snsFinderVideoBackPreview));
    }
}
