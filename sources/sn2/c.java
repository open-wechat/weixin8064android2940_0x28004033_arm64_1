package sn2;

import android.os.Message;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.base.MediaPlayBanner;
import com.tencent.mm.sdk.platformtools.n3;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c implements n3 {

    /* renamed from: d */
    public final /* synthetic */ MediaPlayBanner f357625d;

    public c(MediaPlayBanner mediaPlayBanner) {
        this.f357625d = mediaPlayBanner;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        o.g(it, "it");
        if (it.what == 1) {
            MediaPlayBanner mediaPlayBanner = this.f357625d;
            c2 adapter = mediaPlayBanner.getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) > 1) {
                int focusPosition = mediaPlayBanner.getFocusPosition() + 1;
                c2 adapter2 = mediaPlayBanner.getAdapter();
                if (focusPosition < (adapter2 != null ? adapter2.getItemCount() : 0)) {
                    mediaPlayBanner.a(focusPosition, true);
                    MediaPlayBanner.b(mediaPlayBanner, 0L, 1, null);
                } else {
                    c2 adapter3 = mediaPlayBanner.getAdapter();
                    if (focusPosition == (adapter3 != null ? adapter3.getItemCount() : 0)) {
                        c2 adapter4 = mediaPlayBanner.getAdapter();
                        if (adapter4 instanceof uw4.d) {
                            try {
                                ((uw4.d) adapter4).unregisterAdapterDataObserver(mediaPlayBanner.f123868o);
                            } catch (Exception unused) {
                            }
                            uw4.d dVar = (uw4.d) adapter4;
                            int itemCount = dVar.getItemCount();
                            dVar.f376499d.add(itemCount, dVar.f376499d.get(0));
                            dVar.notifyItemInserted(itemCount);
                            mediaPlayBanner.getRecyclerView().setItemAnimator(null);
                            mediaPlayBanner.a(focusPosition, false);
                            Object obj = it.obj;
                            Long l16 = obj instanceof Long ? (Long) obj : null;
                            mediaPlayBanner.postDelayed(new b(adapter4, mediaPlayBanner), (l16 != null ? l16.longValue() : 2500L) / 5);
                        }
                    }
                }
            }
        }
        return true;
    }
}
