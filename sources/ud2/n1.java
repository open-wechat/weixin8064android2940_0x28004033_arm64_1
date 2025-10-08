package ud2;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class n1 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final i2 f372312a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372313b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f372314c;

    public n1(View view, i2 sizeMode, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
        this.f372312a = sizeMode;
        this.f372313b = i16;
        this.f372314c = new WeakReference(view);
    }

    @Override // ud2.d2
    public int a(Object obj) {
        ((Number) obj).intValue();
        return Color.parseColor("#FFFFFF");
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int b(Object obj) {
        ((Number) obj).intValue();
        return 1;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int c(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int d(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public int[] e(Object obj) {
        ((Number) obj).intValue();
        int iA = s65.x.a(a3.f181960a, 16.0f);
        int iA2 = s65.x.a(a3.f181960a, 20.0f);
        int[] iArr = new int[2];
        if (this.f372312a == i2.f372285h) {
            iArr[0] = iA2;
            iArr[1] = iA2;
        } else {
            iArr[0] = iA;
            iArr[1] = iA;
        }
        return iArr;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int f(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public y1 g(int i16) {
        return null;
    }

    @Override // ud2.d2
    public z1 h(int i16) {
        return null;
    }
}
