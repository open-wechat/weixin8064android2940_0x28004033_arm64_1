package md2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f304063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f304064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f304065f;

    public i2(Activity activity, FinderJumpInfo finderJumpInfo, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f304063d = activity;
        this.f304064e = finderJumpInfo;
        this.f304065f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$handleLiveErrPage$2$1$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "eligibilityJumpInfo click ok", null);
        ((f5) bv4.n0.c(f5.class)).getClass();
        FinderJumpInfo jumpInfo = this.f304064e;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        Activity context = this.f304063d;
        kotlin.jvm.internal.o.g(context, "context");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(jumpInfo);
        l0Var.f429624n = 0;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        this.f304065f.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$handleLiveErrPage$2$1$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
