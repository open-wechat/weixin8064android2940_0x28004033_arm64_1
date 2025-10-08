package kb1;

import android.view.MotionEvent;
import android.view.View;
import ib1.k0;
import java.util.List;
import wd1.e2;
import wd1.i1;
import wd1.j1;

/* loaded from: classes8.dex */
public interface z extends k0, e2 {
    MotionEvent getLastPointerDownTouchEvent();

    void s(boolean z16);

    void setAppBrandName(String str);

    void setApplyWording(String str);

    void setExplainOnClickListener(View.OnClickListener onClickListener);

    void setFunctionButtonOnClickListener(View.OnClickListener onClickListener);

    void setFunctionButtonText(String str);

    void setFunctionButtonTextColor(int i16);

    void setFunctionButtonVisibility(int i16);

    void setIconUrl(String str);

    void setItemCheckedListener(i1 i1Var);

    void setNegativeButtonText(String str);

    void setOnListItemLongClickListener(j1 j1Var);

    void setPositiveButtonText(String str);

    void setRequestDesc(String str);

    void setScope(String str);

    void setSelectListItem(List list);

    void setSimpleDetailDesc(String str);
}
