package s65;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f352576e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(RefreshLoadMoreLayout refreshLoadMoreLayout, q3 q3Var) {
        super(0);
        this.f352575d = refreshLoadMoreLayout;
        this.f352576e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int parentTranslation;
        int[] iArr = new int[2];
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352575d;
        View view = refreshLoadMoreLayout.f200111x;
        if (view != null) {
            view.getLocationInWindow(iArr);
            int i16 = iArr[1];
            Rect rect = new Rect();
            parentTranslation = refreshLoadMoreLayout.getGlobalVisibleRect(rect) ? (rect.bottom + refreshLoadMoreLayout.getParentTranslation()) - i16 : (int) (refreshLoadMoreLayout.getTranslationY() - (-refreshLoadMoreLayout.A));
        } else {
            parentTranslation = 0;
        }
        float translationY = refreshLoadMoreLayout.getTranslationY() + parentTranslation;
        this.f352576e.f352596i = parentTranslation > 0;
        if (refreshLoadMoreLayout.getDEBUG()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "onPreFinishLoadMoreSmooth " + refreshLoadMoreLayout.getTranslationY() + " rectHeight:" + parentTranslation + " targetY:" + translationY, null);
        }
        int i17 = refreshLoadMoreLayout.A;
        if (translationY >= (-i17)) {
            translationY = -i17;
        }
        refreshLoadMoreLayout.setTranslationY(translationY);
        refreshLoadMoreLayout.getRecyclerView().scrollBy(0, parentTranslation);
        View view2 = refreshLoadMoreLayout.f200111x;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onPreFinishLoadMoreSmooth$1$innerFunc$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/view/RefreshLoadMoreLayout$onPreFinishLoadMoreSmooth$1$innerFunc$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
