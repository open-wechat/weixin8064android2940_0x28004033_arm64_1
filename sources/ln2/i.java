package ln2;

import com.tencent.mm.plugin.finder.video.sticker.StickerEffectView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import org.json.JSONException;
import pj0.p;
import pj0.u;
import pu4.o;

/* loaded from: classes10.dex */
public final class i implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StickerEffectView f298850a;

    public i(StickerEffectView stickerEffectView) {
        this.f298850a = stickerEffectView;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) throws JSONException {
        f fVar;
        o task = (o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        StickerEffectView stickerEffectView = this.f298850a;
        if (kotlin.jvm.internal.o.b(stickerEffectView.f123034x, task.f330818f.f183206e)) {
            m2.j(stickerEffectView.f123032v, "onLoaderFin: " + stickerEffectView.f123034x + ", " + status, null);
            StickerEffectView.A(stickerEffectView, status);
            Iterator it = stickerEffectView.f123033w.f298856d.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar != null && (fVar = kVar.f298855c) != null) {
                    if (kotlin.jvm.internal.o.b(fVar.f298844f, stickerEffectView.f123034x) && fVar.f298845g) {
                        fVar.f298845g = false;
                        fVar.notifyItemChanged(fVar.f298843e);
                    }
                }
            }
        }
    }
}
