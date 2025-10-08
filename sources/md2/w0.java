package md2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f304259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f304261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.y2 f304262g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f304263h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304264i;

    public w0(Context context, int i16, int i17, com.tencent.mm.storage.y2 y2Var, kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f304259d = context;
        this.f304260e = i16;
        this.f304261f = i17;
        this.f304262g = y2Var;
        this.f304263h = c0Var;
        this.f304264i = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$checkGiftLegalArgeement$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new v0(this.f304259d, this.f304260e, this.f304261f, this.f304262g, this.f304263h, this.f304264i, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$checkGiftLegalArgeement$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
