package wk2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(View view) {
        super(0);
        this.f393065d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f393065d.findViewById(R.id.lcd);
    }
}
