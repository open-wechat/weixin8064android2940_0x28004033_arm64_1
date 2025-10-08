package ft2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import j03.p$$a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class d implements y10.i0 {

    /* renamed from: a, reason: collision with root package name */
    public y10.g0 f233373a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f233375c;

    /* renamed from: d, reason: collision with root package name */
    public y10.h0 f233376d;

    /* renamed from: f, reason: collision with root package name */
    public ht2.b f233378f;

    /* renamed from: g, reason: collision with root package name */
    public gt2.s f233379g;

    /* renamed from: h, reason: collision with root package name */
    public gt2.n f233380h;

    /* renamed from: b, reason: collision with root package name */
    public int f233374b = -1;

    /* renamed from: e, reason: collision with root package name */
    public final List f233377e = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final b f233381i = new b(this);

    /* renamed from: j, reason: collision with root package name */
    public final a f233382j = new a(this);

    /* renamed from: k, reason: collision with root package name */
    public final c f233383k = new c(this);

    public final ht2.b a(List list, String str, String str2) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ht2.b bVar = (ht2.b) next;
            if (kotlin.jvm.internal.o.b(bVar.f264803a, str) && (kotlin.jvm.internal.o.b(str2, "") || kotlin.jvm.internal.o.b(str2, bVar.f264805c))) {
                break;
            }
        }
        ht2.b bVar2 = (ht2.b) next;
        return bVar2 == null ? (ht2.b) list.get(0) : bVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r24, java.lang.Boolean r25) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft2.d.b(int, java.lang.Boolean):void");
    }

    public void c(String folderName, Boolean bool, String targetBucketId) {
        GalleryItem$AlbumItem galleryItem$AlbumItem;
        boolean zBooleanValue = bool.booleanValue();
        kotlin.jvm.internal.o.g(folderName, "folderName");
        kotlin.jvm.internal.o.g(targetBucketId, "targetBucketId");
        ht2.b bVarA = a(this.f233377e, folderName, targetBucketId);
        if (zBooleanValue) {
            this.f233378f = bVarA;
        }
        ht2.b bVar = this.f233378f;
        if (bVar == null) {
            galleryItem$AlbumItem = null;
        } else if (bVar instanceof ht2.c) {
            galleryItem$AlbumItem = ((ht2.c) bVar).f264809g;
        } else {
            List list = bVar.f264804b;
            GalleryItem$AlbumItem galleryItem$AlbumItem2 = new GalleryItem$AlbumItem(bVar.f264803a, list.size());
            galleryItem$AlbumItem2.o(bVar.f264805c);
            galleryItem$AlbumItem2.f130033i = (GalleryItem$MediaItem) ph5.n0.Y(list, 0);
            galleryItem$AlbumItem2.f130034m = bVar.f264806d;
            galleryItem$AlbumItem2.f130035n = bVar.f264807e == 2;
            galleryItem$AlbumItem = galleryItem$AlbumItem2;
        }
        y10.h0 h0Var = this.f233376d;
        if (h0Var != null) {
            List list2 = bVarA.f264804b;
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            j03.p pVar = ((p$$a) h0Var).f275361a;
            if (!pVar.f275346i) {
                boolean zI = pVar.i();
                pVar.f275346i = zI;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppAlbumViewImpl", "doNotifyMediaItemsChangedJob: checkMediaStorage=%s", Boolean.valueOf(zI));
                if (pVar.f275346i) {
                    pVar.j();
                }
            }
            pVar.E = galleryItem$AlbumItem;
            j03.a0 a0Var = new j03.a0(null);
            a0Var.f275289d = new WeakReference(pVar.f275355u);
            a0Var.f275290e = new WeakReference(pVar.f275353s);
            pVar.f275340J = new LinkedList(list2);
            pVar.r();
            a0Var.f275292g = pVar.K;
            a0Var.f275291f = new WeakReference(pVar);
            a0Var.f275294i = pVar.I;
            pVar.I = false;
            a0Var.f275293h = boolValueOf.booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppAlbumViewImpl", "doNotifyMediaItemsChangedJob %s %s", pVar.E.f130028d, Integer.valueOf(list2.size()));
            a0Var.run();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumMediaQueryServiceImpl", "switchFolderByName: " + bVarA.f264803a + ", targetBucketId=" + targetBucketId + ", media size=" + bVarA.f264804b.size(), null);
    }
}
