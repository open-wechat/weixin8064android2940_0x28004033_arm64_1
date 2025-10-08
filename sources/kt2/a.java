package kt2;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.f;
import com.tencent.mm.plugin.gallery.picker.behavior.AppBarLayoutBehavior;

/* loaded from: classes12.dex */
public class a extends f {

    /* renamed from: a */
    public final /* synthetic */ AppBarLayoutBehavior f294015a;

    public a(AppBarLayoutBehavior appBarLayoutBehavior) {
        this.f294015a = appBarLayoutBehavior;
    }

    @Override // com.google.android.material.appbar.c
    public boolean a(AppBarLayout appBarLayout) {
        AppBarLayoutBehavior appBarLayoutBehavior = this.f294015a;
        return appBarLayoutBehavior.D || appBarLayoutBehavior.E;
    }
}
