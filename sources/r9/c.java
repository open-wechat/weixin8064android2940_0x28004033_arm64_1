package r9;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import com.tencent.mm.R;
import h4.l;
import java.util.List;

/* loaded from: classes12.dex */
public class c extends androidx.customview.widget.d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Chip f343405e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Chip chip, Chip chip2) {
        super(chip2);
        this.f343405e = chip;
    }

    @Override // androidx.customview.widget.d
    public int getVirtualViewAt(float f16, float f17) {
        Rect rect = Chip.f26095u;
        Chip chip = this.f343405e;
        return (chip.c() && chip.getCloseIconTouchBounds().contains(f16, f17)) ? 0 : -1;
    }

    @Override // androidx.customview.widget.d
    public void getVisibleVirtualViews(List list) {
        Rect rect = Chip.f26095u;
        if (this.f343405e.c()) {
            list.add(0);
        }
    }

    @Override // androidx.customview.widget.d
    public boolean onPerformActionForVirtualView(int i16, int i17, Bundle bundle) {
        if (i17 == 16 && i16 == 0) {
            return this.f343405e.e();
        }
        return false;
    }

    @Override // androidx.customview.widget.d
    public void onPopulateNodeForHost(l lVar) {
        Chip chip = this.f343405e;
        f fVar = chip.f26097e;
        lVar.m(fVar != null && fVar.f343441z);
        lVar.n(Chip.class.getName());
        lVar.v(chip.getText());
    }

    @Override // androidx.customview.widget.d
    public void onPopulateNodeForVirtualView(int i16, l lVar) {
        Rect rect = Chip.f26095u;
        Chip chip = this.f343405e;
        if (!chip.c()) {
            lVar.p("");
            lVar.k(Chip.f26095u);
            return;
        }
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            lVar.p(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            Object[] objArr = new Object[1];
            objArr[0] = TextUtils.isEmpty(text) ? "" : text;
            lVar.p(context.getString(R.string.h0d, objArr).trim());
        }
        lVar.k(chip.getCloseIconTouchBoundsInt());
        lVar.b(h4.f.f258862g);
        lVar.q(chip.isEnabled());
    }
}
