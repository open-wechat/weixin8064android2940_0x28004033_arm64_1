package wd1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f390753a = "MicroMsg.AppBrandDialogAccessibilityFixer#" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f390754b = new HashMap();

    public final List a(View view) {
        ViewParent parent = view.getParent();
        boolean z16 = parent instanceof ViewGroup;
        ph5.p0 p0Var = ph5.p0.f327427d;
        String str = this.f390753a;
        if (!z16) {
            m2.s(str, "findSiblingsBelow[" + view + "], parent is not ViewGroup", null);
            return p0Var;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        m2.j(str, "findSiblingsBelow[" + view + "], myIndex: " + iIndexOfChild, null);
        if (iIndexOfChild == 0) {
            return p0Var;
        }
        ArrayList arrayList = new ArrayList(iIndexOfChild);
        for (int i16 = 0; i16 < iIndexOfChild; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt != null) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public final void b(View view, boolean z16, b2 b2Var, List list) {
        View contentView;
        if (z16) {
            m2.j(this.f390753a, "onDialogDismissed[" + view + "], isLastDialog, recover siblings's importantForAccessibility", null);
            if (list == null) {
                list = a(view);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setImportantForAccessibility(0);
            }
        }
        if (b2Var == null || (contentView = b2Var.getContentView()) == null) {
            return;
        }
        contentView.setImportantForAccessibility(0);
    }
}
