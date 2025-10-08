package gq;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class i0 extends r0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f255207m = 0;

    /* renamed from: f, reason: collision with root package name */
    public final View f255208f;

    /* renamed from: g, reason: collision with root package name */
    public final View f255209g;

    /* renamed from: h, reason: collision with root package name */
    public final View f255210h;

    /* renamed from: i, reason: collision with root package name */
    public final h0 f255211i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255208f = itemView.findViewById(R.id.dcr);
        View viewFindViewById = itemView.findViewById(R.id.dcs);
        this.f255209g = viewFindViewById;
        this.f255210h = itemView.findViewById(R.id.dct);
        this.f255211i = new h0(this);
        itemView.addOnAttachStateChangeListener(new f0(this));
        itemView.setOnClickListener(null);
        viewFindViewById.setOnClickListener(new e0(this));
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        i();
    }

    public final void i() {
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
        if (((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92261c) {
            View view = this.f255208f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f255209g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f255210h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f255208f;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f255209g;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f255210h;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/emoji/panel/adapter/GroupSyncViewHolder", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
