package com.tencent.mm.plugin.clean.logic;

import c70.c;
import c70.d;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$BindingUI;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Batch;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import com.tencent.mm.sdk.platformtools.m2;
import io1.d0;
import io1.e0;
import io1.l0;
import java.util.List;
import kotlin.Metadata;
import ph5.n0;
import rd5.t0;

@AdpfAnno$Callbacks$BindingUI(activities = {CleanCacheProgressUI.class})
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u00c1\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017\u00a8\u0006\u000b"}, d2 = {"com/tencent/mm/plugin/clean/logic/CompressOriginalMediaService$CompressOriginalMediaAdpfCallback", "Lc70/d;", "Lc70/c;", "Loh5/f0;", "onSuspend", "onResume", "", "", "runThreadWithLowEnergy", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@AdpfAnno$SchedulePolicy$Batch
@AdpfAnno$Callbacks$RunThreadsWithLowEnergy
/* loaded from: classes10.dex */
public final class CompressOriginalMediaService$CompressOriginalMediaAdpfCallback extends d implements c {
    public static final int $stable = 0;
    public static final CompressOriginalMediaService$CompressOriginalMediaAdpfCallback INSTANCE = new CompressOriginalMediaService$CompressOriginalMediaAdpfCallback();

    private CompressOriginalMediaService$CompressOriginalMediaAdpfCallback() {
        super("CompressOriginalMedia");
    }

    @Override // c70.d
    public void onResume() {
        m2.j("MicroMsg.CompressOriginalMediaService", "onResume", null);
        ((t0) t0.f344539d).h(d0.f271505d, "MicroMsg.CompressOriginalMediaService");
    }

    @Override // c70.d
    public void onSuspend() {
        m2.j("MicroMsg.CompressOriginalMediaService", "onSuspend", null);
        ((t0) t0.f344539d).h(e0.f271511d, "MicroMsg.CompressOriginalMediaService");
    }

    @Override // c70.c
    public List<Integer> runThreadWithLowEnergy() {
        List<Integer> listQ0;
        l0 l0Var = l0.f271564a;
        synchronized (l0Var.i()) {
            listQ0 = n0.Q0(l0Var.i());
        }
        return listQ0;
    }
}
