package i83;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import ki3.r2;
import ui3.y;
import ui3.z;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final z f268326d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f268327e;

    /* renamed from: f, reason: collision with root package name */
    public final ni3.f f268328f;

    /* renamed from: g, reason: collision with root package name */
    public final RelativeLayout f268329g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f268330h;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public i(android.view.ViewGroup r8, ui3.z r9) {
        /*
            r7 = this;
            java.lang.String r0 = "viewGroup"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r9, r0)
            r7.<init>()
            r7.f268326d = r9
            r0 = 2131302543(0x7f09188f, float:1.8223175E38)
            android.view.View r0 = r8.findViewById(r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r7.f268329g = r0
            ni3.f r2 = new ni3.f
            k83.n3 r3 = k83.o3.f287539e
            android.content.Context r4 = r8.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            int r4 = r3.a(r4)
            r6 = 90
            if (r4 == r6) goto L48
            android.content.Context r4 = r8.getContext()
            kotlin.jvm.internal.o.f(r4, r5)
            int r3 = r3.a(r4)
            r4 = 270(0x10e, float:3.78E-43)
            if (r3 != r4) goto L46
            goto L48
        L46:
            r3 = 0
            goto L49
        L48:
            r3 = 1
        L49:
            r2.<init>(r3, r0)
            r7.f268328f = r2
            r2.f311592f = r9
            r9 = 2131302830(0x7f0919ae, float:1.8223757E38)
            android.view.View r8 = r8.findViewById(r9)
            kotlin.jvm.internal.o.f(r8, r1)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r7.f268330h = r8
            android.content.Context r9 = r8.getContext()
            r0 = 2131690804(0x7f0f0534, float:1.9010662E38)
            r1 = -1
            android.graphics.drawable.Drawable r9 = com.tencent.mm.ui.gk.e(r9, r0, r1)
            r8.setImageDrawable(r9)
            r8.setOnClickListener(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i83.i.<init>(android.view.ViewGroup, ui3.z):void");
    }

    public final void a() {
        boolean z16 = this.f268327e;
        ni3.f fVar = this.f268328f;
        if (z16) {
            if (fVar == null) {
                return;
            }
            fVar.c(0);
        } else {
            if (fVar == null) {
                return;
            }
            fVar.c(4);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/editor/MultitalkScreenEditPhotoPencilPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = !this.f268327e;
        this.f268327e = z16;
        z zVar = this.f268326d;
        ImageView imageView = this.f268330h;
        if (z16) {
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_DOODLE_COUNT_INT", 0, 2, null);
            hVar.b(7);
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, imageView.getResources().getColor(R.color.aaq)));
            z.p(zVar, y.B1, null, 2, null);
        } else {
            z.p(zVar, y.F1, null, 2, null);
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
        }
        a();
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/editor/MultitalkScreenEditPhotoPencilPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void reset() {
        this.f268327e = false;
        a();
        z.p(this.f268326d, y.F1, null, 2, null);
        ImageView imageView = this.f268330h;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f268330h.setVisibility(i16);
        RelativeLayout relativeLayout = this.f268329g;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(i16);
    }
}
