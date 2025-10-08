package fl3;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;
import java.util.List;

/* loaded from: classes.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        super(1);
        this.f231429d = repairerMvvmListDemoUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) ((List) ((oh5.n) this.f231429d.f).getValue()).get(((Number) obj).intValue())).intValue();
        return new g(iIntValue, FFmpegMetadataRetriever.METADATA_KEY_TITLE + iIntValue);
    }
}
