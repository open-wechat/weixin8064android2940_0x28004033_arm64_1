package h25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import hs.b0;
import java.util.HashSet;
import java.util.LinkedHashMap;
import wk5.n0;

/* loaded from: classes3.dex */
public final class k extends r43.b {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f258588g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f258588g = oh5.h.a(i.f258579d);
    }

    @Override // r43.b, q43.e
    public void G2(l43.k mediaInfo, q43.k listener) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(listener, "listener");
        super.G2(mediaInfo, listener);
        e25.c cVar = mediaInfo instanceof e25.c ? (e25.c) mediaInfo : null;
        m2.j("MediaGallery.RecordImageStateManager", "updateState mediaId: " + mediaInfo.getId(), null);
        if (cVar == null) {
            m2.j("MediaGallery.RecordImageStateManager", "unknown param: " + mediaInfo.getId(), null);
            return;
        }
        e25.c cVar2 = (e25.c) mediaInfo;
        q43.f fVarE = cVar2.e();
        if (fVarE == null) {
            m2.j("MediaGallery.RecordImageStateManager", "updateStateInternal failed, param null", null);
            return;
        }
        q43.f fVarA = fVarE.a(q43.l.f333084f);
        z7 z7VarA = z7.a(fVarA.c());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            m2.j("MediaGallery.RecordImageStateManager", "image already exists. mediaId: " + cVar2.getId() + " path: " + fVarA.c(), null);
            L3(cVar2, q43.j.f333073e, fVarA);
            return;
        }
        L3(cVar2, q43.j.f333072d, fVarA);
        String id6 = cVar2.getId();
        is.h hVarG = cVar2.g();
        if (hVarG == null) {
            m2.e("MediaGallery.RecordImageStateManager", "download failed, no download param. mediaId: " + id6, null);
            return;
        }
        String str2 = hVarG.f272260a;
        StringBuilder sb6 = new StringBuilder("tryStartDownload image mediaId: ");
        sb6.append(cVar2.getId());
        sb6.append(" imageKey:");
        sb6.append(str2);
        sb6.append(" path: ");
        String str3 = hVarG.f272263d;
        sb6.append(str3);
        m2.j("MediaGallery.RecordImageStateManager", sb6.toString(), null);
        if (((HashSet) ((oh5.n) this.f258588g).getValue()).add(str2) && (!n0.K(str3))) {
            us4.i.d(this.f341961f, null, new j(hVarG, id6, str3, this, str2, cVar2, fVarE, null), 1, null);
            return;
        }
        m2.j("MediaGallery.RecordImageStateManager", "image already downloading, mediaId: " + id6, null);
    }

    @Override // r43.b
    public void K3() {
        for (String str : (HashSet) ((oh5.n) this.f258588g).getValue()) {
            ((gs.m) ((b0) bv4.n0.c(b0.class))).Ca(str);
            m2.j("MediaGallery.RecordImageStateManager", "cancel download, id: ".concat(str), null);
        }
    }

    @Override // q43.e
    public void g2(l43.k mediaInfo, String path, q43.k listener) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(listener, "listener");
        e25.c cVar = mediaInfo instanceof e25.c ? (e25.c) mediaInfo : null;
        if (cVar == null) {
            return;
        }
        String mediaId = mediaInfo.getId();
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        q43.l lVar = q43.l.f333085g;
        linkedHashMap.put(lVar, path);
        q43.f fVarA = new q43.f(linkedHashMap, mediaId, null, null, null, null, 60, null).a(lVar);
        z7 z7VarA = z7.a(fVarA.c());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            L3(cVar, q43.j.f333075g, fVarA);
        } else {
            L3(cVar, q43.j.f333074f, fVarA);
        }
    }
}
