package iv1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.d3;
import androidx.recyclerview.widget.m1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.sdk.platformtools.m2;
import ev1.w;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class e extends m1 {

    /* renamed from: f */
    public RecyclerView f272640f;

    /* renamed from: g */
    public t1 f272641g;

    /* renamed from: h */
    public t1 f272642h;

    /* renamed from: i */
    public c f272643i;

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        super.b(recyclerView);
        this.f272640f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.o3
    public d3 d(RecyclerView.LayoutManager layoutManager) {
        o.g(layoutManager, "layoutManager");
        if (!(layoutManager instanceof c3)) {
            return null;
        }
        RecyclerView recyclerView = this.f272640f;
        return new d(this, recyclerView != null ? recyclerView.getContext() : null);
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) throws JSONException {
        t1 t1Var;
        View view;
        int top;
        int measuredHeight;
        if (layoutManager == null) {
            return null;
        }
        if (layoutManager.getF92972n()) {
            t1 t1Var2 = this.f272642h;
            if (t1Var2 == null || t1Var2.f7911a != layoutManager) {
                this.f272642h = new r1(layoutManager);
            }
            t1Var = this.f272642h;
            o.d(t1Var);
        } else {
            t1 t1Var3 = this.f272641g;
            if (t1Var3 == null || t1Var3.f7911a != layoutManager) {
                this.f272641g = new s1(layoutManager);
            }
            t1Var = this.f272641g;
            o.d(t1Var);
        }
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            view = null;
        } else {
            int iK = layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2;
            int i16 = Integer.MAX_VALUE;
            view = null;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = layoutManager.getChildAt(i17);
                if (childAt != null) {
                    if (layoutManager.getF92972n()) {
                        top = childAt.getLeft();
                        measuredHeight = childAt.getMeasuredWidth() / 2;
                    } else {
                        top = childAt.getTop();
                        measuredHeight = childAt.getMeasuredHeight() / 2;
                    }
                    int iAbs = Math.abs((top + measuredHeight) - iK);
                    if (iAbs < i16) {
                        view = childAt;
                        i16 = iAbs;
                    }
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        int iA = layoutParams2 != null ? layoutParams2.a() : -1;
        c cVar = this.f272643i;
        if (cVar != null) {
            EditorStickerView editorStickerView = ((w) cVar).f224200a;
            m2.j(editorStickerView.f93124d, "onPageSelected: " + iA, null);
            EditorStickerView.b(editorStickerView, iA);
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) throws JSONException {
        int iG = super.g(layoutManager, i16, i17);
        c cVar = this.f272643i;
        if (cVar != null) {
            EditorStickerView editorStickerView = ((w) cVar).f224200a;
            m2.j(editorStickerView.f93124d, "onPageSelected: " + iG, null);
            EditorStickerView.b(editorStickerView, iG);
        }
        return iG;
    }
}
