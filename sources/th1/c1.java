package th1;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c1 extends h0 {

    /* renamed from: i, reason: collision with root package name */
    public List f364434i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // th1.h0
    public Object I3(Continuation continuation) {
        List arrayList;
        b2 b2Var;
        HashSet hashSet;
        List list = this.f364434i;
        if (list != null) {
            if (list != null) {
                return list;
            }
            kotlin.jvm.internal.o.o("contactList");
            throw null;
        }
        ft4.f fVarJ3 = J3();
        if (fVarJ3 == null || (b2Var = (b2) fVarJ3.getState()) == null || (hashSet = b2Var.f364427n) == null) {
            arrayList = ph5.p0.f327427d;
        } else {
            arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(new z((String) it.next(), 0L, 0L));
            }
        }
        this.f364434i = arrayList;
        return arrayList;
    }

    @Override // th1.h0, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        mMActivity.hideActionbarLine();
        mMActivity.setBackBtnVisible(false);
        mMActivity.setBounceEnabled(false);
        mMActivity.setActionbarColor(getColor(R.color.f35332c));
        mMActivity.setBackGroundColorResource(R.color.f35332c);
        int dimension = (int) getResources().getDimension(R.dimen.f36520d1);
        FrameLayout frameLayout = (FrameLayout) getActivity().findViewById(R.id.hwa);
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).topMargin = dimension;
        }
        FrameLayout frameLayout2 = (FrameLayout) getActivity().findViewById(R.id.hvf);
        if (frameLayout2 != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams2).height = dimension;
        }
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            View viewJ = supportActionBar.j();
            TextView textView = (TextView) viewJ.findViewById(android.R.id.text1);
            if (textView != null) {
                textView.setVisibility(8);
            }
            WeImageView weImageView = (WeImageView) viewJ.findViewById(R.id.ocr);
            weImageView.getLayoutParams().height = (int) getResources().getDimension(R.dimen.f36462bl);
            weImageView.getLayoutParams().width = (int) getResources().getDimension(R.dimen.f36530db);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(getColor(R.color.f35330a));
            gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.f36490c9));
            weImageView.setImageDrawable(gradientDrawable);
            weImageView.setEnableColorFilter(false);
            weImageView.setVisibility(0);
        }
    }
}
