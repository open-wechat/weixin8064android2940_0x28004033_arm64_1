package a25;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d extends k43.k implements k43.i, l {

    /* renamed from: d, reason: collision with root package name */
    public View f814d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k43.i
    public void G1(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        di5.a aVar = this.f815e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // k43.i
    public void Q1(float f16) {
        if (this.f814d == null) {
            this.f814d = getActivity().findViewById(R.id.ght);
        }
        View view = this.f814d;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/media/chat/legacy/ChatPageAniComponent", "setBgAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/media/chat/legacy/ChatPageAniComponent", "setBgAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        System.currentTimeMillis();
    }

    @Override // k43.l, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
    }

    @Override // k43.i
    public void r3(View contentView, int i16, int i17) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
    }
}
