package ln2;

import com.tencent.mm.plugin.finder.video.sticker.StickerEffectView;
import di5.p;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import pj0.u;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class h extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerEffectView f298849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(StickerEffectView stickerEffectView) {
        super(2);
        this.f298849d = stickerEffectView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        f fVar;
        f fVar2;
        ((Number) obj).intValue();
        ou4.d lensItem = (ou4.d) obj2;
        o.g(lensItem, "lensItem");
        StickerEffectView stickerEffectView = this.f298849d;
        dw3 dw3Var = lensItem.f322550a;
        stickerEffectView.f123035y = dw3Var;
        stickerEffectView.f123034x = dw3Var.f397704d;
        l lVar = stickerEffectView.f123033w;
        Iterator it = lVar.f298856d.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar != null && (fVar2 = kVar.f298855c) != null) {
                String str = stickerEffectView.f123034x;
                if (!o.b(fVar2.f298844f, str)) {
                    fVar2.f298844f = str;
                    Iterator it5 = fVar2.f298842d.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        if (o.b(((ou4.d) it5.next()).f322550a.f397704d, str)) {
                            break;
                        }
                        i16++;
                    }
                    int i17 = fVar2.f298843e;
                    if (i17 != i16) {
                        fVar2.f298845g = false;
                        fVar2.notifyItemChanged(i17);
                        fVar2.f298843e = i16;
                        fVar2.notifyItemChanged(i16);
                    }
                }
            }
        }
        u uVarC = stickerEffectView.f123034x == null ? u.f327774f : pu4.i.f330806a.c(dw3Var);
        if (uVarC == u.f327774f) {
            StickerEffectView.A(stickerEffectView, uVarC);
        } else {
            Iterator it6 = lVar.f298856d.iterator();
            while (it6.hasNext()) {
                k kVar2 = (k) it6.next();
                if (kVar2 != null && (fVar = kVar2.f298855c) != null) {
                    if (o.b(fVar.f298844f, stickerEffectView.f123034x) && !fVar.f298845g) {
                        fVar.f298845g = true;
                        fVar.notifyItemChanged(fVar.f298843e);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
