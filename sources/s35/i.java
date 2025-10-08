package s35;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes8.dex */
public class i implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f351714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f351715e;

    public i(m mVar, ViewGroup viewGroup) {
        this.f351715e = mVar;
        this.f351714d = viewGroup;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int i16 = Build.VERSION.SDK_INT;
        m mVar = this.f351715e;
        if (i16 < 31 || !mVar.f351722c) {
            mVar.f351724e = windowInsets.getSystemWindowInsetTop();
        } else {
            mVar.f351724e = Math.max(windowInsets.getInsets(WindowInsets.Type.systemBars()).top, windowInsets.getInsets(WindowInsets.Type.tappableElement()).top);
        }
        int i17 = mVar.f351724e;
        mVar.getClass();
        LinkedList linkedList = new LinkedList();
        Set set = mVar.f351721b;
        linkedList.addAll(set);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            k kVar = (k) weakReference.get();
            if (kVar != null) {
                kVar.h6(i17);
            } else {
                ((HashSet) set).remove(weakReference);
            }
        }
        WindowInsets windowInsetsConsumeSystemWindowInsets = windowInsets.consumeSystemWindowInsets();
        if (view != this.f351714d) {
            view.onApplyWindowInsets(windowInsetsConsumeSystemWindowInsets);
        }
        return windowInsetsConsumeSystemWindowInsets;
    }
}
