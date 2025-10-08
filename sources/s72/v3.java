package s72;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.to;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.an0;
import wq4.h42;
import wq4.i42;
import wq4.v61;

/* loaded from: classes2.dex */
public final class v3 extends u42.c implements u42.h {

    /* renamed from: e */
    public ViewGroup f353418e;

    /* renamed from: f */
    public View f353419f;

    /* renamed from: g */
    public kotlinx.coroutines.q2 f353420g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f353421h;

    /* renamed from: i */
    public kotlinx.coroutines.flow.i2 f353422i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void C3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        ViewGroup viewGroup = s0Var != null ? (ViewGroup) s0Var.n(R.id.rk0) : null;
        this.f353418e = viewGroup;
        this.f353419f = viewGroup != null ? viewGroup.findViewById(R.id.su2) : null;
    }

    @Override // u42.c
    public void D3() throws Exception {
        CharSequence descriptionSpan;
        FinderItem feedObject;
        CharSequence descriptionSpan2;
        FinderItem feedObject2;
        this.f353422i = kotlinx.coroutines.flow.h3.a(null);
        b2 b2Var = (b2) A3(b2.class);
        if (!(b2Var != null ? b2Var.f352813p : false)) {
            ViewGroup viewGroup = this.f353418e;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = this.f353418e;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        View view = this.f353419f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingRecommendController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingRecommendController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup3 = this.f353418e;
        MMNeat7extView mMNeat7extView = viewGroup3 != null ? (MMNeat7extView) viewGroup3.findViewById(R.id.rjz) : null;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        CharSequence charSequence = "";
        if (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (descriptionSpan = feedObject2.getDescriptionSpan()) == null) {
            descriptionSpan = "";
        }
        to toVarB = com.tencent.mm.plugin.finder.feed.ui.r2.f104677a.b(mMNeat7extView != null ? mMNeat7extView.getContext() : null, gVar.f369889h);
        if ((descriptionSpan.length() == 0) && toVarB == null) {
            if (mMNeat7extView == null) {
                return;
            }
            mMNeat7extView.setVisibility(8);
        } else if (mMNeat7extView != null) {
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            if (baseFinderFeed2 != null && (feedObject = baseFinderFeed2.getFeedObject()) != null && (descriptionSpan2 = feedObject.getDescriptionSpan()) != null) {
                charSequence = descriptionSpan2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            if (toVarB != null) {
                spannableStringBuilder.insert(0, (CharSequence) " ");
                spannableStringBuilder.setSpan(toVarB, 0, 1, 17);
            }
            mMNeat7extView.b(new SpannableString(spannableStringBuilder));
            mMNeat7extView.setVisibility(0);
        }
    }

    @Override // u42.c
    public void I3() {
        this.f353418e = null;
        kotlinx.coroutines.q2 q2Var = this.f353420g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f353420g = null;
        kotlinx.coroutines.q2 q2Var2 = this.f353421h;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f353421h = null;
        this.f353422i = null;
    }

    @Override // u42.h
    public void onLiveStart(v61 v61Var) {
        FinderItem feedObject;
        an0 styleInfo;
        kotlinx.coroutines.x0 x0Var;
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = b2Var != null ? b2Var.f352813p : false;
        b2 b2Var2 = (b2) A3(b2.class);
        boolean z17 = b2Var2 != null ? b2Var2.f352814q : false;
        b2 b2Var3 = (b2) A3(b2.class);
        boolean z18 = b2Var3 != null ? b2Var3.f352815r : false;
        u42.g gVar = this.f369882d;
        if (z16 || z17 || z18) {
            h42 h42Var = new h42();
            BaseFinderFeed baseFinderFeed = gVar.f369889h;
            h42Var.set(1, ah0.b0.h((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (styleInfo = feedObject.getStyleInfo()) == null) ? null : styleInfo.getData()));
            e2 e2Var = (e2) A3(e2.class);
            if (e2Var != null) {
                e2Var.M3(40, h42Var, new s3(this, i42.class));
            }
        }
        if (!z16 || (x0Var = gVar.f369888g) == null) {
            return;
        }
        kotlinx.coroutines.l.d(x0Var, null, null, new p3(this, null), 3, null);
    }
}
