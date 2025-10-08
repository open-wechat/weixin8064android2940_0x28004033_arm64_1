package wo0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends m2 {

    /* renamed from: d */
    public final int f394086d;

    /* renamed from: e */
    public final int f394087e;

    /* renamed from: f */
    public final int f394088f;

    /* renamed from: g */
    public final int f394089g;

    /* renamed from: h */
    public final f f394090h;

    /* renamed from: i */
    public final Paint f394091i;

    public c(int i16, int i17, int i18, int i19, int i26, f positionType, int i27, i iVar) {
        i17 = (i27 & 2) != 0 ? i16 : i17;
        i18 = (i27 & 4) != 0 ? i16 : i18;
        i19 = (i27 & 8) != 0 ? 0 : i19;
        i26 = (i27 & 16) != 0 ? -1 : i26;
        positionType = (i27 & 32) != 0 ? f.f394094e : positionType;
        o.g(positionType, "positionType");
        this.f394086d = i16;
        this.f394087e = i17;
        this.f394088f = i18;
        this.f394089g = i19;
        this.f394090h = positionType;
        if (i26 != -1) {
            Paint paint = new Paint();
            this.f394091i = paint;
            paint.setColor(i26);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        if (parent.getAdapter() == null) {
            return;
        }
        int iIntValue = ((Number) this.f394090h.f394097d.invoke(view)).intValue();
        if (iIntValue == 0) {
            outRect.left = this.f394087e;
        }
        if (iIntValue == r5.getItemCount() - 1) {
            outRect.right = this.f394088f;
        } else {
            outRect.right = this.f394086d;
        }
        int i16 = this.f394089g;
        if (i16 > 0) {
            outRect.top = (parent.getHeight() - i16) / 2;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        Paint paint;
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        if (parent.getChildCount() == 0 || (paint = this.f394091i) == null) {
            return;
        }
        View childAt = parent.getChildAt(0);
        c16.drawRect(new Rect(0, childAt.getTop(), parent.getWidth(), childAt.getBottom()), paint);
    }
}
