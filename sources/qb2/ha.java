package qb2;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class ha {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f334457a;

    /* renamed from: b, reason: collision with root package name */
    public final String f334458b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f334459c;

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.q2 f334460d;

    public ha(WeakReference rContext) {
        kotlin.jvm.internal.o.g(rContext, "rContext");
        this.f334457a = rContext;
        this.f334458b = "Finder.LiveRotationHelper";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [zd2.v0] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(qb2.ha r20, com.tencent.mm.plugin.finder.ui.MMFinderUI r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.ha.a(qb2.ha, com.tencent.mm.plugin.finder.ui.MMFinderUI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b() {
        boolean z16;
        y62.xd xdVar;
        Resources resources;
        Configuration configuration;
        WeakReference weakReference = this.f334457a;
        MMFinderUI mMFinderUI = (MMFinderUI) weakReference.get();
        Integer numValueOf = (mMFinderUI == null || (resources = mMFinderUI.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf == null || numValueOf.intValue() != 2) {
            return false;
        }
        MMFinderUI mMFinderUI2 = (MMFinderUI) weakReference.get();
        if (mMFinderUI2 != null) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null && (xdVar = (y62.xd) k0Var.getController(y62.xd.class)) != null) {
                xdVar.Q3("changeScreenToPortrait");
            }
            z16 = true;
            mMFinderUI2.S6(true);
            mMFinderUI2.setRequestedOrientation(1);
        } else {
            z16 = false;
        }
        StringBuilder sb6 = new StringBuilder("changeScreenToPortrait curOrientation:");
        sb6.append(numValueOf);
        sb6.append(",requestOrientation:");
        MMFinderUI mMFinderUI3 = (MMFinderUI) weakReference.get();
        sb6.append(mMFinderUI3 != null ? Integer.valueOf(mMFinderUI3.getRequestedOrientation()) : null);
        sb6.append(",change:");
        sb6.append(z16);
        String string = sb6.toString();
        String str = this.f334458b;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "disableAutoRotation", null);
        this.f334459c = false;
        return z16;
    }
}
