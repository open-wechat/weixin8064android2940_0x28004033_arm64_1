package pu4;

import com.tencent.mm.sticker.loader.StickerLoadInfo;
import java.util.Iterator;
import java.util.LinkedList;
import pj0.u;

/* loaded from: classes10.dex */
public abstract class o extends pj0.d {

    /* renamed from: f */
    public final StickerLoadInfo f330818f;

    /* renamed from: g */
    public final LinkedList f330819g;

    public o(StickerLoadInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f330818f = info;
        this.f330819g = new LinkedList();
    }

    public void e(boolean z16) {
        Iterator it = this.f330819g.iterator();
        while (it.hasNext()) {
            ((di5.l) it.next()).invoke(Boolean.valueOf(z16));
        }
        if (z16) {
            b(u.f327774f);
        } else {
            b(u.f327775g);
        }
    }
}
