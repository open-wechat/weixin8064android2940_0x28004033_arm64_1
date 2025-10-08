package f55;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import e55.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import k55.t;
import r55.u;

/* loaded from: classes12.dex */
public class g {

    /* renamed from: a */
    public final PopupWindow f226041a;

    /* renamed from: b */
    public int f226042b;

    /* renamed from: c */
    public int f226043c;

    /* renamed from: d */
    public final RecyclerView f226044d;

    /* renamed from: e */
    public final f f226045e;

    /* renamed from: f */
    public final List f226046f;

    /* renamed from: g */
    public final ImageView f226047g;

    /* renamed from: h */
    public final Context f226048h;

    /* renamed from: i */
    public final CustomTextView f226049i;

    /* renamed from: j */
    public final View f226050j;

    /* renamed from: l */
    public Menu f226052l;

    /* renamed from: k */
    public boolean f226051k = false;

    /* renamed from: m */
    public final Map f226053m = new HashMap();

    /* renamed from: n */
    public final int[] f226054n = new int[2];

    /* renamed from: o */
    public final d0 f226055o = new b(this);

    /* renamed from: p */
    public final Runnable f226056p = new c(this);

    public g(CustomTextView customTextView) {
        this.f226049i = customTextView;
        Context context = customTextView.getContext();
        this.f226048h = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bon, (ViewGroup) null);
        this.f226050j = viewInflate;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f226042b = viewInflate.getMeasuredWidth();
        this.f226043c = viewInflate.getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        this.f226041a = popupWindow;
        popupWindow.setClippingEnabled(false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.m8z);
        this.f226044d = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        LinkedList linkedList = new LinkedList();
        linkedList.add(new t(context.getResources().getString(android.R.string.selectAll), android.R.id.selectAll, 12));
        linkedList.add(new t(context.getResources().getString(android.R.string.cut), android.R.id.cut, 9));
        linkedList.add(new t(context.getResources().getString(android.R.string.copy), android.R.id.copy, 9));
        linkedList.add(new t(context.getResources().getString(android.R.string.paste), android.R.id.paste));
        this.f226046f = linkedList;
        f fVar = new f(this, linkedList, new a(this));
        this.f226045e = fVar;
        recyclerView.setAdapter(fVar);
        i0 i0Var = new i0(context, 0);
        i0Var.h(new ColorDrawable(context.getResources().getColor(R.color.uu)));
        recyclerView.N(i0Var);
        this.f226047g = (ImageView) viewInflate.findViewById(R.id.co5);
        popupWindow.setAnimationStyle(R.style.nb);
        m2.j("cmEdit.OperateWindow", "new OpWindow @%s", Integer.valueOf(hashCode()));
    }

    public final void a(boolean z16) {
        PopupWindow popupWindow = this.f226041a;
        if (z16) {
            View contentView = popupWindow.getContentView();
            contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f226042b = contentView.getMeasuredWidth();
            this.f226043c = contentView.getMeasuredHeight();
        }
        CustomTextView customTextView = this.f226049i;
        int[] iArr = this.f226054n;
        customTextView.getLocationInWindow(iArr);
        Layout layout = customTextView.getLayout();
        Context context = this.f226048h;
        int iL = u.l(context);
        int iA = lk.a(context, 10);
        int i16 = iL - (iA * 2);
        if (this.f226042b >= i16) {
            this.f226042b = i16;
        }
        int selectionStart = customTextView.getSelectionStart();
        int selectionEnd = customTextView.getSelectionEnd();
        int primaryHorizontal = ((((((int) layout.getPrimaryHorizontal(selectionStart)) + ((int) layout.getPrimaryHorizontal(selectionEnd))) / 2) + iArr[0]) - (this.f226042b / 2)) + customTextView.getPaddingLeft();
        if (selectionStart != selectionEnd && layout.getLineForOffset(selectionStart) != layout.getLineForOffset(selectionEnd)) {
            primaryHorizontal = (iArr[0] + (customTextView.getWidth() / 2)) - (this.f226042b / 2);
        }
        int lineTop = ((((layout.getLineTop(layout.getLineForOffset(selectionStart)) + iArr[1]) - this.f226043c) + customTextView.getPaddingTop()) - customTextView.getScrollY()) - lk.a(context, 5);
        int iA2 = (iArr[1] - this.f226043c) - lk.a(context, 5);
        int height = ((iArr[1] + customTextView.getHeight()) - this.f226043c) - lk.a(context, 5);
        int i17 = primaryHorizontal <= iA ? iA : primaryHorizontal;
        if (lineTop < iA2) {
            lineTop = iA2;
        }
        if (lineTop > height) {
            return;
        }
        int i18 = this.f226042b;
        if (i17 + i18 > iL) {
            i17 = (iL - i18) - iA;
        }
        ((LinearLayout.LayoutParams) this.f226047g.getLayoutParams()).leftMargin = primaryHorizontal - i17;
        popupWindow.setElevation(8.0f);
        RecyclerView.LayoutManager layoutManager = this.f226044d.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/menu/OperateWindow", "positionView", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
            linearLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/ui/widget/cedit/menu/OperateWindow", "positionView", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        }
        popupWindow.setWidth(this.f226042b);
        try {
            if (popupWindow.isShowing()) {
                popupWindow.update(i17, lineTop, popupWindow.getWidth(), popupWindow.getHeight());
            } else {
                popupWindow.showAtLocation(customTextView, 0, i17, lineTop);
            }
        } catch (Exception unused) {
        }
    }
}
