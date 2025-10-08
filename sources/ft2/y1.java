package ft2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class y1 {

    /* renamed from: d, reason: collision with root package name */
    public static final y1 f233558d = x1.f233557a;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f233559a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f233560b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public o1 f233561c = o1.f233469d;

    public y1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(n1 preload) {
        kotlin.jvm.internal.o.g(preload, "preload");
        this.f233559a.add(preload);
    }

    public final void b(o1 state, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(state, "state");
        if (this.f233561c != state) {
            this.f233561c = state;
        }
        Iterator it = this.f233559a.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) it.next();
            if (o1.f233469d == state && n1Var.a()) {
                c(n1Var.b(state, this.f233561c, i16, i17, i18));
            }
            if (!n1Var.a()) {
                c(n1Var.b(state, this.f233561c, i16, i17, i18));
            }
        }
    }

    public final void c(Set set) throws Throwable {
        ArrayList arrayList = this.f233560b;
        arrayList.size();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < arrayList.size()) {
                j jVarG = p0.g();
                String strN = ((GalleryItem$MediaItem) arrayList.get(iIntValue)).n();
                int type = ((GalleryItem$MediaItem) arrayList.get(iIntValue)).getType();
                String str = ((GalleryItem$MediaItem) arrayList.get(iIntValue)).f130043d;
                long j16 = ((GalleryItem$MediaItem) arrayList.get(iIntValue)).f130047h;
                long j17 = ((GalleryItem$MediaItem) arrayList.get(iIntValue)).f130048i;
                jVarG.getClass();
                if (x8.K0(strN)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CacheService", "trySubmitPreDecodeTask, file path is invalid.", null);
                } else {
                    st2.a0.d(strN, null, -1);
                    Bitmap bitmapA = jVarG.f233440a.a(st2.a0.c(strN, null, j17));
                    if (bitmapA == null || bitmapA.isRecycled()) {
                        e1 e1Var = jVarG.f233445f;
                        if (e1Var.size() > 82) {
                            String str2 = ((h) e1Var.d()).f233411d;
                        }
                        e1Var.add(new h(jVarG, strN, type, str, j16, 12288, j17));
                        jVarG.i();
                    }
                }
            }
        }
    }

    public final void d(List mediaItems) {
        kotlin.jvm.internal.o.g(mediaItems, "mediaItems");
        mediaItems.size();
        ArrayList arrayList = this.f233560b;
        arrayList.clear();
        arrayList.addAll(mediaItems);
    }
}
