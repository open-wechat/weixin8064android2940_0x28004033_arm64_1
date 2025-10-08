package y45;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedList;
import tw4.e7;

/* loaded from: classes4.dex */
public final class g3 {
    public g3(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e7 a(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        if (!(rootView instanceof ViewGroup)) {
            if (rootView instanceof e7) {
                return (e7) rootView;
            }
            return null;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(rootView);
        while (!linkedList.isEmpty()) {
            Object objPollFirst = linkedList.pollFirst();
            kotlin.jvm.internal.o.f(objPollFirst, "pollFirst(...)");
            View view = (View) objPollFirst;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    KeyEvent.Callback childAt = viewGroup.getChildAt(i16);
                    if (childAt instanceof ViewGroup) {
                        linkedList.addLast(childAt);
                    } else if (childAt instanceof e7) {
                        return (e7) childAt;
                    }
                }
            }
        }
        return null;
    }
}
