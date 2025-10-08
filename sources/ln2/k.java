package ln2;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.sticker.StickerEffectView;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final View f298853a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f298854b;

    /* renamed from: c, reason: collision with root package name */
    public final f f298855c;

    public k(StickerEffectView stickerEffectView, View itemView, boolean z16) {
        o.g(itemView, "itemView");
        this.f298853a = itemView;
        View viewFindViewById = itemView.findViewById(R.id.d_1);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f298854b = recyclerView;
        f fVar = new f();
        this.f298855c = fVar;
        fVar.f298846h = stickerEffectView.f123036z;
        if (z16) {
            fVar.f298847i = new j(this, stickerEffectView);
        }
        recyclerView.setAdapter(fVar);
        recyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(), 5));
        recyclerView.setItemAnimator(null);
    }
}
