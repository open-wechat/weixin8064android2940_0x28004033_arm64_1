package no0;

import bg.m;
import bv4.n0;
import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTextReadEnable;
import iw1.e0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import js0.m0;
import ph5.b0;
import ph5.c0;
import ph5.p0;
import zj0.h0;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Map f312953a = new LinkedHashMap();

    public final void a(m mVar) {
        List listK;
        Map map = this.f312953a;
        m0 m0Var = (m0) ((h0) n0.c(h0.class));
        m0Var.getClass();
        boolean z16 = false;
        if (h0.na(m0Var, false, 1, null)) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMovieComposingTextReadEnable()) == 1) {
                z16 = true;
            }
        }
        switch (mVar.ordinal()) {
            case 5:
                listK = c0.k(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomRight, k.f312960h));
                if (z16) {
                    listK.add(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomLeft, k.f312961i));
                    break;
                }
                break;
            case 6:
                listK = c0.k(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g));
                if (z16) {
                    listK.add(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomLeft, k.f312961i));
                    break;
                }
                break;
            case 7:
                listK = c0.k(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomRight, k.f312960h));
                if (z16) {
                    listK.add(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomLeft, k.f312961i));
                    break;
                }
                break;
            case 8:
                listK = c0.i(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomRight, k.f312960h));
                break;
            case 9:
                listK = c0.i(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerBottomRight, k.f312960h));
                break;
            case 10:
                listK = c0.i(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g));
                break;
            case 11:
                listK = b0.c(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g));
                break;
            case 12:
                listK = c0.i(new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopLeft, k.f312958f), new h(MJHandleBoxItem.MJRectCorner.MJRectCornerTopRight, k.f312959g));
                break;
            default:
                listK = p0.f327427d;
                break;
        }
        map.put(mVar, listK);
    }
}
