package c84;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import s00.x0;
import vi0.g0;
import xh0.w;

/* loaded from: classes9.dex */
public final class b implements ITXLivePlayListener {

    /* renamed from: d */
    public final /* synthetic */ d f20855d;

    public b(d dVar) {
        this.f20855d = dVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        d dVar = this.f20855d;
        if (i16 != 2012) {
            m2.j(dVar.f20865i, "onPlayEvent event=" + i16, null);
        }
        if (i16 == -2301) {
            w.s(dVar.f20863g, false, false, false, 6, null);
            a84.a aVar = dVar.f20858b;
            if (aVar != null) {
                a84.a.a(aVar, 12, null, 2, null);
                return;
            }
            return;
        }
        if (i16 == 2004) {
            if (dVar.f20862f) {
                dVar.f20862f = false;
                a84.a aVar2 = dVar.f20858b;
                if (aVar2 != null) {
                    a84.a.a(aVar2, 8, null, 2, null);
                    return;
                }
                return;
            }
            di5.l lVar = dVar.f20866j;
            if (lVar != null) {
                lVar.invoke(dVar);
            }
            a84.a aVar3 = dVar.f20858b;
            if (aVar3 != null) {
                a84.a.a(aVar3, 3, null, 2, null);
                return;
            }
            return;
        }
        if (i16 == 2103) {
            ((v4) ((x0) n0.c(x0.class))).getClass();
            if (g0.f381988a.g(i16, bundle)) {
                if (dVar.f20862f) {
                    a84.a aVar4 = dVar.f20858b;
                    if (aVar4 != null) {
                        a84.a.a(aVar4, 8, null, 2, null);
                    }
                    dVar.f20862f = false;
                }
                a84.a aVar5 = dVar.f20858b;
                if (aVar5 != null) {
                    a84.a.a(aVar5, 4, null, 2, null);
                }
                w.s(dVar.f20863g, false, false, false, 6, null);
                return;
            }
            return;
        }
        if (i16 == 2006) {
            a84.a aVar6 = dVar.f20858b;
            if (aVar6 != null) {
                a84.a.a(aVar6, 4, null, 2, null);
                return;
            }
            return;
        }
        if (i16 == 2007 && !dVar.f20862f) {
            dVar.f20862f = true;
            a84.a aVar7 = dVar.f20858b;
            if (aVar7 != null) {
                a84.a.a(aVar7, 7, null, 2, null);
            }
        }
    }
}
