package dz0;

import com.tencent.mm.live.core.view.LivePreviewView;
import qb2.mb;
import qb2.nc;

/* loaded from: classes3.dex */
public interface ra extends bv4.m {
    static void A4(ra raVar, LivePreviewView livePreviewView, vh0.i liveRoomModel, di5.l action, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterRoom");
        }
        if ((i16 & 1) != 0) {
            livePreviewView = null;
        }
        ((f12.d1) raVar).getClass();
        kotlin.jvm.internal.o.g(liveRoomModel, "liveRoomModel");
        kotlin.jvm.internal.o.g(action, "action");
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "trtc enterRoom liveCore: " + nc.f334685c, null);
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var instanceof ni0.s) {
            if (v0Var != null) {
                sh0.h.j(v0Var, liveRoomModel, false, false, 6, null);
            }
            md2.k4.f304092a.c3(nc.f334685c);
            ei0.v0 v0Var2 = nc.f334685c;
            ni0.s sVar = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
            if (sVar != null) {
                mb mbVar = new mb(action);
                if (livePreviewView != null) {
                    sVar.f221505u = livePreviewView;
                }
                sVar.C(mbVar);
            }
        }
    }

    static void Eg(ra raVar, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshMic");
        }
        if ((i16 & 1) != 0) {
            j16 = 0;
        }
        ((f12.d1) raVar).getClass();
        nc.f334681a.O(j16);
    }
}
