package po2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class h extends FinderTabUIC {

    /* renamed from: v */
    public FinderTabLayout f329202v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void B3(i iVar, int i16) throws Resources.NotFoundException {
        FinderTabLayout finderTabLayout = this.f329202v;
        if (iVar == null || finderTabLayout == null) {
            return;
        }
        u uVarI = finderTabLayout.i();
        uVarI.f329249f = LayoutInflater.from(uVarI.f329251h.getContext()).inflate(iVar.a(), (ViewGroup) uVarI.f329251h, false);
        w wVar = uVarI.f329251h;
        if (wVar != null) {
            wVar.b();
        }
        iVar.c((ViewGroup) uVarI.f329249f);
        iVar.e(false);
        if (iVar instanceof k) {
            k kVar = (k) iVar;
            ?? I = kVar.f329213h;
            if (I.length() == 0) {
                I = kVar.i(getContext());
            }
            uVarI.f329247d = I;
            w wVar2 = uVarI.f329251h;
            if (wVar2 != null) {
                wVar2.b();
            }
        }
        uVarI.f329244a = iVar;
        ArrayList arrayList = finderTabLayout.f125056d;
        if (i16 >= 0) {
            finderTabLayout.a(uVarI, i16, arrayList.isEmpty());
        } else {
            finderTabLayout.a(uVarI, arrayList.size(), arrayList.isEmpty());
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void F3() {
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            m2.j("Finder.FinderTabUIC", "ajustIndicator:" + finderTabLayout.getTabCount(), null);
            if (finderTabLayout.getTabCount() <= 1) {
                return;
            }
            finderTabLayout.post(new e(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void G3() {
        u uVarH;
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            int tabCount = finderTabLayout.getTabCount();
            ViewGroup viewGroupN3 = N3();
            if (viewGroupN3 != null) {
                boolean z16 = false;
                for (int i16 = 0; i16 < tabCount; i16++) {
                    FinderTabLayout finderTabLayout2 = this.f329202v;
                    Object obj = (finderTabLayout2 == null || (uVarH = finderTabLayout2.h(i16)) == null) ? null : uVarH.f329244a;
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
                    int[] iArrB = ((i) obj).b();
                    if (iArrB[0] > 0 || iArrB[1] > 0) {
                        j4(viewGroupN3, i16, is4.a.b(viewGroupN3.getContext(), iArrB[0]), is4.a.b(viewGroupN3.getContext(), iArrB[1]));
                        z16 = true;
                    }
                }
                if (z16) {
                    viewGroupN3.requestLayout();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void I3() throws Resources.NotFoundException {
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            f fVar = new f(this, finderTabLayout);
            ArrayList arrayList = finderTabLayout.K;
            if (!arrayList.contains(fVar)) {
                arrayList.add(fVar);
            }
            int i16 = 0;
            for (Object obj : T3()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                i iVar = (i) obj;
                iVar.f329203a = i16;
                B3(iVar, -1);
                i16 = i17;
            }
            F3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public ViewGroup N3() {
        View childAt;
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout == null || (childAt = finderTabLayout.getChildAt(0)) == null) {
            return null;
        }
        return (ViewGroup) childAt;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public int O3() {
        FinderTabLayout finderTabLayout = this.f329202v;
        return finderTabLayout != null ? finderTabLayout.getSelectedTabPosition() : this.f125646d;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void U3() {
        IFinderTabProvider iFinderTabProviderR3 = R3();
        d dVar = iFinderTabProviderR3 instanceof d ? (d) iFinderTabProviderR3 : null;
        if (dVar != null) {
            this.f125653n = dVar.f329197a;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void V3() {
        FinderTabLayout finderTabLayoutA = Q3().a();
        this.f329202v = finderTabLayoutA;
        if (finderTabLayoutA == null) {
            return;
        }
        finderTabLayoutA.H = false;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void e4(int i16) {
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            u uVar = finderTabLayout.f125057e;
            int i17 = uVar != null ? uVar.f329248e : 0;
            finderTabLayout.k(i16);
            ArrayList arrayList = finderTabLayout.f125056d;
            u uVar2 = (u) arrayList.remove(i16);
            if (uVar2 != null) {
                uVar2.f329250g = null;
                uVar2.f329251h = null;
                uVar2.f329244a = null;
                uVar2.f329245b = null;
                uVar2.f329246c = null;
                uVar2.f329247d = null;
                uVar2.f329248e = -1;
                uVar2.f329249f = null;
                ((f4.g) FinderTabLayout.W).b(uVar2);
            }
            int size = arrayList.size();
            for (int i18 = i16; i18 < size; i18++) {
                ((u) arrayList.get(i18)).f329248e = i18;
            }
            if (i17 == i16) {
                finderTabLayout.l(arrayList.isEmpty() ? null : (u) arrayList.get(Math.max(0, i16 - 1)), true);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void g4(int i16, boolean z16) {
        u uVarH;
        super.g4(i16, z16);
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            if (!(i16 >= 0 && i16 < finderTabLayout.getTabCount())) {
                finderTabLayout = null;
            }
            if (finderTabLayout == null || (uVarH = finderTabLayout.h(i16)) == null) {
                return;
            }
            if (!z16) {
                FinderTabLayout finderTabLayout2 = uVarH.f329250g;
                if (finderTabLayout2 == null) {
                    throw new IllegalArgumentException("Tab not attached to a CustomTabLayout");
                }
                if (finderTabLayout2.getSelectedTabPosition() == uVarH.f329248e) {
                    return;
                }
            }
            m2.j("Finder.FinderTabUIC", "FinderAlignTabUIC selectTab :" + i16, null);
            uVarH.a();
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            finderTabLayout.setVisibility(4);
        }
        FinderTabLayout finderTabLayout2 = this.f329202v;
        if (finderTabLayout2 != null) {
            finderTabLayout2.post(new g(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
