package h25;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import hs.b0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class t extends g53.b {

    /* renamed from: f, reason: collision with root package name */
    public final Map f258604f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f258605g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f258604f = new LinkedHashMap();
        this.f258605g = oh5.h.a(q.f258592d);
    }

    @Override // g53.b
    public void K3() {
        for (String str : (HashSet) ((oh5.n) this.f258605g).getValue()) {
            ((gs.m) ((b0) n0.c(b0.class))).Ca(str);
            m2.j("MediaGallery.RecordVideoStateManager", "cancel download, id: ".concat(str), null);
        }
    }

    @Override // g53.b, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // g53.b, d53.b
    public void u3(l43.k mediaInfo, d53.f listener) {
        d53.c cVarA;
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(listener, "listener");
        super.u3(mediaInfo, listener);
        e25.c cVar = mediaInfo instanceof e25.c ? (e25.c) mediaInfo : null;
        if (cVar == null || (cVarA = mediaInfo.a()) == null) {
            return;
        }
        mediaInfo.getId();
        is.h hVarI = cVar.i();
        if (hVarI == null) {
            m2.e("MediaGallery.RecordVideoStateManager", "updateState failed, downloadParam null. mediaId: " + mediaInfo.getId(), null);
            return;
        }
        String id6 = mediaInfo.getId();
        s sVar = new s(mediaInfo, this, cVarA);
        this.f258604f.put(id6, sVar);
        hVarI.f272267h = new WeakReference(sVar);
        String str = hVarI.f272263d;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            m2.j("MediaGallery.RecordVideoStateManager", "video already exists. mediaId: " + mediaInfo.getId() + " path: " + str, null);
            g53.b.M3(this, mediaInfo, d53.d.f208204e, cVarA, null, 4, null);
            return;
        }
        g53.b.M3(this, mediaInfo, d53.d.f208203d, cVarA, null, 4, null);
        String id7 = cVar.getId();
        String str3 = hVarI.f272260a;
        m2.j("MediaGallery.RecordVideoStateManager", "tryStartDownload video mediaId: " + cVar.getId() + " videoKey:" + str3 + " path: " + str, null);
        if (((HashSet) ((oh5.n) this.f258605g).getValue()).add(str3) && (!wk5.n0.K(str))) {
            us4.i.d(this.f236155e, null, new r(hVarI, id7, str, this, str3, cVar, cVarA, null), 1, null);
            return;
        }
        m2.j("MediaGallery.RecordVideoStateManager", "already downloading, mediaId: " + id7, null);
    }
}
