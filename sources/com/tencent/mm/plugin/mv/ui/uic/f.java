package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import wq4.j05;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f142304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ft4.d f142305e;

    public f(q qVar, ft4.d dVar) {
        this.f142304d = qVar;
        this.f142305e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j05 j05Var = ((hb3.b) this.f142305e).f260460b;
        String str = j05Var.f402012f;
        if (str == null) {
            str = "";
        }
        String str2 = j05Var.f402013g;
        String str3 = str2 != null ? str2 : "";
        q qVar = this.f142304d;
        int iB3 = q.B3(qVar, j05Var, str, str3);
        WxLinearLayoutManager wxLinearLayoutManager = (WxLinearLayoutManager) ((oh5.n) qVar.f142547e).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iB3));
        Collections.reverse(arrayList);
        ie0.a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC$onCreate$2$1$3$onChanged$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        wxLinearLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wxLinearLayoutManager, "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC$onCreate$2$1$3$onChanged$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        qVar.getRecyclerView().post(new e(qVar));
    }
}
