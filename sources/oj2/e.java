package oj2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f320247a;

    /* renamed from: b, reason: collision with root package name */
    public final Fragment f320248b;

    /* renamed from: c, reason: collision with root package name */
    public final List f320249c;

    public e(AppCompatActivity activity, Fragment fragment, List list, List list2, String str, int i16, i iVar) {
        fragment = (i16 & 2) != 0 ? null : fragment;
        list = (i16 & 4) != 0 ? null : list;
        list2 = (i16 & 8) != 0 ? null : list2;
        o.g(activity, "activity");
        this.f320247a = activity;
        this.f320248b = fragment;
        this.f320249c = new ArrayList();
        b(list2, list);
    }

    public void b(List list, List list2) {
        View viewFindViewById;
        List list3 = this.f320249c;
        if (list != null) {
            ((ArrayList) list3).addAll(list);
        }
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Fragment fragment = this.f320248b;
                if (fragment != null) {
                    View view = fragment.getView();
                    viewFindViewById = view != null ? view.findViewById(iIntValue) : null;
                } else {
                    viewFindViewById = this.f320247a.findViewById(iIntValue);
                }
                if (viewFindViewById != null) {
                    ((ArrayList) list3).add(viewFindViewById);
                }
            }
        }
    }
}
