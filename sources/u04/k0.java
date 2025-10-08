package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsPublishBaseMultiPicItem f368837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem) {
        super(0);
        this.f368837d = snsPublishBaseMultiPicItem;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc$removePublishItem$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc$removePublishItem$1");
        SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = this.f368837d;
        if (snsPublishBaseMultiPicItem.d() == 1) {
            y04.a aVar = y04.a.f428624a;
            String strB = snsPublishBaseMultiPicItem.b();
            kotlin.jvm.internal.o.d(strB);
            SnsMethodCalculate.markStartTimeMs("safeDeleteFile", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
            m2.j("MicroMsg.MultiPicFileHelper", "safeDeleteFile >> ".concat(strB), null);
            if (wk5.n0.y(strB, "draft", false) && !wk5.n0.y(strB, "DCIM", true)) {
                m2.j("MicroMsg.MultiPicFileHelper", "delete file ret >> " + w6.h(strB), null);
            }
            SnsMethodCalculate.markEndTimeMs("safeDeleteFile", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        } else if (snsPublishBaseMultiPicItem.d() == 6) {
            y04.a.f428624a.a((SnsPublishLivePhotoItem) snsPublishBaseMultiPicItem);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc$removePublishItem$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc$removePublishItem$1");
        return f0Var;
    }
}
