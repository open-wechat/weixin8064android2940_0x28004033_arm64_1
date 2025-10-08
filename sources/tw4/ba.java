package tw4;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class ba {

    /* renamed from: b */
    public boolean f367587b;

    /* renamed from: a */
    public boolean f367586a = true;

    /* renamed from: c */
    public aa f367588c = aa.f367571d;

    public ba(kotlin.jvm.internal.i iVar) {
    }

    public final Drawable a() throws Resources.NotFoundException, IOException {
        int iF;
        int iOrdinal = this.f367588c.ordinal();
        if (iOrdinal == 0) {
            iF = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.cz);
        } else if (iOrdinal == 1) {
            iF = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.cs);
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            iF = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9);
        }
        boolean z16 = this.f367586a;
        Drawable drawableE = fv4.a.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), (!z16 || this.f367587b) ? (z16 && this.f367587b) ? this.f367588c == aa.f367573f ? R.raw.checkbox_mini_select_overlay_regular : R.raw.checkbox_select_overlay_regular : this.f367588c == aa.f367573f ? R.raw.checkbox_mini_unselect_regular : R.raw.checkbox_unselect_regular : this.f367588c == aa.f367573f ? R.raw.checkbox_mini_select_filled : R.raw.checkbox_select_filled, (iF * 1.0f) / com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(r1).getIntrinsicWidth());
        boolean z17 = this.f367586a;
        Integer numValueOf = (z17 && this.f367587b) ? Integer.valueOf(R.color.aga) : (z17 || this.f367587b) ? (z17 || !this.f367587b) ? null : Integer.valueOf(R.color.agb) : Integer.valueOf(R.color.ag_);
        if (numValueOf != null) {
            gk.f(drawableE, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(numValueOf.intValue()));
        }
        return drawableE;
    }
}
