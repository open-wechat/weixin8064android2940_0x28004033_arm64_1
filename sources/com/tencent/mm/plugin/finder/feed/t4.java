package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.ld0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f103202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f103203e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(ld0 ld0Var, b7 b7Var) {
        super(0);
        this.f103202d = ld0Var;
        this.f103203e = b7Var;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        RecyclerView recyclerView;
        ld0 ld0Var = this.f103202d;
        if (ld0Var.field_failedFlag != 3) {
            im2.l lVar = im2.l.f270995d;
            lVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionManager", "rePost " + ld0Var, null);
            ld0Var.field_state = 1;
            ld0Var.field_canRemove = 0;
            ld0Var.D0().setCreatetime(nt0.kc.a() / 1000);
            ld0Var.field_postTime = nt0.kc.a();
            ld0Var.field_tryCount = 0L;
            lVar.d(new im2.b(ld0Var, null, 0, 6, null));
        } else if (ld0Var.F0() == 2) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).qc().R0(ld0Var.field_localCommentId);
            im2.l.f270995d.f(ld0Var, null, 0, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "onClickResendComment unknown:" + ld0Var.F0(), null);
        }
        tn2.n nVar = this.f103203e.f100482o;
        if (nVar != null && (recyclerView = nVar.s().getRecyclerView()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onClickResendComment$1$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onClickResendComment$1$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
