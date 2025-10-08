package cc2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f22631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(View view, boolean z16) {
        super(0);
        this.f22631d = view;
        this.f22632e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f22631d.findViewById(R.id.f41924hx3);
        if (viewFindViewById != null) {
            int i16 = this.f22632e ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantRewardOption$addItem$1$2$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantRewardOption$addItem$1$2$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
