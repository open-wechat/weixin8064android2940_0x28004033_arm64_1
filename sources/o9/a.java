package o9;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes12.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f317349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317350e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f317351f;

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i16) {
        this.f317351f = bottomSheetBehavior;
        this.f317349d = view;
        this.f317350e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f317351f.E(this.f317349d, this.f317350e);
    }
}
