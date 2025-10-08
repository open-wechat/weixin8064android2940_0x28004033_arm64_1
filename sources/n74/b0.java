package n74;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import com.tencent.mm.ui.oj;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309298d;

    public b0(TingCommentFooter tingCommentFooter) {
        this.f309298d = tingCommentFooter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TingCommentFooter tingCommentFooter = this.f309298d;
        if (((a7) tingCommentFooter.getFinderConfigService()).ya() > 0) {
            ((a7) tingCommentFooter.getFinderConfigService()).getClass();
            a20.f118939a.u1(0);
            View switchSceneTip = tingCommentFooter.getSwitchSceneTip();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(switchSceneTip, arrayList2.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j74.e eVar = new j74.e(tingCommentFooter.getContext());
            LayoutInflater.from(eVar.f278446f.getContext()).inflate(R.layout.d16, eVar.f278456s, true);
            oj.o0(((TextView) eVar.f278446f.findViewById(R.id.fsz)).getPaint(), 0.8f);
            View viewFindViewById = eVar.f278446f.findViewById(R.id.fsx);
            kotlin.jvm.internal.o.d(viewFindViewById);
            TingCommentFooter.b(tingCommentFooter, viewFindViewById, 1, new z(tingCommentFooter, eVar));
            View viewFindViewById2 = eVar.f278446f.findViewById(R.id.fsy);
            kotlin.jvm.internal.o.d(viewFindViewById2);
            TingCommentFooter.b(tingCommentFooter, viewFindViewById2, 2, new a0(tingCommentFooter, eVar));
            eVar.f278447g = eVar.a();
            Context context = eVar.f278445e;
            eVar.f278448h = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
            if (eVar.f278444d != null) {
                ((ViewGroup) eVar.f278446f.getParent()).setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar.f278446f.getLayoutParams();
                boolean z16 = eVar.f278452o;
                View view2 = eVar.f278450m;
                if (!z16 && eVar.f278447g && view2 != null) {
                    Rect rect = new Rect();
                    view2.getWindowVisibleDisplayFrame(rect);
                    layoutParams.width = Math.min(rect.right, rect.bottom);
                    layoutParams.gravity = 1;
                    ViewParent parent = eVar.f278446f.getParent();
                    if (parent instanceof View) {
                        ((View) parent).setOnTouchListener(new j74.c(eVar, parent));
                    }
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (viewGroup.getLayoutParams() instanceof androidx.coordinatorlayout.widget.c) {
                            androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) viewGroup.getLayoutParams();
                            j74.d dVar = new j74.d(eVar);
                            cVar.b(dVar);
                            eVar.f278453p = dVar;
                            dVar.B(3);
                        }
                    }
                }
                eVar.f278446f.setLayoutParams(layoutParams);
                eVar.f278444d.getWindow().addFlags(Integer.MIN_VALUE);
                eVar.f278444d.getWindow().clearFlags(8);
                eVar.f278444d.getWindow().clearFlags(131072);
                eVar.f278444d.getWindow().clearFlags(128);
                eVar.f278444d.getWindow().getDecorView().setSystemUiVisibility(0);
                if (view2 != null) {
                    boolean z17 = eVar.f278451n == null;
                    ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                    eVar.f278451n = viewTreeObserver;
                    if (z17) {
                        viewTreeObserver.addOnGlobalLayoutListener(eVar);
                    }
                }
                if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                    eVar.f278444d.show();
                }
                BottomSheetBehavior bottomSheetBehavior = eVar.f278453p;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.f26074p = false;
                }
            }
        } else {
            TingCommentFooter.c(tingCommentFooter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
