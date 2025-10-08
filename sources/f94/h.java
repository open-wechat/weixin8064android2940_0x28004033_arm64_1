package f94;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.view.MMPAGView;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import qa0.v;

/* loaded from: classes9.dex */
public final class h implements v {

    /* renamed from: a */
    public final /* synthetic */ TingCategoryView f227541a;

    /* renamed from: b */
    public final /* synthetic */ MMPAGView f227542b;

    /* renamed from: c */
    public final /* synthetic */ int f227543c;

    /* renamed from: d */
    public final /* synthetic */ String f227544d;

    public h(TingCategoryView tingCategoryView, MMPAGView mMPAGView, int i16, String str) {
        this.f227541a = tingCategoryView;
        this.f227542b = mMPAGView;
        this.f227543c = i16;
        this.f227544d = str;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        boolean z17 = (!z16 || bitmap == null || bitmap.isRecycled()) ? false : true;
        int i16 = this.f227543c;
        TingCategoryView tingCategoryView = this.f227541a;
        if (z17) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(new d(bitmap, i16));
            int i17 = TingCategoryView.f164880t;
            tingCategoryView.d(this.f227542b, linkedList);
        }
        if (i16 == 0) {
            if (z17) {
                String str2 = this.f227544d;
                if (str2 == null) {
                    str2 = "";
                }
                int i18 = TingCategoryView.f164880t;
                tingCategoryView.e(str2, bitmap);
                return;
            }
            View view2 = tingCategoryView.f164892r;
            if (view2 != null) {
                view2.setBackground(null);
            } else {
                o.o("mTingCategoryPagCoverBg");
                throw null;
            }
        }
    }
}
