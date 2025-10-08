package jq4;

import android.app.ProgressDialog;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.pluginsdk.ui.pin.PinnedHeaderRecyclerView;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.repairer.config.chatting.RepairerConfigFileSelectorMaxCount;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import ft2.l1;
import ft2.o1;
import ft2.p0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import st2.a0;

/* loaded from: classes10.dex */
public final class h implements l1 {
    public static long C;
    public final g A;
    public final iq4.d B;

    /* renamed from: d, reason: collision with root package name */
    public final FileSelectorUI f282309d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f282310e;

    /* renamed from: f, reason: collision with root package name */
    public final int f282311f;

    /* renamed from: g, reason: collision with root package name */
    public final int f282312g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f282313h;

    /* renamed from: i, reason: collision with root package name */
    public int f282314i;

    /* renamed from: m, reason: collision with root package name */
    public volatile long f282315m;

    /* renamed from: n, reason: collision with root package name */
    public final int f282316n;

    /* renamed from: o, reason: collision with root package name */
    public PinnedHeaderRecyclerView f282317o;

    /* renamed from: p, reason: collision with root package name */
    public iq4.q f282318p;

    /* renamed from: q, reason: collision with root package name */
    public String f282319q;

    /* renamed from: r, reason: collision with root package name */
    public String f282320r;

    /* renamed from: s, reason: collision with root package name */
    public long f282321s;

    /* renamed from: t, reason: collision with root package name */
    public o1 f282322t;

    /* renamed from: u, reason: collision with root package name */
    public int f282323u;

    /* renamed from: v, reason: collision with root package name */
    public int f282324v;

    /* renamed from: w, reason: collision with root package name */
    public int f282325w;

    /* renamed from: x, reason: collision with root package name */
    public volatile a f282326x;

    /* renamed from: y, reason: collision with root package name */
    public iq4.d f282327y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f282328z;

    public h(FileSelectorUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f282309d = activity;
        this.f282311f = 26;
        this.f282312g = 3;
        this.f282314i = qy1.d.g().c(new RepairerConfigFileSelectorMaxCount());
        this.f282315m = -1L;
        this.f282316n = 3;
        this.f282322t = o1.f233469d;
        this.f282323u = -1;
        this.f282324v = -1;
        this.A = new g(this);
        this.B = new e(this);
    }

    public final void a(List list) {
        System.currentTimeMillis();
        list.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (!w6.k(galleryItem$MediaItem.f130043d)) {
                m2.s("FS.AlbumFileUIC", "filter non exist media: %s.", galleryItem$MediaItem.f130043d);
                linkedList.add(galleryItem$MediaItem);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            list.remove((GalleryItem$MediaItem) it5.next());
        }
        System.currentTimeMillis();
    }

    public final void b(int i16, boolean z16) {
        GalleryItem$MediaItem galleryItem$MediaItem;
        long j16;
        iq4.q qVar = this.f282318p;
        if (qVar != null) {
            Object obj = qVar.f272050g.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            galleryItem$MediaItem = (GalleryItem$MediaItem) obj;
        } else {
            galleryItem$MediaItem = null;
        }
        if (!x8.K0(this.f282319q) && !kotlin.jvm.internal.o.b("medianote", this.f282320r)) {
            if (SystemClock.elapsedRealtime() - this.f282321s < 1000) {
                m2.s("FS.AlbumFileUIC", "sendImg btn event frequency limit", null);
                return;
            }
            m2.j("FS.AlbumFileUIC", "notifyMM switch to SendImgProxyUI", null);
            boolean z17 = false;
            if (galleryItem$MediaItem != null && galleryItem$MediaItem.getType() == 2) {
                z17 = true;
            }
            if (!z17) {
                if (galleryItem$MediaItem != null) {
                    try {
                        j16 = galleryItem$MediaItem.f130047h;
                    } catch (Exception unused) {
                    }
                } else {
                    j16 = 0;
                }
                a0.k(j16, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null, this.f282320r, false, 0, z16, galleryItem$MediaItem);
            }
        }
        a0.p(this.f282309d, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130047h : 0L, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null, this.f282320r, false, 0, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jq4.h.c():void");
    }

    public final void d(int i16) {
        FileSelectorUI fileSelectorUI = this.f282309d;
        int iQ6 = i16 + fileSelectorUI.Q6();
        fileSelectorUI.Z6();
        if (iQ6 == 0) {
            fileSelectorUI.enableOptionMenu(false);
            fileSelectorUI.updateOptionMenuText(1, fileSelectorUI.getString(R.string.f46523ya));
            return;
        }
        fileSelectorUI.enableOptionMenu(true);
        fileSelectorUI.updateOptionMenuText(1, fileSelectorUI.getString(R.string.f46523ya) + '(' + iQ6 + "/9)");
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        if (j16 != this.f282315m) {
            m2.s("FS.AlbumFileUIC", "%s %s, not my query, ignore.", Long.valueOf(j16), Long.valueOf(this.f282315m));
            m2.s("FS.AlbumFileUIC", "If you saw too mush this log, maybe user had too many photos. This can be optimized.", null);
            return;
        }
        if (linkedList == null) {
            m2.e("FS.AlbumFileUIC", "onQueryMediaFinished, null == mediaItems", null);
            return;
        }
        iq4.q qVar = this.f282318p;
        if (qVar != null) {
            qVar.y();
        }
        linkedList.size();
        iq4.q qVar2 = this.f282318p;
        if (qVar2 != null) {
            if (z16 || qVar2.y() > linkedList.size()) {
                a(linkedList);
            } else {
                List listSubList = linkedList.subList(qVar2.y(), linkedList.size());
                kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                a(listSubList);
            }
            LinkedList linkedList2 = new LinkedList(linkedList);
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(this.f282318p == null);
            boolean z17 = x8.f182599a;
            objArr[1] = c4.b(true);
            m2.j("FS.AlbumFileUIC", "[onQueryMediaFinished] adapter is null?:%s %s", objArr);
            if (this.f282318p != null) {
                b bVar = new b();
                bVar.f282298d = new WeakReference(this.f282318p);
                bVar.f282299e = new WeakReference(this.f282313h);
                bVar.f282300f = new WeakReference(this.f282317o);
                bVar.f282301g = linkedList2;
                bVar.f282302h = z16;
                if (a.f282295d == this.f282326x) {
                    this.f282326x = a.f282296e;
                }
                p0.m().c(bVar);
            }
        }
    }
}
