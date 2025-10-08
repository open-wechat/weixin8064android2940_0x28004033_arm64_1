package lu1;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.o;
import s65.x;

/* loaded from: classes3.dex */
public final class g extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f300600a;

    public g(Context context) {
        this.f300600a = context;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        o.g(view, "view");
        o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), x.a(this.f300600a, 8.0f));
    }
}
