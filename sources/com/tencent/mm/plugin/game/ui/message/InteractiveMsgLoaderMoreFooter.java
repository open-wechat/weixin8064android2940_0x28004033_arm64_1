package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.a2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/game/ui/message/InteractiveMsgLoaderMoreFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class InteractiveMsgLoaderMoreFooter extends RelativeLayout implements i75.c {

    /* renamed from: d, reason: collision with root package name */
    public boolean f133052d;

    public InteractiveMsgLoaderMoreFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        if (this.f133052d == z16) {
            return true;
        }
        this.f133052d = z16;
        if (z16) {
            TextView textView = (TextView) findViewById(R.id.ili);
            if (textView != null) {
                textView.setVisibility(8);
            }
            View viewFindViewById = findViewById(R.id.ilo);
            if (viewFindViewById == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        TextView textView2 = (TextView) findViewById(R.id.ili);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.ilo);
        if (viewFindViewById2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // k75.e
    public void b(i75.f refreshLayout, m75.b oldState, m75.b newState) {
        TextView textView;
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        kotlin.jvm.internal.o.g(newState, "newState");
        if (this.f133052d) {
            return;
        }
        if ((newState == m75.b.f303036o || newState == m75.b.f303035n) && (textView = (TextView) findViewById(R.id.ili)) != null) {
            textView.setVisibility(0);
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(i75.e kernel, int i16, int i17) {
        kotlin.jvm.internal.o.g(kernel, "kernel");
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
    public int h(i75.f refreshLayout, boolean z16) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public InteractiveMsgLoaderMoreFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a2.f130287b);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            View.inflate(getContext(), resourceId, this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
