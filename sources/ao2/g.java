package ao2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f8258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f8259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Bitmap bitmap) {
        super(0);
        this.f8258d = iVar;
        this.f8259e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f8258d;
        String str = iVar.f8264c;
        StringBuilder sb6 = new StringBuilder("loaded match, view:");
        WeakReference weakReference = iVar.f8265d;
        View view = (View) weakReference.get();
        sb6.append(view != null ? Integer.valueOf(view.hashCode()) : null);
        m2.j(str, sb6.toString(), null);
        iVar.f8266e = this.f8259e;
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
        return f0.f319900a;
    }
}
