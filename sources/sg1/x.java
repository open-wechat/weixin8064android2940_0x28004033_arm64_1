package sg1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f355971d;

    public x(z zVar) {
        this.f355971d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/migration/MigrationBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("on banner clicked, showType=");
        z zVar = this.f355971d;
        sb6.append(zVar.f355990p);
        m2.j("MM.Mig.MigrationBanner", sb6.toString(), null);
        if (zVar.f355990p == w.f355965f) {
            m2.j("MM.Mig.MigrationTaskUtils", "[report26824] action=31, hasTask=true", null);
            i0 i0Var = i0.f355834a;
            gf5.y yVar = i0.f355840g;
            if (yVar == null) {
                kotlin.jvm.internal.o.o("sceneModel");
                throw null;
            }
            boolean z16 = yVar.f246248e;
            gf5.v vVar = gf5.v.AFFMIG_PHONE;
            oh5.l lVar = z16 ? i0Var.c() == vVar ? new oh5.l(301, 100) : new oh5.l(303, 101) : i0Var.c() == vVar ? new oh5.l(300, 100) : new oh5.l(304, 101);
            int iIntValue = ((Number) lVar.f319907d).intValue();
            int iIntValue2 = ((Number) lVar.f319908e).intValue();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(26824, iIntValue + ',' + iIntValue2 + ",31");
            bv4.m mVarC = bv4.n0.c(tt.v.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tt.v.c8((tt.v) mVarC, context, tt.c0.f366873e, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(tt.v.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            tt.v.c8((tt.v) mVarC2, context2, tt.c0.f366874f, null, 4, null);
            ((t) ((tt.u) bv4.n0.c(tt.u.class))).fa();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/migration/MigrationBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
