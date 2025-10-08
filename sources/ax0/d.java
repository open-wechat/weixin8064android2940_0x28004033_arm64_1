package ax0;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import s65.x;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f10206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f10207e;

    public d(Button button, f fVar) {
        this.f10206d = button;
        this.f10207e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u65.d dVar;
        u65.c cVar;
        u65.d dVar2;
        u65.c cVar2;
        u65.d dVar3;
        u65.c cVar3;
        u65.d dVar4;
        u65.c cVar4;
        Button button = this.f10206d;
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            Context context = button.getContext();
            float f16 = 0.0f;
            f fVar = this.f10207e;
            int iA = x.a(context, (fVar == null || (dVar4 = fVar.f10221o) == null || (cVar4 = dVar4.f370395a) == null) ? 0.0f : cVar4.f370394a);
            int iA2 = x.a(button.getContext(), (fVar == null || (dVar3 = fVar.f10221o) == null || (cVar3 = dVar3.f370396b) == null) ? 0.0f : cVar3.f370394a);
            int iA3 = x.a(button.getContext(), (fVar == null || (dVar2 = fVar.f10221o) == null || (cVar2 = dVar2.f370397c) == null) ? 0.0f : cVar2.f370394a);
            Context context2 = button.getContext();
            if (fVar != null && (dVar = fVar.f10221o) != null && (cVar = dVar.f370398d) != null) {
                f16 = cVar.f370394a;
            }
            marginLayoutParams.setMargins(iA, iA2, iA3, x.a(context2, f16));
            button.setLayoutParams(marginLayoutParams);
        }
    }
}
