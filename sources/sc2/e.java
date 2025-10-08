package sc2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.view.k0;
import java.util.List;
import kotlin.jvm.internal.o;
import md2.k4;
import ph5.c0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final View f354759a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f354760b;

    /* renamed from: c, reason: collision with root package name */
    public final List f354761c;

    /* renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f354762d;

    public e(View root, k0 plugin) {
        ImageView imageView;
        ImageView imageView2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        o.g(root, "root");
        o.g(plugin, "plugin");
        this.f354759a = root;
        this.f354760b = plugin;
        k4 k4Var = k4.f304092a;
        ConstraintLayout constraintLayout = null;
        if (k4Var.z1(root)) {
            za0 za0Var = (za0) plugin.getPlugin(za0.class);
            imageView = (za0Var == null || (viewGroup3 = za0Var.f3734d) == null) ? null : (ImageView) viewGroup3.findViewById(R.id.r7k);
        } else {
            imageView = (ImageView) root.findViewById(R.id.r7k);
        }
        if (k4Var.z1(root)) {
            za0 za0Var2 = (za0) plugin.getPlugin(za0.class);
            imageView2 = (za0Var2 == null || (viewGroup2 = za0Var2.f3734d) == null) ? null : (ImageView) viewGroup2.findViewById(R.id.r7l);
        } else {
            imageView2 = (ImageView) root.findViewById(R.id.r7l);
        }
        this.f354761c = c0.i(imageView, imageView2);
        if (k4Var.z1(root)) {
            za0 za0Var3 = (za0) plugin.getPlugin(za0.class);
            if (za0Var3 != null && (viewGroup = za0Var3.f3734d) != null) {
                constraintLayout = (ConstraintLayout) viewGroup.findViewById(R.id.r7j);
            }
        } else {
            constraintLayout = (ConstraintLayout) root.findViewById(R.id.r7j);
        }
        this.f354762d = constraintLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(sc2.e r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.e.a(sc2.e, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.e.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
