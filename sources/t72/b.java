package t72;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class b implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Resources f361997d;

    public b(Resources resources) {
        this.f361997d = resources;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean zBooleanValue = ((Boolean) a20.f118939a.z().p()).booleanValue();
        Resources resources = this.f361997d;
        if (zBooleanValue) {
            g4Var.f(4, resources.getString(R.string.f47578dx2));
        }
        g4Var.f(1, resources.getString(R.string.f47587dy4));
    }
}
