package o9;

import android.view.View;
import androidx.customview.widget.l;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f317353d;

    /* renamed from: e, reason: collision with root package name */
    public final int f317354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f317355f;

    public d(BottomSheetBehavior bottomSheetBehavior, View view, int i16) {
        this.f317355f = bottomSheetBehavior;
        this.f317353d = view;
        this.f317354e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BottomSheetBehavior bottomSheetBehavior = this.f317355f;
        l lVar = bottomSheetBehavior.f26077s;
        if (lVar == null || !lVar.h(true)) {
            bottomSheetBehavior.C(this.f317354e);
        } else {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(this.f317353d, this);
        }
    }
}
