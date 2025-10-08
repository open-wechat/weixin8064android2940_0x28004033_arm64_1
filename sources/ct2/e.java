package ct2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f205880a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f205881b;

    static {
        f205881b = j1.u().d().r(y2.USERINFO_LIVE_PHOTO_SELECT_SHOW_INT, 0) == 1;
    }

    public final boolean a(Context context) {
        o.g(context, "context");
        m2.j("MicroMsg.GalleryLivePhotoTeaDialogHelper", "checkShowTeachDialog >> " + f205881b, null);
        if (f205881b) {
            return false;
        }
        f205881b = true;
        j1.u().d().x(y2.USERINFO_LIVE_PHOTO_SELECT_SHOW_INT, 1);
        o3 o3Var = new o3(context, 2, 0);
        o3Var.F = new c(o3Var);
        o3Var.v(1);
        o3Var.w(is4.a.r(context, R.string.f46425vi));
        o3Var.i(R.layout.e9m);
        o3Var.A();
        return true;
    }
}
