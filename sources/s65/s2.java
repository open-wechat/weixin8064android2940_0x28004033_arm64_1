package s65;

import android.os.Message;
import com.tencent.mm.view.MediaBanner;

/* loaded from: classes9.dex */
public final class s2 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ MediaBanner f352626d;

    public s2(MediaBanner mediaBanner) {
        this.f352626d = mediaBanner;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 1) {
            MediaBanner mediaBanner = this.f352626d;
            androidx.recyclerview.widget.c2 adapter = mediaBanner.getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) > 1) {
                int focusPosition = mediaBanner.getFocusPosition() + 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaBanner", "[handleMsg] targetPosition:" + focusPosition, null);
                androidx.recyclerview.widget.c2 adapter2 = mediaBanner.getAdapter();
                if (focusPosition < (adapter2 != null ? adapter2.getItemCount() : 0)) {
                    mediaBanner.a(focusPosition, true);
                    mediaBanner.b();
                } else {
                    androidx.recyclerview.widget.c2 adapter3 = mediaBanner.getAdapter();
                    if (focusPosition == (adapter3 != null ? adapter3.getItemCount() : 0)) {
                        androidx.recyclerview.widget.c2 adapter4 = mediaBanner.getAdapter();
                        if (adapter4 instanceof uw4.d) {
                            try {
                                adapter4.unregisterAdapterDataObserver(mediaBanner.getDataObserver());
                            } catch (Exception unused) {
                            }
                            uw4.d dVar = (uw4.d) adapter4;
                            int itemCount = dVar.getItemCount();
                            dVar.f376499d.add(itemCount, dVar.f376499d.get(0));
                            dVar.notifyItemInserted(itemCount);
                            mediaBanner.getPagerView().setItemAnimator(null);
                            mediaBanner.a(focusPosition, false);
                            mediaBanner.postDelayed(new r2(adapter4, mediaBanner), 500L);
                        }
                    }
                }
            }
        }
        return true;
    }
}
