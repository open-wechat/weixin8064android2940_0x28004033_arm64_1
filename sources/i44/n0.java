package i44;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class n0 extends c44.h {

    /* renamed from: m, reason: collision with root package name */
    public final TaskBarSectionWeAppRecyclerView f266824m;

    /* renamed from: n, reason: collision with root package name */
    public final RelativeLayout f266825n;

    /* renamed from: o, reason: collision with root package name */
    public j0 f266826o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context, c44.b callback, int i16, AttributeSet attributeSet, int i17) throws Resources.NotFoundException {
        super(context, callback, i16, attributeSet, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerViewH = h();
        this.f266824m = taskBarSectionWeAppRecyclerViewH;
        RelativeLayout relativeLayout = (RelativeLayout) getRoot().findViewById(R.id.jqf);
        relativeLayout.setContentDescription(is4.a.r(context, R.string.f46283re) + is4.a.r(context, R.string.f46586a00));
        relativeLayout.setOnClickListener(new l0(this));
        relativeLayout.setOnLongClickListener(new m0(relativeLayout));
        this.f266825n = relativeLayout;
        ((ViewGroup) getRoot().findViewById(R.id.cg7)).addView(taskBarSectionWeAppRecyclerViewH, 0, new FrameLayout.LayoutParams(-1, -2));
        taskBarSectionWeAppRecyclerViewH.setId(R.id.f43424nz1);
        relativeLayout.setAccessibilityTraversalBefore(taskBarSectionWeAppRecyclerViewH.getId());
        i();
    }

    public static final String j(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            sb6.append(((td1.n0) it.next()).f363664a.f71958h + ',');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // c44.h
    public void b() {
        m();
        this.f266824m.l1();
    }

    @Override // c44.h
    public void c() {
        TextView title = getTitle();
        if (title != null) {
            title.setText(R.string.f46290rm);
        }
        TextView title2 = getTitle();
        ViewGroup.LayoutParams layoutParams = title2 != null ? title2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36526d7);
            getTitle().setLayoutParams(marginLayoutParams);
        }
    }

    @Override // c44.h
    public String e() {
        String string = getContext().getString(R.string.f46290rm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // c44.h
    public boolean f(int i16) {
        return true;
    }

    public final RelativeLayout getMoreView() {
        return this.f266825n;
    }

    public final TaskBarSectionWeAppRecyclerView getRecyclerView() {
        return this.f266824m;
    }

    public final int getShowCount() {
        return this.f266824m.getShowCount();
    }

    public final int getShowLines() {
        return this.f266824m.getShowLines();
    }

    public final List<td1.n0> getShowList() {
        return this.f266824m.getShowList();
    }

    public final int getShowMaxCount() {
        return this.f266824m.getMaxCount();
    }

    public final j0 getWeAppCallback() {
        return this.f266826o;
    }

    public TaskBarSectionWeAppRecyclerView h() {
        return new TaskBarSectionWeAppRecyclerView(getContext());
    }

    public final void i() throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams = getContainerView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36550dv);
        getContainerView().setLayoutParams(marginLayoutParams);
        this.f266824m.setLineGap(is4.a.f(getContext(), R.dimen.f36464bn));
    }

    public void k() {
        j0 j0Var = this.f266826o;
        if (j0Var != null) {
            ((k0) j0Var).e();
        }
    }

    public void l(float f16) {
    }

    public void m() {
        ImageView imageView;
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266824m;
        int i16 = taskBarSectionWeAppRecyclerView.getDataList().size() > taskBarSectionWeAppRecyclerView.getMaxCount() ? 0 : 4;
        RelativeLayout relativeLayout = this.f266825n;
        relativeLayout.setVisibility(i16);
        if (relativeLayout.getVisibility() != 4 || (imageView = (ImageView) findViewById(R.id.jr6)) == null) {
            return;
        }
        imageView.setImageDrawable(null);
    }

    public final void setDataList(List<? extends td1.n0> list) {
        this.f266824m.setDataList(list);
    }

    public final void setWeAppCallback(j0 j0Var) throws Resources.NotFoundException {
        if (j0Var != null) {
            k0 k0Var = new k0(this, j0Var);
            this.f266826o = k0Var;
            this.f266824m.setWeAppCallback(k0Var);
        }
    }
}
