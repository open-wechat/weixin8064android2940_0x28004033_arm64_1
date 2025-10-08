package u04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f368876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f368877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(oh5.l lVar, z0 z0Var, Continuation continuation) {
        super(2, continuation);
        this.f368876d = lVar;
        this.f368877e = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        w0 w0Var = new w0(this.f368876d, this.f368877e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        return w0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList<String> stringArrayList = ((Bundle) this.f368876d.f319908e).getStringArrayList("key_work_err_media_ids");
        StringBuilder sb6 = new StringBuilder("errMediaIds size: ");
        sb6.append(stringArrayList != null ? new Integer(stringArrayList.size()) : null);
        String string = sb6.toString();
        z0 z0Var = this.f368877e;
        z0Var.f(string);
        if (!(stringArrayList == null || stringArrayList.isEmpty())) {
            for (String str : stringArrayList) {
                kotlin.jvm.internal.o.d(str);
                SnsMethodCalculate.markStartTimeMs("access$changeErrorLivePhotoItemToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                z0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("changeErrorLivePhotoItemToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                z0Var.f("changeErrorLivePhotoItemToImage >> mediaKey: ".concat(str));
                List listE = z0Var.f368903n.e();
                int size = listE.size();
                for (int i16 = 0; i16 < size; i16++) {
                    SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = (SnsPublishBaseMultiPicItem) listE.get(i16);
                    if (snsPublishBaseMultiPicItem.d() == 6) {
                        SnsPublishLivePhotoItem snsPublishLivePhotoItem = (SnsPublishLivePhotoItem) snsPublishBaseMultiPicItem;
                        if (kotlin.jvm.internal.o.b(snsPublishLivePhotoItem.g(), str)) {
                            z0Var.f("find it the index is = " + i16);
                            SnsMethodCalculate.markStartTimeMs("setTierDownToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                            snsPublishLivePhotoItem.f161354r = 1;
                            SnsMethodCalculate.markEndTimeMs("setTierDownToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("changeErrorLivePhotoItemToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                SnsMethodCalculate.markEndTimeMs("access$changeErrorLivePhotoItemToImage", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1$1$1");
        return f0Var;
    }
}
