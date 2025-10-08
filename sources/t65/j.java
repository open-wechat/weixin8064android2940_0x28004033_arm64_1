package t65;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;
import tw4.b8;

/* loaded from: classes3.dex */
public final class j implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f361862a;

    public j(l lVar) {
        this.f361862a = lVar;
    }

    @Override // tw4.b8
    public final void a() {
        m2.j("MicroMsg.ImageGalleryPageUIC", "longClick", null);
        l lVar = this.f361862a;
        AppCompatActivity activity = lVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        f0 f0Var = (f0) zVar.a(activity).a(f0.class);
        x0 x0Var = f0Var.f361850r;
        x0 x0Var2 = x0.f361921e;
        if ((x0Var == x0Var2 || f0Var.f361847o == x0Var2) ? false : true) {
            ArrayList arrayList = lVar.f361869f;
            MMViewPager mMViewPager = lVar.f361868e;
            kotlin.jvm.internal.o.d(mMViewPager);
            Object obj = arrayList.get(mMViewPager.getCurrentItem());
            kotlin.jvm.internal.o.f(obj, "get(...)");
            QueryImageData queryImageData = (QueryImageData) obj;
            AppCompatActivity activity2 = lVar.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((f0) zVar.a(activity2).a(f0.class)).F3(queryImageData.f50555d, queryImageData.f50562n);
        }
    }
}
