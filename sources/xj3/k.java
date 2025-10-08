package xj3;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import bk3.y;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import na0.z;
import oa0.s;
import oe2.y0;
import oe2.z0;
import oh5.n;
import s64.r;
import zj3.m;

/* loaded from: classes12.dex */
public final class k implements sj3.a {

    /* renamed from: o */
    public static final e f424294o = new e(null);

    /* renamed from: a */
    public final Context f424295a;

    /* renamed from: b */
    public final int f424296b;

    /* renamed from: c */
    public final WxRecyclerView f424297c;

    /* renamed from: d */
    public final oj3.c f424298d;

    /* renamed from: e */
    public final pj3.e f424299e;

    /* renamed from: f */
    public final nj3.d f424300f;

    /* renamed from: g */
    public final i0 f424301g;

    /* renamed from: h */
    public boolean f424302h;

    /* renamed from: i */
    public final String f424303i;

    /* renamed from: j */
    public final oh5.g f424304j;

    /* renamed from: k */
    public final i f424305k;

    /* renamed from: l */
    public bk3.g f424306l;

    /* renamed from: m */
    public s0 f424307m;

    /* renamed from: n */
    public boolean f424308n;

    public k(Context context, int i16, WxRecyclerView wxRecyclerView, oj3.c cVar, pj3.e eVar, nj3.d dVar, i0 scene, boolean z16) {
        o.g(scene, "scene");
        this.f424295a = context;
        this.f424296b = i16;
        this.f424297c = wxRecyclerView;
        this.f424298d = cVar;
        this.f424299e = eVar;
        this.f424300f = dVar;
        this.f424301g = scene;
        this.f424302h = z16;
        this.f424303i = "MusicPickerFeedHelper#" + i16;
        this.f424304j = oh5.h.a(new g(this));
        i iVar = new i(this);
        this.f424305k = iVar;
        new f().b(wxRecyclerView);
        if (wxRecyclerView != null) {
            wxRecyclerView.O(iVar);
        }
        if (eVar != null) {
            eVar.d(i16, new d(this));
        }
    }

