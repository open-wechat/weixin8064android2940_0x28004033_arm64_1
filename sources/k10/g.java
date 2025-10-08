package k10;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public abstract class g extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f285549d;

    /* renamed from: e, reason: collision with root package name */
    public int f285550e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f285551f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f285552g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f285549d = oh5.h.a(new f(this));
        this.f285551f = oh5.h.a(new b(this));
        this.f285552g = oh5.h.a(new a(this));
    }

    public abstract cn.a I3(e15.a aVar, f15.d dVar);

    public abstract View J3(cn.a aVar);

    public final hl.b K3() {
        return (hl.b) ((n) this.f285549d).getValue();
    }

    public void L3(View previewChattingView) {
        o.g(previewChattingView, "previewChattingView");
        previewChattingView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new e(this));
        }
    }
}
