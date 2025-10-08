package rt2;

import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes10.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f349486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f349487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f349488f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f349489g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Set f349490h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f349491i;

    public n(o oVar, Set set, boolean z16, boolean z17, Set set2, kotlin.jvm.internal.c0 c0Var) {
        this.f349486d = oVar;
        this.f349487e = set;
        this.f349488f = z16;
        this.f349489g = z17;
        this.f349490h = set2;
        this.f349491i = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageFolderMgrView imageFolderMgrView;
        o oVar = this.f349486d;
        di5.a aVar = oVar.f349496g;
        qt2.a aVar2 = aVar != null ? (qt2.a) aVar.invoke() : null;
        String str = oVar.f349495f;
        if (aVar2 == null) {
            m2.j(str, "removeDeleted: ui failed", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = aVar2.f339701g;
        boolean zRemoveAll = arrayList.removeAll(this.f349487e);
        boolean z16 = this.f349489g;
        boolean z17 = this.f349488f;
        if (z17) {
            z0.v1(oVar, ((ht2.b) ((ArrayList) oVar.f349500n).get(0)).f264803a, true, null, 4, null);
        } else if (z16) {
            ArrayList arrayList2 = aVar2.f339700f;
            Set set = this.f349490h;
            m2.j("MicroMsg.AlbumAdapter", "removeMediaItems: removeSelect=%s, removeMedia=%s, delete count=%s, MediaItems size=%s, SelectItems size=%s", Boolean.FALSE, Boolean.valueOf(arrayList2.removeAll(set)), Integer.valueOf(set.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()));
            aVar2.notifyDataSetChanged();
        }
        di5.a aVar3 = oVar.f349498i;
        if (aVar3 != null && (imageFolderMgrView = (ImageFolderMgrView) aVar3.invoke()) != null) {
            imageFolderMgrView.b(oVar.f349500n, oVar.f349502p);
        }
        m2.j(str, "removeDeleted: ui " + z17 + ", " + z16 + ", " + this.f349491i.f292771d + ", " + zRemoveAll + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
    }
}
