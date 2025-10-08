package y62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class db extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hb f430446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(hb hbVar) {
        super(0);
        this.f430446d = hbVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int dimensionPixelOffset;
        int iC;
        hb hbVar = this.f430446d;
        if (hbVar.I3()) {
            View view = hbVar.f430813m;
            Object layoutParams = view != null ? view.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, com.tencent.mm.ui.lk.a(hbVar.B3(), 28), 0);
                View view2 = hbVar.f430813m;
                if (view2 != null) {
                    view2.setLayoutParams(marginLayoutParams);
                }
            }
        } else {
            View view3 = hbVar.f430813m;
            Object layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (md2.k4.f304092a.C1(hbVar.getStore().getLiveRoomData())) {
                dimensionPixelOffset = hbVar.B3().getResources().getDimensionPixelOffset(R.dimen.f36488c7);
                iC = com.tencent.mm.ui.nk.c(hbVar.B3());
            } else {
                dimensionPixelOffset = hbVar.B3().getResources().getDimensionPixelOffset(R.dimen.f36545dq);
                iC = com.tencent.mm.ui.nk.c(hbVar.B3());
            }
            int i16 = dimensionPixelOffset + iC;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i16);
                View view4 = hbVar.f430813m;
                if (view4 != null) {
                    view4.setLayoutParams(marginLayoutParams);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
