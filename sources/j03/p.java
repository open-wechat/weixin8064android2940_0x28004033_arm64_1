package j03;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.lite.media.album.LiteAppGridLayoutManager;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.pulldown.MMWeUIBounceView;
import com.tencent.mm.ui.widget.pulldown.WeUIBounceViewV2;
import com.tencent.mm.vfs.w6;
import ft2.l1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import qt2.e2;
import vj.u7;
import y10.g0;
import y10.h0;
import y10.i0;
import y10.k0;
import yt4.e1;

/* loaded from: classes10.dex */
public class p extends FrameLayout implements l1, j {
    public boolean A;
    public int B;
    public int C;
    public i0 D;
    public GalleryItem$AlbumItem E;
    public final z F;
    public LinkedList G;
    public final ArrayList H;
    public boolean I;

    /* renamed from: J */
    public LinkedList f275340J;
    public final LinkedList K;
    public final h0 L;
    public final g0 M;
    public final k N;

    /* renamed from: d */
    public final String f275341d;

    /* renamed from: e */
    public final Context f275342e;

    /* renamed from: f */
    public final Activity f275343f;

    /* renamed from: g */
    public boolean f275344g;

    /* renamed from: h */
    public boolean f275345h;

    /* renamed from: i */
    public boolean f275346i;

    /* renamed from: m */
    public yt4.g0 f275347m;

    /* renamed from: n */
    public boolean f275348n;

    /* renamed from: o */
    public boolean f275349o;

    /* renamed from: p */
    public View f275350p;

    /* renamed from: q */
    public View f275351q;

    /* renamed from: r */
    public View f275352r;

    /* renamed from: s */
    public RecyclerView f275353s;

    /* renamed from: t */
    public p55.j f275354t;

    /* renamed from: u */
    public n f275355u;

    /* renamed from: v */
    public TextView f275356v;

    /* renamed from: w */
    public int f275357w;

    /* renamed from: x */
    public String f275358x;

    /* renamed from: y */
    public String f275359y;

    /* renamed from: z */
    public boolean f275360z;

