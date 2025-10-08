package g4;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class n1 {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f235917d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f235918a = null;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f235919b = null;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f235920c = null;

    public final View a(View view, KeyEvent keyEvent) {
        WeakHashMap weakHashMap = this.f235918a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
            b(view, keyEvent);
        }
        return null;
    }

    public final boolean b(View view, KeyEvent keyEvent) {
        int size;
        ArrayList arrayList = (ArrayList) view.getTag(R.id.nxe);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return false;
        }
        s.e.a(arrayList.get(size));
        throw null;
    }
}
