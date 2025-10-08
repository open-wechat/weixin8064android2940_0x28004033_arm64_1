package j05;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class k extends UIComponent implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public int f275522d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f275523e;

    /* renamed from: f, reason: collision with root package name */
    public final z3 f275524f;

    /* renamed from: g, reason: collision with root package name */
    public final GestureDetector f275525g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f275524f = new z3(activity);
        this.f275525g = new GestureDetector(activity, new e(activity));
    }

    public final List B3(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    if ((childAt instanceof EditText) && ((EditText) childAt).isFocused()) {
                        arrayList.add(childAt);
                    }
                    arrayList.addAll(B3(childAt));
                }
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        FrameLayout frameLayout = this.f275523e;
        if (frameLayout == null) {
            return;
        }
        View childAt = frameLayout.getChildAt(0);
        if (childAt == null) {
            return;
        }
        if (i16 == 0) {
            childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), 0);
            return;
        }
        int i17 = l55.h.a(getContext())[1];
        int height = frameLayout.getHeight() - (childAt.getHeight() - childAt.getPaddingBottom());
        int i18 = height >= 0 ? height : 0;
        ArrayList arrayList = (ArrayList) B3(frameLayout);
        m2.j("MicroMsg.ContactModScrollUIC", "onKeyboardHeightChanged, editTexts:%s", Integer.valueOf(arrayList.size()));
        if (arrayList.isEmpty()) {
            return;
        }
        EditText editText = (EditText) arrayList.get(arrayList.size() - 1);
        int[] iArr = new int[2];
        editText.getLocationOnScreen(iArr);
        int height2 = (iArr[1] + editText.getHeight()) - (i17 - i16);
        m2.j("MicroMsg.ContactModScrollUIC", "onKeyboardHeightChanged, translateHeight:%s", Integer.valueOf(height2));
        childAt.post(new j(childAt, i18 + is4.a.f(frameLayout.getContext(), R.dimen.f36550dv), height2));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mcq);
        this.f275523e = frameLayout;
        if (frameLayout != null) {
            if (frameLayout instanceof ScrollView) {
                frameLayout.setOnTouchListener(new f(this));
            } else if (frameLayout instanceof NestedScrollView) {
                frameLayout.setOnTouchListener(new g(this));
            }
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new i(frameLayout, this));
            }
        }
        this.f275524f.f197543b = this;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f275524f.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f275524f.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f275524f.e();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f275524f.e();
        }
    }
}
