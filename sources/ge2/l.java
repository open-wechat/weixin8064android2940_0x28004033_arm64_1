package ge2;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class l extends c2 {

    /* renamed from: d */
    public final LiveRoomControllerStore f237751d;

    /* renamed from: e */
    public final oh5.g f237752e;

    /* renamed from: f */
    public boolean f237753f;

    /* renamed from: g */
    public final LinkedList f237754g;

    public l(LiveRoomControllerStore store) {
        kotlin.jvm.internal.o.g(store, "store");
        this.f237751d = store;
        this.f237752e = oh5.h.a(new k(this));
        this.f237754g = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f237754g.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:587:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0952  */
    /* JADX WARN: Type inference failed for: r25v4, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30, types: [android.view.ViewGroup] */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r38, int r39) {
        /*
            Method dump skipped, instructions count: 2522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ge2.l.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dta, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new e(viewInflate);
    }
}