    public p(Context context, Activity activity, z zVar) {
        super(context);
        this.f275341d = "android.permission.WRITE_EXTERNAL_STORAGE";
        this.f275344g = true;
        this.f275345h = false;
        this.f275348n = false;
        this.f275349o = false;
        this.f275357w = 9;
        this.f275358x = "single";
        this.f275359y = "disable";
        this.f275360z = false;
        this.A = false;
        this.B = 3;
        this.C = 3;
        this.H = new ArrayList();
        this.I = false;
        this.f275340J = new LinkedList();
        this.K = new LinkedList();
        this.L = new p$$a(this);
        this.M = new g0() { // from class: j03.p$$b
            @Override // y10.g0
            public final boolean a(LinkedList linkedList, Boolean bool) {
                GalleryItem$AlbumItem galleryItem$AlbumItem;
                p pVar = this.f275362a;
                pVar.getClass();
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "IonAlbumQueryResultFunction! switch:%B size:%d", bool, Integer.valueOf(linkedList.size()));
                if (!linkedList.isEmpty()) {
                    if (pVar.G != null && linkedList.size() != pVar.G.size()) {
                        pVar.f275345h = true;
                    }
                    if (pVar.f275345h || pVar.E == null) {
                        m2.j("MicroMsg.LiteAppAlbumViewImpl", "first result switch:%B!", bool);
                        pVar.E = (GalleryItem$AlbumItem) linkedList.get(0);
                        pVar.f275345h = false;
                    }
                    pVar.G = linkedList;
                    GalleryItem$AlbumItem galleryItem$AlbumItem2 = pVar.E;
                    m2.j("MicroMsg.LiteAppAlbumViewImpl", "before refreshCurrentFolder folder:%s %s", galleryItem$AlbumItem2.f130028d, galleryItem$AlbumItem2.f130031g);
                    GalleryItem$AlbumItem galleryItem$AlbumItem3 = pVar.E;
                    Iterator it = pVar.G.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            galleryItem$AlbumItem = (GalleryItem$AlbumItem) pVar.G.get(0);
                            break;
                        }
                        galleryItem$AlbumItem = (GalleryItem$AlbumItem) it.next();
                        if (galleryItem$AlbumItem3.f130028d.equals(galleryItem$AlbumItem.f130028d) && galleryItem$AlbumItem3.f130031g.equals(galleryItem$AlbumItem.f130031g)) {
                            break;
                        }
                    }
                    pVar.E = galleryItem$AlbumItem;
                    m2.j("MicroMsg.LiteAppAlbumViewImpl", "after refreshCurrentFolder folder:%s %s", galleryItem$AlbumItem.f130028d, galleryItem$AlbumItem.f130031g);
                    pVar.f275349o = true;
                    GalleryItem$AlbumItem galleryItem$AlbumItem4 = pVar.E;
                    String str = galleryItem$AlbumItem4.f130031g;
                    if (str == null) {
                        str = "";
                    }
                    ((ft2.d) pVar.D).c(galleryItem$AlbumItem4.f130028d, bool, str);
                }
                return true;
            }
        };
        this.N = new p$$c(this);
        this.f275342e = context;
        this.f275343f = activity;
        this.F = zVar;
    }

    public static String f(int i16) {
        if (i16 == 1) {
            return "image";
        }
        if (i16 == 2) {
            return "video";
        }
        if (i16 == 6) {
            return "image";
        }
        m2.s("MicroMsg.LiteAppAlbumViewImpl", "can not conver type:%d", Integer.valueOf(i16));
        return Platform.UNKNOWN;
    }

    private void setAdapterMode(String str) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setAdapterMode:%s", str);
        str.getClass();
        switch (str) {
            case "single":
                n nVar = this.f275355u;
                nVar.f275329p = true;
                nVar.C(1);
                n nVar2 = this.f275355u;
                nVar2.f275330q = true;
                nVar2.f275331r = false;
                nVar2.v();
                break;
            case "multi":
                n nVar3 = this.f275355u;
                nVar3.f275329p = false;
                nVar3.f275330q = false;
                nVar3.C(this.f275357w);
                n nVar4 = this.f275355u;
                nVar4.f275331r = true;
                nVar4.v();
                break;
            case "exclusive-video-single":
                n nVar5 = this.f275355u;
                nVar5.f275329p = true;
                nVar5.f275330q = true;
                nVar5.C(this.f275357w);
                n nVar6 = this.f275355u;
                nVar6.f275331r = true;
                nVar6.v();
                break;
            case "exclusive":
                n nVar7 = this.f275355u;
                nVar7.f275329p = true;
                nVar7.f275330q = false;
                nVar7.C(this.f275357w);
                n nVar8 = this.f275355u;
                nVar8.f275331r = true;
                nVar8.v();
                break;
            default:
                n nVar9 = this.f275355u;
                nVar9.f275329p = true;
                nVar9.C(1);
                n nVar10 = this.f275355u;
                nVar10.f275330q = true;
                nVar10.f275331r = false;
                nVar10.v();
                break;
        }
    }

    public final void a(int i16) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "QueryMedia type:%d livePhoto:%b LivePhotoOsSupportLivePhoto:%b", Integer.valueOf(i16), Boolean.valueOf(this.f275360z), Boolean.valueOf(this.A));
        if (this.D != null) {
            if (!this.f275348n || this.f275347m == null || c()) {
                ((ft2.d) this.D).b(this.B, Boolean.valueOf(this.f275360z && this.A));
            }
        }
    }

    public void b() {
        boolean zAa = ((g70.f) ((h70.j) n0.c(h70.j.class))).aa(this.f275342e);
        this.f275344g = zAa;
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkBottomPermissionTipsForOnlyCanShowMediaPart needReCheck:%b", Boolean.valueOf(zAa));
        if (!this.f275344g) {
            View view = this.f275352r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (this.f275352r == null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "init bottomGuidePermissionTipsView", null);
            ViewStub viewStub = (ViewStub) this.f275350p.findViewById(R.id.s_2);
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.e9i);
                View viewInflate = viewStub.inflate();
                this.f275352r = viewInflate;
                viewInflate.setOnClickListener(new u(this));
            }
        }
        View view2 = this.f275352r;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final boolean c() {
        if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).ga(yt4.h0.STORAGE, this.f275347m, new v(this))) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "getBusinessPermission true!", null);
            return false;
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "getBusinessPermission false!", null);
        this.f275348n = false;
        return true;
    }

    public final boolean d() {
        Context context;
        int i16;
        boolean zGa;
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context2 = getContext();
        ((g70.f) jVar).getClass();
        if (yn.e.b(context2)) {
            zGa = true;
        } else {
            h70.j jVar2 = (h70.j) n0.c(h70.j.class);
            Activity activity = this.f275343f;
            String[] strArr = {this.f275341d};
            String string = getContext().getString(R.string.hht);
            if (Build.VERSION.SDK_INT < 33) {
                context = getContext();
                i16 = R.string.ny6;
            } else {
                context = getContext();
                i16 = R.string.ny1;
            }
            zGa = ((g70.f) jVar2).ga(activity, strArr, 145, string, context.getString(i16));
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkMediaStorageOnCreate: %b", Boolean.valueOf(zGa));
        return zGa;
    }

    public final void e() {
        if (!this.f275348n || this.f275347m == null || c()) {
            if (i()) {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkPermissionAndQuery: hadMediaStorage", null);
                o();
            } else {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkPermissionAndQuery: not hadMediaStorage", null);
                p(Boolean.TRUE);
            }
        }
    }

    public final Map g(int i16, int i17, long j16, int i18, int i19) {
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(i16));
        map.put("height", Integer.valueOf(i17));
        map.put("size", Long.valueOf(j16));
        map.put("duration", Integer.valueOf(i18));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_FRAMERATE, Integer.valueOf(i19));
        return map;
    }

    public final Map h(GalleryItem$MediaItem galleryItem$MediaItem) {
        if (galleryItem$MediaItem.getType() == 2) {
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItem;
            int iRound = (int) Math.round(galleryItem$VideoMediaItem.f130059w / 1000);
            int i16 = galleryItem$VideoMediaItem.f130061y;
            int i17 = galleryItem$VideoMediaItem.f130060x;
            int i18 = galleryItem$VideoMediaItem.B;
            long jL = w6.l(galleryItem$MediaItem.f130043d);
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "get webView localId video duration:%d width:%d height:%d framerate:%d size:%d", Integer.valueOf(iRound), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(jL));
            return g(i16, i17, jL, iRound, i18);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        String strN = galleryItem$MediaItem.getType() == 6 ? galleryItem$MediaItem.n() : galleryItem$MediaItem.f130043d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(strN);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "getItemInfo", "(Lcom/tencent/mm/plugin/gallery/model/GalleryItem$MediaItem;)Ljava/util/Map;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "getItemInfo", "(Lcom/tencent/mm/plugin/gallery/model/GalleryItem$MediaItem;)Ljava/util/Map;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        int i19 = options.outWidth;
        int i26 = options.outHeight;
        long jL2 = w6.l(strN);
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "get webView localId image width:%d height:%d size:%d", Integer.valueOf(i19), Integer.valueOf(i26), Long.valueOf(jL2));
        return g(i19, i26, jL2, 0, 0);
    }

    public boolean i() {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = getContext();
        ((g70.f) jVar).getClass();
        boolean zD = pp4.u.d(context, this.f275341d, true);
        this.f275346i = zD;
        return zD;
    }

    public void j() {
        View view = this.f275351q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "hideNoPermissioView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "hideNoPermissioView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView recyclerView = this.f275353s;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    public void k() throws Resources.NotFoundException {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e9j, (ViewGroup) this, false);
        this.f275350p = viewInflate;
        addView(viewInflate, -1, -1);
        this.f275355u = new n(getContext(), this);
        this.f275351q = this.f275350p.findViewById(R.id.tcl);
        this.f275353s = (RecyclerView) this.f275350p.findViewById(R.id.tcn);
        this.f275356v = (TextView) findViewById(R.id.tcm);
        Context context = this.f275342e;
        this.f275354t = new MMWeUIBounceView(context);
        ViewGroup viewGroup = (ViewGroup) this.f275353s.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f275353s);
        }
        this.f275354t.setView(this.f275353s);
        ((WeUIBounceViewV2) this.f275354t).p();
        addView(this.f275354t.getView(), 0);
        this.f275353s.setLayoutManager(new LiteAppGridLayoutManager(getContext(), 4));
        RecyclerView recyclerView = this.f275353s;
        k0 k0Var = (k0) n0.c(k0.class);
        Context context2 = getContext();
        ((x10.y) k0Var).getClass();
        Resources resources = context2.getResources();
        ArrayList arrayList = new ArrayList();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.a1z);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.a1z);
        Object obj = u3.j.f369215a;
        recyclerView.N(new e2(dimensionPixelSize, dimensionPixelSize2, u3.f.a(context2, R.color.rn), true, arrayList, 0, 0, null));
        this.f275355u.f275335v = this.N;
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        if (yn.e.b(context)) {
            l lVar = new l(2);
            this.f275355u.A(2);
            LinkedList linkedList = this.f275355u.f275327n;
            linkedList.remove(lVar);
            linkedList.add(lVar);
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "initView: add selectSystemMediaHeader", null);
        }
        n nVar = this.f275355u;
        nVar.f275326m = this.B;
        nVar.C(this.f275357w);
        this.f275355u.f275331r = true;
        setAdapterMode(this.f275358x);
        RecyclerView recyclerView2 = this.f275353s;
        n nVar2 = this.f275355u;
        nVar2.getClass();
        recyclerView2.setAdapter(nVar2);
        b();
        ((x10.y) ((k0) n0.c(k0.class))).getClass();
        ft2.d dVar = new ft2.d();
        this.D = dVar;
        g0 g0Var = this.M;
        int i16 = this.B;
        h0 h0Var = this.L;
        m2.j("MicroMsg.AlbumMediaQueryServiceImpl", "setup: queryType=" + i16, null);
        dVar.f233373a = g0Var;
        dVar.f233374b = i16;
        dVar.f233376d = h0Var;
        this.f275346i = d();
        ((br.q) ((u7) n0.c(u7.class))).getClass();
        this.A = oo.b.f321165e;
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "init checkMediaStorage[%b] LivePhotoOsSupportLivePhoto[%b]", Boolean.valueOf(this.f275346i), Boolean.valueOf(this.A));
        if (this.f275346i) {
            a(this.B);
        } else {
            this.f275353s.setVisibility(8);
        }
    }

    public final boolean l(GalleryItem$MediaItem galleryItem$MediaItem) {
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            if (((GalleryItem$MediaItem) it.next()).f130043d.equals(galleryItem$MediaItem.f130043d)) {
                return false;
            }
        }
        return true;
    }

    public void m(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "onSelectItemChanged count:%d, position:%d selectPosition:%d, type:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        ArrayList arrayList = this.f275355u.f275323g;
        if (i19 == 0) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) arrayList.get(i18);
            if (l(galleryItem$MediaItem)) {
                ArrayList arrayList2 = this.H;
                arrayList2.add(galleryItem$MediaItem);
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "new item, add to cache:%d", Integer.valueOf(arrayList2.size()));
            }
        }
        n(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.util.ArrayList r18) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.p.n(java.util.ArrayList):void");
    }

    public void o() {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "showGalleryAfterPermissionRequestSuccess: ", null);
        j();
        b();
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        if (yn.e.b(this.f275342e)) {
            l lVar = new l(2);
            n nVar = this.f275355u;
            if (nVar != null) {
                nVar.A(2);
                LinkedList linkedList = this.f275355u.f275327n;
                linkedList.remove(lVar);
                linkedList.add(lVar);
            }
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "initView: add selectSystemMediaHeader", null);
        } else {
            n nVar2 = this.f275355u;
            if (nVar2 != null) {
                nVar2.A(2);
            }
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "initView: delete selectSystemMediaHeader", null);
        }
        a(this.B);
    }

    public void p(Boolean bool) {
        String string;
        String str = null;
        if (this.f275351q == null || this.f275353s == null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "[showNoPermissionView] view found null, return", null);
            return;
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "showNoPermissionView: from sys=%b", bool);
        View view = this.f275351q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "showNoPermissionView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl", "showNoPermissionView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f275353s.setVisibility(8);
        TextView textView = (TextView) this.f275351q.findViewById(R.id.qr);
        TextView textView2 = (TextView) this.f275351q.findViewById(R.id.qs);
        oj.o0(textView2.getPaint(), 0.8f);
        if (bool.booleanValue()) {
            textView.setText(Build.VERSION.SDK_INT < 33 ? R.string.ny5 : R.string.ny4);
            textView2.setOnClickListener(new s(this));
            return;
        }
        yt4.g0 g0Var = this.f275347m;
        String str2 = g0Var == null ? "" : g0Var.f439616d;
        if (Build.VERSION.SDK_INT < 33) {
            Context context = getContext();
            ((e1) ((yt4.n0) n0.c(yt4.n0.class))).getClass();
            if (str2 != null && (str = (String) zt4.i.f447427d.get(str2)) == null) {
                str = "";
            }
            string = context.getString(R.string.ny2, str != null ? str : "");
        } else {
            Context context2 = getContext();
            ((e1) ((yt4.n0) n0.c(yt4.n0.class))).getClass();
            if (str2 != null && (str = (String) zt4.i.f447427d.get(str2)) == null) {
                str = "";
            }
            string = context2.getString(R.string.ny3, str != null ? str : "");
        }
        textView.setText(string);
        textView2.setOnClickListener(new t(this));
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "onQueryMediaFinished size:%d", Integer.valueOf(linkedList.size()));
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.p.q(java.util.ArrayList):void");
    }

    public void r() {
        LinkedList linkedList = this.K;
        linkedList.clear();
        Iterator it = this.f275340J.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            int type = galleryItem$MediaItem.getType();
            int i16 = this.C;
            boolean z16 = true;
            if (i16 != 3 && i16 != type && (i16 != 1 || type != 6)) {
                z16 = false;
            }
            if (z16) {
                linkedList.add(galleryItem$MediaItem);
            }
        }
    }

    public void setBusiness(int i16) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setBusiness:%d", Integer.valueOf(i16));
        for (yt4.g0 g0Var : yt4.g0.values()) {
            int i17 = g0Var.f439617e;
            if (i17 == i16) {
                this.f275347m = g0Var;
                this.f275348n = true;
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "business matched! %d %s", Integer.valueOf(i17), this.f275347m.f439616d);
                return;
            }
        }
        this.f275348n = false;
    }

    public void setLivePhoto(boolean z16) {
        this.f275360z = z16;
        if (this.f275355u != null) {
            this.f275345h = true;
            this.I = true;
            if (this.f275346i) {
                a(this.B);
            }
        }
    }

    public void setPreview(String str) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setPreview:%s", str);
        this.f275359y = str;
    }

    public void setQueryMode(String str) {
        this.f275358x = str;
        if (this.f275355u != null) {
            setAdapterMode(str);
        }
    }

    public void setQueryType(int i16) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setQueryType %d", Integer.valueOf(i16));
        this.B = i16;
        n nVar = this.f275355u;
        if (nVar != null) {
            nVar.f275326m = i16;
            this.f275345h = true;
            this.I = true;
            if (this.f275346i) {
                a(i16);
            }
        }
    }

    public void setSelectLimitCount(int i16) {
        if (this.f275355u != null && !"single".equals(this.f275358x)) {
            this.f275355u.C(i16);
        }
        this.f275357w = i16;
    }

    public void setSelectedIds(ArrayList<String> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(new LinkedHashSet(arrayList));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).isEmpty()) {
                it.remove();
            }
        }
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            if (((String) it5.next()).startsWith("liteappLocalId")) {
                it5.remove();
            }
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            String str = (String) it6.next();
            int i16 = 0;
            while (true) {
                arrayList2 = this.H;
                if (i16 >= arrayList2.size()) {
                    i16 = -1;
                    break;
                } else if (str.equals(((GalleryItem$MediaItem) arrayList2.get(i16)).f130043d)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0) {
                arrayList3.add((GalleryItem$MediaItem) arrayList2.get(i16));
            }
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setSelectedIds: " + Arrays.toString(arrayList3.toArray()), null);
        ArrayList arrayList5 = new ArrayList();
        n nVar = this.f275355u;
        if (nVar != null) {
            ArrayList arrayList6 = nVar.f275323g;
            arrayList6.clear();
            arrayList6.addAll(arrayList3);
            nVar.notifyDataSetChanged();
            arrayList5 = this.f275355u.f275323g;
        }
        n(arrayList5);
    }

    public void setShowType(int i16) {
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "setShowType:%d", Integer.valueOf(i16));
        this.C = i16;
        if (this.f275355u != null) {
            r();
            n nVar = this.f275355u;
            LinkedList linkedList = this.K;
            ArrayList arrayList = nVar.f275322f;
            arrayList.clear();
            arrayList.addAll(linkedList);
            nVar.notifyDataSetChanged();
        }
    }
}
