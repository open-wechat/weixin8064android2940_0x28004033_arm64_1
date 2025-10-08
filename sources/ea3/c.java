package ea3;

import android.text.TextUtils;
import com.tencent.mm.plugin.mv.ui.uic.d8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import wq4.tg4;
import wq4.vg4;
import x50.i0;
import y50.n0;
import y50.o0;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a */
    public static final c f220024a = new c();

    /* renamed from: b */
    public static final u2 f220025b = new u2(20);

    /* renamed from: c */
    public static final u2 f220026c = new u2(20);

    /* renamed from: d */
    public static final u2 f220027d = new u2(20);

    /* renamed from: e */
    public static final u2 f220028e = new u2(20);

    /* renamed from: f */
    public static n0 f220029f;

    public final void a(LinkedList linkedList) {
        f0 f0Var;
        if (linkedList == null) {
            return;
        }
        m2.j("MicroMsg.Music.MusicLiveLinkCacheHelper", "saveMid2urlMap, map size:" + linkedList.size(), null);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            vg4 vg4Var = (vg4) it.next();
            if (vg4Var.f412500d == 0) {
                tg4 tg4Var = vg4Var.f412502f;
                if (tg4Var != null) {
                    String mid = tg4Var.f410742e;
                    o.f(mid, "mid");
                    String url = vg4Var.f412503g;
                    o.f(url, "url");
                    int i16 = vg4Var.f412504h;
                    boolean z16 = vg4Var.f412505i;
                    m2.j("MicroMsg.Music.MusicLiveLinkCacheHelper", "saveTempPlayUrl, mid:" + mid + ", url:" + url, null);
                    if (!TextUtils.isEmpty(mid) && !TextUtils.isEmpty(url)) {
                        f220025b.put(mid, url);
                        f220027d.put(mid, Integer.valueOf(i16));
                        f220028e.put(mid, Boolean.valueOf(z16));
                        f220026c.put(mid, Long.valueOf(System.currentTimeMillis()));
                        n0 n0Var = f220029f;
                        if (n0Var != null) {
                            d8 d8Var = (d8) n0Var;
                            d8Var.f142287a.K3(d8Var.f142288b);
                            ((i0) ((o0) bv4.n0.c(o0.class))).getClass();
                            f220029f = null;
                        }
                    }
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MicroMsg.Music.MusicLiveLinkCacheHelper", "linkInfo.info is null", null);
                }
            } else {
                m2.e("MicroMsg.Music.MusicLiveLinkCacheHelper", "errCode:" + vg4Var.f412500d + ", errMsg:" + vg4Var.f412501e, null);
            }
        }
    }
}
