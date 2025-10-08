package g70;

import android.app.Activity;
import pp4.b0;

/* loaded from: classes.dex */
public class e implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f236442a;

    public e(f fVar, Activity activity) {
        this.f236442a = activity;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f236442a.onRequestPermissionsResult(i16, strArr, iArr);
    }
}
