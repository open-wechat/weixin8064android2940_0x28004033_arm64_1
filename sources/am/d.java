package am;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.sns.storage.r1;
import com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase;
import cw3.q0;
import dz0.w6;
import pp2.f5;
import rg0.j1;
import wq4.kr2;

/* loaded from: classes9.dex */
public class d implements CaraNativeDiscoverViewFeatureCenterBase {
    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public String anchorOfBadgeAtLiveCell() {
        return null;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public boolean badgeAtChannelsCell() {
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderEntrance");
            if (raVarI0 != null) {
                return ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "FinderEntrance") != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public boolean badgeAtDiscover() {
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("Discovery");
            if (raVarI0 != null) {
                return ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "Discovery") != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public boolean badgeAtLiveCell() {
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            if (raVarI0 != null) {
                return ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "FinderLiveEntrance") != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public boolean badgeAtMomentsCell() {
        try {
            return !TextUtils.isEmpty((String) j1.u().d().l(68377, null));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public boolean badgeAtTopStoriesCell() {
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("Search.Entrance");
            if (raVarI0 != null) {
                return ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "Search.Entrance") != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public String titleOfBadgeAtLiveCell() {
        return null;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public int unreadAtChannelsCell() {
        kr2 kr2VarGc;
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderEntrance");
            if (raVarI0 == null || (kr2VarGc = ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "FinderEntrance")) == null) {
                return 0;
            }
            return kr2VarGc.f403373e;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public int unreadAtDiscover() {
        kr2 kr2VarGc;
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("Discovery");
            if (raVarI0 == null || (kr2VarGc = ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "Discovery")) == null) {
                return 0;
            }
            return kr2VarGc.f403373e;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public int unreadAtLiveCell() {
        kr2 kr2VarGc;
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            if (raVarI0 == null || (kr2VarGc = ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "FinderLiveEntrance")) == null) {
                return 0;
            }
            return kr2VarGc.f403373e;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public int unreadAtMomentsCell() {
        return ((r1) q0.a()).r1();
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeDiscoverViewFeatureCenterBase
    public int unreadAtTopStoriesCell() {
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("Search.Entrance");
            if (raVarI0 != null) {
                return ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "Search.Entrance") != null ? 1 : 0;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