    public final void a(boolean z16) {
        AudioCacheInfo audioCacheInfo;
        FinderObject finderObject;
        AudioCacheInfo audioCacheInfo2;
        FinderObject finderObject2;
        bk3.g gVar;
        AudioCacheInfo audioCacheInfo3;
        FinderObject finderObject3;
        int iAbs;
        WxRecyclerView wxRecyclerView = this.f424297c;
        if (!z16) {
            if (!(wxRecyclerView == null ? false : wxRecyclerView.getGlobalVisibleRect(new Rect()))) {
                return;
            }
        }
        if (this.f424302h) {
            RecyclerView.LayoutManager layoutManager = wxRecyclerView != null ? wxRecyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            int height = (wxRecyclerView != null ? wxRecyclerView.getHeight() : 0) / 2;
            int i16 = -1;
            if (iW <= iY) {
                int i17 = Integer.MAX_VALUE;
                int i18 = iW;
                while (true) {
                    h3 h3VarO0 = wxRecyclerView != null ? wxRecyclerView.o0(i18) : null;
                    s0 s0Var = h3VarO0 instanceof s0 ? (s0) h3VarO0 : null;
                    if (s0Var != null && (iAbs = Math.abs((s0Var.itemView.getTop() + (s0Var.itemView.getHeight() / 2)) - height)) < i17) {
                        i16 = i18;
                        i17 = iAbs;
                    }
                    if (i18 == iY) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            m2.j(this.f424303i, "[autoPlayVisibleVideo] firstVisiblePos:" + iW + " lastVisiblePos:" + iY + " closestItemPos:" + i16, null);
            if (i16 >= 0) {
                h3 h3VarO02 = wxRecyclerView != null ? wxRecyclerView.o0(i16) : null;
                s0 s0Var2 = h3VarO02 instanceof s0 ? (s0) h3VarO02 : null;
                if (s0Var2 != null) {
                    s0 s0Var3 = this.f424307m;
                    long id6 = (s0Var3 == null || (gVar = (bk3.g) s0Var3.f20435i) == null || (audioCacheInfo3 = gVar.f16837d) == null || (finderObject3 = audioCacheInfo3.f146513y) == null) ? 0L : finderObject3.getId();
                    bk3.g gVar2 = (bk3.g) s0Var2.f20435i;
                    Long lValueOf = (gVar2 == null || (audioCacheInfo2 = gVar2.f16837d) == null || (finderObject2 = audioCacheInfo2.f146513y) == null) ? null : Long.valueOf(finderObject2.getId());
                    if (lValueOf == null || id6 != lValueOf.longValue()) {
                        f("autoPlayVisibleVideo");
                    }
                    this.f424307m = s0Var2;
                    pj3.e eVar = this.f424299e;
                    if (eVar != null) {
                        eVar.a();
                    }
                    m mVar = (m) ((n) this.f424304j).getValue();
                    mVar.getClass();
                    bk3.g gVar3 = (bk3.g) s0Var2.f20435i;
                    if (gVar3 != null && (audioCacheInfo = gVar3.f16837d) != null && (finderObject = audioCacheInfo.f146513y) != null) {
                        long id7 = finderObject.getId();
                        c cVar = (c) ((n) mVar.f445314e).getValue();
                        if (cVar != null) {
                            cVar.b(id7);
                        }
                        q2 q2Var = mVar.f445313d;
                        if (q2Var != null) {
                            o2.a(q2Var, null, 1, null);
                        }
                        mVar.f445313d = l.d(mVar.f445312c, null, null, new zj3.l(s0Var2, id7, mVar, finderObject, audioCacheInfo, null), 3, null);
                    }
                    this.f424308n = true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0522  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(bk3.g r34, int r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xj3.k.b(bk3.g, int):void");
    }

    public final void c() {
        List list;
        f("onDeactivate");
        Collection<dm.l> collectionValues = zj3.f.f445288d.values();
        o.f(collectionValues, "<get-values>(...)");
        for (dm.l lVar : collectionValues) {
            zj3.f fVar = zj3.f.f445285a;
            y00.s0 s0Var = (y00.s0) ((n) zj3.f.f445287c).getValue();
            String field_mediaId = lVar.field_mediaId;
            o.f(field_mediaId, "field_mediaId");
            z0 z0Var = (z0) s0Var;
            z0Var.getClass();
            dm.l lVar2 = (dm.l) z0Var.f319168b.remove(field_mediaId);
            if (lVar2 != null) {
                r rVarGa = ((z) ((s) n0.c(s.class))).ga();
                String field_mediaId2 = lVar2.field_mediaId;
                o.f(field_mediaId2, "field_mediaId");
                rVarGa.i(field_mediaId2, new y0(z0Var, lVar2));
                m2.j(z0Var.f319167a, "stopDownloadFinderVideo " + lVar2, null);
            }
        }
        WxRecyclerView wxRecyclerView = this.f424297c;
        if (wxRecyclerView != null && (list = wxRecyclerView.H) != null) {
            ((ArrayList) list).remove(this.f424305k);
        }
        this.f424307m = null;
    }

    public void d(boolean z16, vj3.a musicData) {
        c75.c cVar;
        String strA;
        AudioCacheInfo audioCacheInfo;
        ArrayList arrayList;
        Object next;
        AudioCacheInfo audioCacheInfo2;
        FinderObject finderObject;
        o.g(musicData, "musicData");
        long j16 = musicData.f383480a;
        oj3.c cVar2 = this.f424298d;
        if (cVar2 == null || (arrayList = cVar2.H) == null) {
            cVar = null;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                c75.c cVar3 = (c75.c) next;
                bk3.g gVar = cVar3 instanceof bk3.g ? (bk3.g) cVar3 : null;
                boolean z17 = false;
                if (gVar != null && (audioCacheInfo2 = gVar.f16837d) != null && (finderObject = audioCacheInfo2.f146513y) != null && finderObject.getId() == j16) {
                    z17 = true;
                }
                if (z17) {
                    break;
                }
            }
            cVar = (c75.c) next;
        }
        bk3.g gVar2 = cVar instanceof bk3.g ? (bk3.g) cVar : null;
        if (gVar2 == null) {
            return;
        }
        bk3.g gVar3 = this.f424306l;
        if (gVar3 == null || (audioCacheInfo = gVar3.f16837d) == null || (strA = audioCacheInfo.a()) == null) {
            strA = "";
        }
        String strA2 = gVar2.f16837d.a();
        m2.j(this.f424303i, "[onFinishDownload] musicKey:" + strA2 + " curSelectMusicKey:" + strA + " feedId:" + v.t(j16) + " musicUrl:" + musicData.f383481b + " duration:" + musicData.f383482c, null);
        if (o.b(strA, strA2)) {
            v.V(new j(z16, this, gVar2, musicData));
        }
    }

    public final void e(String musicKey) {
        AudioCacheInfo audioCacheInfo;
        String strA;
        o.g(musicKey, "musicKey");
        bk3.g gVar = this.f424306l;
        if (gVar == null || (audioCacheInfo = gVar.f16837d) == null || (strA = audioCacheInfo.a()) == null) {
            return;
        }
        m2.j(this.f424303i, "[onUnSelectMusic] musicKey:" + musicKey + " curMusicKey:" + strA, null);
        if (o.b(musicKey, strA)) {
            g(this.f424306l, y.f16862d);
            this.f424306l = null;
        }
    }

    public final void f(String source) {
        o.g(source, "source");
        m2.j(this.f424303i, "[stopCurrentVideo] source:".concat(source), null);
        ((m) ((n) this.f424304j).getValue()).c(this.f424307m);
        this.f424308n = false;
    }

    public final void g(bk3.g gVar, y useStatus) {
        String strA;
        AudioCacheInfo audioCacheInfo;
        if (gVar == null || (audioCacheInfo = gVar.f16837d) == null || (strA = audioCacheInfo.a()) == null) {
            strA = "";
        }
        oj3.c cVar = this.f424298d;
        if (cVar != null) {
            o.g(useStatus, "useStatus");
            int iF0 = cVar.F0(strA);
            cVar.I0();
            useStatus.toString();
            if (iF0 >= 0) {
                Object obj = cVar.H.get(iF0);
                bk3.g gVar2 = obj instanceof bk3.g ? (bk3.g) obj : null;
                if (gVar2 != null) {
                    gVar2.f16841h = useStatus;
                }
                cVar.notifyItemChanged(iF0, new oh5.l(bk3.e.f16832d, useStatus));
            }
        }
    }
}
