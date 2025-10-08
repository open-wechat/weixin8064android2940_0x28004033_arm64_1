package androidx.appcompat.widget;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class w1 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5592d;

    public w1(SearchView searchView) {
        this.f5592d = searchView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SearchView searchView = this.f5592d;
        View view2 = searchView.D;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.f5304x.getPaddingLeft();
            Rect rect = new Rect();
            boolean zA = h3.a(searchView);
            int dimensionPixelSize = searchView.T ? resources.getDimensionPixelSize(R.dimen.kx) + resources.getDimensionPixelSize(R.dimen.ky) : 0;
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f5300v;
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            searchAutoComplete.setDropDownHorizontalOffset(zA ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
