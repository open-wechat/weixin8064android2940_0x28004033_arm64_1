package rt2;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;

/* loaded from: classes3.dex */
public final class l1 extends d {

    /* renamed from: d, reason: collision with root package name */
    public final TouchMediaPreviewLayout f349480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349480d = new TouchMediaPreviewLayout(activity);
    }

    public static final void I3(l1 l1Var, View view) {
        l1Var.getClass();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                KeyEvent.Callback childAt = viewGroup.getChildAt(i16);
                if (childAt instanceof zy0.c) {
                    m2.j("MicroMsg.ImagePreviewMediaScaleUIC", "scaleTouchView >> " + i16 + " is MMLivePhotoPlayerBasicView", null);
                    zy0.b bVar = (zy0.b) ((zy0.c) childAt);
                    View scaleParent = bVar.getScaleParent();
                    View scaleParent2 = bVar.getScaleParent();
                    if (scaleParent2 != null && scaleParent != null) {
                        Rect rect = new Rect();
                        scaleParent2.getGlobalVisibleRect(rect);
                        int i17 = rect.bottom - rect.top;
                        TouchMediaPreviewLayout touchMediaPreviewLayout = l1Var.f349480d;
                        if (i17 > 0) {
                            touchMediaPreviewLayout.setRealViewHeight(i17);
                            touchMediaPreviewLayout.setViewRect(rect);
                        }
                        touchMediaPreviewLayout.b(scaleParent);
                    }
                }
            }
        }
    }
}
