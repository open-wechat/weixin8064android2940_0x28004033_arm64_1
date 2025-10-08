package com.tencent.mm.plugin.ringtone.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import i75.c;
import i75.e;
import i75.f;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B%\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u0018\u0010\u001cR*\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "", "value", "d", "Z", "getForceHideWhenNoMoreData", "()Z", "setForceHideWhenNoMoreData", "(Z)V", "forceHideWhenNoMoreData", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RingtoneLoaderMoreFooter extends RelativeLayout implements c {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean forceHideWhenNoMoreData;

    /* renamed from: e, reason: collision with root package name */
    public boolean f149241e;

    public RingtoneLoaderMoreFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        if (this.f149241e == z16) {
            return true;
        }
        this.f149241e = z16;
        if (!z16) {
            TextView textView = (TextView) findViewById(R.id.ili);
            if (textView != null) {
                textView.setVisibility(0);
            }
            View viewFindViewById = findViewById(R.id.ilg);
            if (viewFindViewById == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        TextView textView2 = (TextView) findViewById(R.id.ili);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.ilg);
        if (viewFindViewById2 == null) {
            return true;
        }
        int i16 = this.forceHideWhenNoMoreData ? 8 : 0;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // k75.e
    public void b(f refreshLayout, b oldState, b newState) {
        TextView textView;
        o.g(refreshLayout, "refreshLayout");
        o.g(oldState, "oldState");
        o.g(newState, "newState");
        if (this.f149241e) {
            return;
        }
        if ((newState == b.f303036o || newState == b.f303035n) && (textView = (TextView) findViewById(R.id.ili)) != null) {
            textView.setVisibility(0);
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(e kernel, int i16, int i17) {
        o.g(kernel, "kernel");
    }

    public final boolean getForceHideWhenNoMoreData() {
        return this.forceHideWhenNoMoreData;
    }

    @Override // i75.g
    public m75.c getSpinnerStyle() {
        return m75.c.f303054b;
    }

    @Override // i75.g
    public View getView() {
        return this;
    }

    @Override // i75.g
    public int h(f refreshLayout, boolean z16) {
        o.g(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public final void setForceHideWhenNoMoreData(boolean z16) {
        View viewFindViewById;
        this.forceHideWhenNoMoreData = z16;
        if (!z16 || (viewFindViewById = findViewById(R.id.ilg)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setForceHideWhenNoMoreData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/ringtone/widget/RingtoneLoaderMoreFooter", "setForceHideWhenNoMoreData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public RingtoneLoaderMoreFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View.inflate(getContext(), R.layout.bs5, this);
    }
}
