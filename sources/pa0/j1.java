package pa0;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.pigeon.ting.TingStarItemChangeChannel;
import gf5.fz;
import gf5.za0;

/* loaded from: classes9.dex */
public final class j1 implements b93.d {
    @Override // b93.d
    public void a(int i16, MultiTaskInfo multiTaskInfo) {
        Integer numValueOf = multiTaskInfo != null ? Integer.valueOf(multiTaskInfo.field_type) : null;
        byte[] bArr = multiTaskInfo != null ? multiTaskInfo.field_data : null;
        if (bArr != null) {
            if (!(bArr.length == 0)) {
                if ((numValueOf != null && numValueOf.intValue() == 23) || (numValueOf != null && numValueOf.intValue() == 24)) {
                    try {
                        za0 za0Var = new za0();
                        za0Var.parseFrom(bArr);
                        fz fzVar = za0Var.f246617e[1] ? za0Var.f246616d : new fz();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", "onMultiTaskInfoChanged " + fzVar.getListenId() + ", " + fzVar.getTitle(), null);
                        TingStarItemChangeChannel tingStarItemChangeChannel = f74.v2.f227047s;
                        if (tingStarItemChangeChannel != null) {
                            String listenId = fzVar.getListenId();
                            kotlin.jvm.internal.o.f(listenId, "getListenId(...)");
                            tingStarItemChangeChannel.onRemoveFromStar(listenId, i1.f325977d);
                        }
                    } catch (Exception e16) {
                        e16.toString();
                    }
                }
            }
        }
    }
}
