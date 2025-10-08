package jp2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import gf5.m4;
import java.util.List;

/* loaded from: classes9.dex */
public final class y extends RoundLinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f281769m = 0;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f281770g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f281771h;

    /* renamed from: i, reason: collision with root package name */
    public v f281772i;

    public y(Context context, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(context);
        this.f281770g = lVar;
        this.f281771h = oh5.h.a(new x(this, context));
        this.f281772i = new v(0, null);
        setOrientation(1);
    }

    private final boolean getEnableUpdate() {
        v vVar = this.f281772i;
        return vVar.f281765b != null && vVar.f281764a > 0;
    }

    private final List<b> getSubViews() {
        return (List) ((oh5.n) this.f281771h).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewStatus(v vVar) {
        if (kotlin.jvm.internal.o.b(this.f281772i, vVar)) {
            return;
        }
        this.f281772i = vVar;
        if (getEnableUpdate()) {
            removeAllViews();
            if (getEnableUpdate()) {
                for (b bVar : getSubViews()) {
                    bVar.f281707c = z.a(bVar.f281707c, 0, 0, 0, 0, (this.f281772i.f281764a - c(bVar.f281707c.f281774b)) - c(bVar.f281707c.f281775c), null, 47, null);
                    m4 m4Var = this.f281772i.f281765b;
                    if (m4Var == null) {
                        return;
                    }
                    View viewB = bVar.b(m4Var);
                    if (viewB != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                        marginLayoutParams.setMargins(c(bVar.f281707c.f281774b), c(bVar.f281707c.f281773a), c(bVar.f281707c.f281775c), c(bVar.f281707c.f281776d));
                        addView(viewB, marginLayoutParams);
                    }
                }
            }
        }
    }

    public final int c(int i16) {
        return is4.a.b(getContext(), i16);
    }

    public final void d(m4 item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f281772i.getClass();
        setViewStatus(new v(i16, item));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        post(new w(this));
    }
}
