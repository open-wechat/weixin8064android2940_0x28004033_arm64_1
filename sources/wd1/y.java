package wd1;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f390774a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f390775b;

    public y(c0 c0Var, b2 b2Var) {
        this.f390775b = c0Var;
        this.f390774a = b2Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        boolean z16;
        View contentView;
        m2.j("MicroMsg.AppBrandDialogContainerLayout", "on dialogView start animation end", null);
        c0 c0Var = this.f390775b;
        if (c0Var.f390609w) {
            z16 = false;
        } else {
            c0Var.f390609w = true;
            z16 = true;
        }
        LinkedList linkedList = c0Var.f390597h;
        int size = linkedList.size();
        if (size >= 1) {
        }
        b2 b2Var = size >= 2 ? (b2) linkedList.get(size - 2) : null;
        h2 h2Var = c0Var.f390608v;
        if (h2Var != null) {
            t tVar = (t) h2Var;
            tVar.f390751c = true;
            u uVar = tVar.f390749a;
            uVar.getClass();
            c0 dialogContainer = tVar.f390750b;
            kotlin.jvm.internal.o.g(dialogContainer, "dialogContainer");
            if (z16) {
                ViewGroup.LayoutParams layoutParams = dialogContainer.getLayoutParams();
                if (layoutParams != null && -1 == layoutParams.width && -1 == layoutParams.height) {
                    m2.j(uVar.f390753a, "onDialogShown#[" + dialogContainer + "], isFirstDialog, clear siblings's importantForAccessibility", null);
                    Iterator it = uVar.a(dialogContainer).iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setImportantForAccessibility(4);
                    }
                }
            }
            if (b2Var != null && (contentView = b2Var.getContentView()) != null) {
                contentView.setImportantForAccessibility(4);
            }
        }
        this.f390774a.m();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
