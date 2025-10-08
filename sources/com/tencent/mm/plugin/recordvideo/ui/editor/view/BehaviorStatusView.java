package com.tencent.mm.plugin.recordvideo.ui.editor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import je0.c;
import jk3.b;
import jk3.d;
import jk3.e;
import jk3.f;
import jk3.h;
import jk3.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\b\u001a\u00020\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView;", "Landroid/widget/FrameLayout;", "", "Lcom/tencent/mm/ui/widget/loading/MMProgressLoading;", "g", "Loh5/g;", "getMmProgressLoading", "()Lcom/tencent/mm/ui/widget/loading/MMProgressLoading;", "mmProgressLoading", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "h", "getResultImageView", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "resultImageView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BehaviorStatusView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public String f147125d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f147126e;

    /* renamed from: f, reason: collision with root package name */
    public final d f147127f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g mmProgressLoading;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g resultImageView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BehaviorStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final MMProgressLoading getMmProgressLoading() {
        return (MMProgressLoading) ((n) this.mmProgressLoading).getValue();
    }

    private final WeImageView getResultImageView() {
        return (WeImageView) ((n) this.resultImageView).getValue();
    }

    public void a(i newMode) {
        o.g(newMode, "newMode");
        String name = newMode.getClass().getName();
        boolean zB = o.b(this.f147125d, name);
        Map map = this.f147126e;
        if (!zB) {
            View view = (View) ((LinkedHashMap) map).get(this.f147125d);
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f147125d = name;
        }
        boolean z16 = newMode instanceof jk3.g;
        d dVar = this.f147127f;
        if (z16) {
            float f16 = ((jk3.g) newMode).f280645a;
            if (f16 <= 0.0d) {
                return;
            }
            if (!map.containsKey(name) && getMmProgressLoading().getParent() == null) {
                MMProgressLoading mmProgressLoading = getMmProgressLoading();
                int i16 = dVar.f280641c;
                map.put(name, mmProgressLoading);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i16);
                layoutParams.gravity = 17;
                addView(mmProgressLoading, layoutParams);
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            View view2 = (View) linkedHashMap.get(name);
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Object obj = linkedHashMap.get(this.f147125d);
            MMProgressLoading mMProgressLoading = obj instanceof MMProgressLoading ? (MMProgressLoading) obj : null;
            if (mMProgressLoading != null) {
                mMProgressLoading.setVisibility(0);
                mMProgressLoading.setProgress((int) (f16 * 100));
                return;
            }
            return;
        }
        if (!(newMode instanceof h)) {
            boolean z17 = newMode instanceof e;
            return;
        }
        if (!map.containsKey(name) && getResultImageView().getParent() == null) {
            WeImageView resultImageView = getResultImageView();
            int i17 = dVar.f280640b;
            map.put(name, resultImageView);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i17, i17);
            layoutParams2.gravity = 17;
            addView(resultImageView, layoutParams2);
        }
        View view3 = (View) ((LinkedHashMap) map).get(name);
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusView", "onModeUpdate", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/BehaviorStatusViewMode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("vibrator");
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BehaviorStatusView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f147125d = f.class.getName();
        this.f147126e = new LinkedHashMap();
        d dVar = new d(0, 0, 0, 0, 0, 31, null);
        this.f147127f = dVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sh3.a.f356474a);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            dVar.f280639a = typedArrayObtainStyledAttributes.getResourceId(3, dVar.f280639a);
            dVar.f280640b = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dVar.f280640b);
            dVar.f280642d = typedArrayObtainStyledAttributes.getColor(2, dVar.f280642d);
            dVar.f280641c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dVar.f280641c);
            dVar.f280643e = typedArrayObtainStyledAttributes.getColor(0, dVar.f280643e);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mmProgressLoading = oh5.h.a(new b(context, this));
        this.resultImageView = oh5.h.a(new jk3.c(context, this));
    }
}
