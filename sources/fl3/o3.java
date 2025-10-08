package fl3;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.mvvmlist.SingleItemConvertFactory;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        super(0);
        this.f231448d = repairerMvvmListDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerMvvmListDemoUI repairerMvvmListDemoUI = this.f231448d;
        List list = (List) ((oh5.n) repairerMvvmListDemoUI.f).getValue();
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(new g(iIntValue, FFmpegMetadataRetriever.METADATA_KEY_TITLE + iIntValue));
        }
        return new pb3.t0(new qb3.h(arrayList), repairerMvvmListDemoUI, new SingleItemConvertFactory(h.class), false);
    }
}
