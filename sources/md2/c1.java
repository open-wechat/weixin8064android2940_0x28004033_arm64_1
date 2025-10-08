package md2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import pp2.f5;
import pp2.m9;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f303979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f303980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f303981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f303982g;

    public c1(tb2.e eVar, com.tencent.mm.ui.widget.dialog.i1 i1Var, Context context, di5.a aVar) {
        this.f303979d = eVar;
        this.f303980e = i1Var;
        this.f303981f = context;
        this.f303982g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$checkIfRoleMysterious$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tb2.e eVar = this.f303979d;
        FinderJumpInfo finderJumpInfo = ((zd2.v0) eVar.a(zd2.v0.class)).f444233v1;
        if (finderJumpInfo != null) {
            Context context = this.f303981f;
            ((f5) bv4.n0.c(f5.class)).getClass();
            m9.e(b32.a1.f11528a, context, finderJumpInfo, new b1(eVar, context, this.f303982g), null, false, 24, null);
        }
        this.f303980e.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$checkIfRoleMysterious$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
