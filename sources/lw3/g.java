package lw3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class g extends ki3.a implements View.OnClickListener, com.tencent.mm.plugin.mmsight.segment.h {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f301194f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f301195g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f301196h;

    /* renamed from: i, reason: collision with root package name */
    public RecordConfigProvider f301197i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.sight.base.b f301198m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        this.f301194f = oh5.h.a(new e(status));
        this.f301195g = oh5.h.a(new b(status));
        this.f301196h = oh5.h.a(new a(status));
    }

    public final View A() {
        SnsMethodCalculate.markStartTimeMs("getNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        View view = (View) ((oh5.n) this.f301194f).getValue();
        SnsMethodCalculate.markEndTimeMs("getNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        return view;
    }

    public final void B() {
        SnsMethodCalculate.markStartTimeMs("showNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        z().animate().alpha(0.0f).setDuration(300L).setListener(new f(this));
        SnsMethodCalculate.markEndTimeMs("showNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    public final void C(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("syncCropVideoLength", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        if (this.f301198m != null) {
            int iB = fi5.d.b(r2.f152630a * f16);
            int iB2 = fi5.d.b(r2.f152630a * f17);
            Bundle bundle = new Bundle();
            bundle.putInt("EDIT_CROP_VIDEO_LENGTH_START_TIME_INT", iB);
            bundle.putInt("EDIT_CROP_VIDEO_LENGTH_END_TIME_INT", iB2);
            this.f289929d.l(y.f373261y0, bundle);
        }
        SnsMethodCalculate.markEndTimeMs("syncCropVideoLength", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void e(boolean z16, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onMove", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        SnsMethodCalculate.markEndTimeMs("onMove", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void k(boolean z16, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        z.p(this.f289929d, y.f373233p1, null, 2, null);
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void n(boolean z16, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onUp", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        C(f16, f17);
        z.p(this.f289929d, y.f373236q1, null, 2, null);
        SnsMethodCalculate.markEndTimeMs("onUp", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        SnsMethodCalculate.markStartTimeMs("onBackPress", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        if (A().getVisibility() == 0) {
            SnsMethodCalculate.markEndTimeMs("onBackPress", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            return false;
        }
        B();
        z.p(this.f289929d, y.f373239r1, null, 2, null);
        SnsMethodCalculate.markEndTimeMs("onBackPress", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.n7i) {
            SnsMethodCalculate.markStartTimeMs("showCropLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            View viewA = A();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewA, arrayList2.toArray(), "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "showCropLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "showCropLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markStartTimeMs("getCoverGuideView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            View view2 = (View) ((oh5.n) this.f301196h).getValue();
            SnsMethodCalculate.markEndTimeMs("getCoverGuideView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "showCropLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "showCropLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z().setVisibility(0);
            z().setAlpha(0.0f);
            z().clearAnimation();
            z().animate().alpha(1.0f).setDuration(100L).setListener(null);
            SnsMethodCalculate.markEndTimeMs("showCropLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            SnsMethodCalculate.markStartTimeMs("initThumbBarView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            if (this.f301198m != null && !z().getHasInit()) {
                EditVideoSeekBarView editVideoSeekBarViewZ = z();
                RecordConfigProvider recordConfigProvider = this.f301197i;
                if (recordConfigProvider == null) {
                    kotlin.jvm.internal.o.o("configProvider");
                    throw null;
                }
                String inputVideoPath = recordConfigProvider.A;
                kotlin.jvm.internal.o.f(inputVideoPath, "inputVideoPath");
                RecordConfigProvider recordConfigProvider2 = this.f301197i;
                if (recordConfigProvider2 == null) {
                    kotlin.jvm.internal.o.o("configProvider");
                    throw null;
                }
                int i16 = recordConfigProvider2.f146471w;
                com.tencent.mm.plugin.sight.base.b bVar = this.f301198m;
                kotlin.jvm.internal.o.d(bVar);
                int iMin = Math.min(i16, bVar.f152630a);
                if (this.f301197i == null) {
                    kotlin.jvm.internal.o.o("configProvider");
                    throw null;
                }
                editVideoSeekBarViewZ.a(inputVideoPath, iMin, (int) Math.ceil((r7.f146472x * 1.0d) / 1000), null);
                z().setThumbBarSeekListener(this);
                z().setCancelButtonClickListener(new c(this));
                z().setFinishButtonClickListener(new d(this));
            }
            SnsMethodCalculate.markEndTimeMs("initThumbBarView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            z.p(this.f289929d, y.f373232p0, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        SnsMethodCalculate.markStartTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        Object obj = this.f289929d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) obj).findViewById(R.id.n7i).setOnClickListener(this);
        this.f301197i = configProvider;
        this.f301198m = com.tencent.mm.plugin.sight.base.e.c(configProvider.A, true);
        SnsMethodCalculate.markEndTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void t(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onRecyclerChanged", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        C(f16, f17);
        SnsMethodCalculate.markEndTimeMs("onRecyclerChanged", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
    }

    public final EditVideoSeekBarView z() {
        SnsMethodCalculate.markStartTimeMs("getCropThumbView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        EditVideoSeekBarView editVideoSeekBarView = (EditVideoSeekBarView) ((oh5.n) this.f301195g).getValue();
        SnsMethodCalculate.markEndTimeMs("getCropThumbView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        return editVideoSeekBarView;
    }
}
