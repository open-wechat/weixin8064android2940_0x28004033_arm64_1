package mg3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class i implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabAudioFragment f304898d;

    public i(BizProfileTabAudioFragment bizProfileTabAudioFragment) {
        this.f304898d = bizProfileTabAudioFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        hg3.i iVar = (hg3.i) obj;
        List list = iVar.f261476a;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (iVar.f261483h) {
            ((ArrayList) this.f304898d.f145341m).clear();
            ((ArrayList) this.f304898d.f145341m).addAll(iVar.f261476a);
            g gVar = this.f304898d.f145340i;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("mAudioAdapter");
                throw null;
            }
            gVar.notifyDataSetChanged();
        } else {
            int size = ((ArrayList) this.f304898d.f145341m).size();
            ((ArrayList) this.f304898d.f145341m).addAll(iVar.f261476a);
            g gVar2 = this.f304898d.f145340i;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("mAudioAdapter");
                throw null;
            }
            gVar2.notifyItemRangeInserted(size, iVar.f261476a.size());
        }
        BizProfileTabAudioFragment bizProfileTabAudioFragment = this.f304898d;
        bizProfileTabAudioFragment.getClass();
        bizProfileTabAudioFragment.f145339g = iVar;
        BizProfileTabAudioFragment bizProfileTabAudioFragment2 = this.f304898d;
        g gVar3 = bizProfileTabAudioFragment2.f145340i;
        if (gVar3 == null) {
            kotlin.jvm.internal.o.o("mAudioAdapter");
            throw null;
        }
        boolean zB = kotlin.jvm.internal.o.b(bizProfileTabAudioFragment2.N().f261478c, Boolean.TRUE);
        if (gVar3.f304895h == zB) {
            return;
        }
        gVar3.f304895h = zB;
        gVar3.notifyItemChanged(gVar3.f304891d.size());
    }
}
