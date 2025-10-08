package lw3;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;
import ui3.y;
import ui3.z;

/* loaded from: classes10.dex */
public final class p extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ String f301216d;

    /* renamed from: e */
    public final /* synthetic */ r f301217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, r rVar) {
        super(3);
        this.f301216d = str;
        this.f301217e = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin$prepareAndPlayVideo$1");
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin$prepareAndPlayVideo$1");
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(this.f301216d, true);
        if (bVarC != null) {
            int i16 = bVarC.f152630a;
            SnsMethodCalculate.markStartTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
            r rVar = this.f301217e;
            RecordConfigProvider recordConfigProvider = rVar.f301221h;
            SnsMethodCalculate.markEndTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
            if (recordConfigProvider == null) {
                kotlin.jvm.internal.o.o("configProvider");
                throw null;
            }
            if (i16 > recordConfigProvider.f146471w + 500) {
                z zVar = rVar.f289929d;
                kotlin.jvm.internal.o.e(zVar, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) zVar).findViewById(R.id.n7i).performClick();
                Bundle bundle = new Bundle();
                bundle.putInt("EDIT_CROP_VIDEO_LENGTH_START_TIME_INT", 0);
                SnsMethodCalculate.markStartTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
                RecordConfigProvider recordConfigProvider2 = rVar.f301221h;
                SnsMethodCalculate.markEndTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
                if (recordConfigProvider2 == null) {
                    kotlin.jvm.internal.o.o("configProvider");
                    throw null;
                }
                bundle.putInt("EDIT_CROP_VIDEO_LENGTH_END_TIME_INT", recordConfigProvider2.f146471w);
                zVar.l(y.f373261y0, bundle);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin$prepareAndPlayVideo$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin$prepareAndPlayVideo$1");
        return f0Var;
    }
}
