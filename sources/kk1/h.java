package kk1;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import com.tencent.mm.plugin.brandservice.ui.profile.BizDragHeaderView;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ BizContactInfoDialogFragment f290835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        super(2);
        this.f290835d = bizContactInfoDialogFragment;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        BizContactInfoDialogFragment bizContactInfoDialogFragment = this.f290835d;
        bizContactInfoDialogFragment.f88638n = fFloatValue;
        w65.d dVar = bizContactInfoDialogFragment.f88639o;
        if (dVar != null) {
            dVar.a(fFloatValue);
        }
        k kVar = bizContactInfoDialogFragment.f88636i;
        if (kVar != null) {
            Context context = kVar.f290841d;
            float fB = (iIntValue - 0.0f) / (is4.a.b(context, 56) - 0.0f);
            float f16 = (fB - 0.5f) * 2.0f;
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            if (fB > 1.0f) {
                fB = 1.0f;
            }
            if (0.0f >= fB) {
                fB = 0.0f;
            }
            int iB = is4.a.b(context, 16);
            int iB2 = is4.a.b(context, 4);
            View view = kVar.f290839b;
            o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.profile.BizDragHeaderView");
            BizDragHeaderView bizDragHeaderView = (BizDragHeaderView) view;
            int i16 = (int) (iB2 + (fB * (iB - iB2)));
            RectF rectF = bizDragHeaderView.f88643e;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = bizDragHeaderView.f88645g;
            rectF.bottom = i16;
            bizDragHeaderView.postInvalidate();
            View view2 = kVar.f290840c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/profile/BizDragHeaderComponent", "onDragTranslation", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/ui/profile/BizDragHeaderComponent", "onDragTranslation", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return f0.f319900a;
    }
}
