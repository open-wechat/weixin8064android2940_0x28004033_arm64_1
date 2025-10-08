package nk0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import pk0.f0;
import pk0.k0;
import pk0.l0;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f312492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MagicSclViewContainer f312493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, MagicSclViewContainer magicSclViewContainer) {
        super(0);
        this.f312492d = xVar;
        this.f312493e = magicSclViewContainer;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f312492d;
        f0 f0Var = xVar.f312496c;
        MagicSclViewContainer magicSclViewContainer = this.f312493e;
        if (f0Var != null) {
            l0 l0Var = f0Var.f327880i.f327890m;
            l0Var.getClass();
            String frameSetId = xVar.f312495b;
            kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
            Collection collectionValues = l0Var.f327920a.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (kotlin.jvm.internal.o.b(((k0) obj).f327905b, frameSetId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view = ((k0) it.next()).f327910g;
                if (view != null) {
                    arrayList2.add(view);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                View view2 = (View) it5.next();
                ViewParent parent = view2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view2);
                }
                if (magicSclViewContainer != null) {
                    magicSclViewContainer.addView(view2, view2.getLayoutParams());
                }
            }
        }
        ViewParent parent2 = magicSclViewContainer != null ? magicSclViewContainer.getParent() : null;
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.setClipChildren(xVar.f312503j);
        }
        ViewGroup.LayoutParams layoutParams = magicSclViewContainer != null ? magicSclViewContainer.getLayoutParams() : null;
        int i16 = xVar.f312499f;
        if (i16 > 0 && layoutParams != null) {
            layoutParams.width = dk0.b.b(Integer.valueOf(i16));
        }
        int i17 = xVar.f312500g;
        if (i17 > 0 && layoutParams != null) {
            layoutParams.height = dk0.b.b(Integer.valueOf(i17));
        }
        if (magicSclViewContainer != null) {
            magicSclViewContainer.setLayoutParams(layoutParams);
        }
        return oh5.f0.f319900a;
    }
}
