package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class WelcomeSelectView extends WelcomeView {

    /* renamed from: d, reason: collision with root package name */
    public View f69387d;

    /* renamed from: e, reason: collision with root package name */
    public Button f69388e;

    /* renamed from: f, reason: collision with root package name */
    public Button f69389f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f69390g;

    /* renamed from: h, reason: collision with root package name */
    public Context f69391h;

    public WelcomeSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public final void b(Context context) {
        this.f69391h = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d_b, this);
        this.f69387d = viewInflate.findViewById(R.id.mjf);
        this.f69388e = (Button) viewInflate.findViewById(R.id.mje);
        this.f69389f = (Button) viewInflate.findViewById(R.id.mjy);
        this.f69390g = (TextView) viewInflate.findViewById(R.id.f43856pl5);
        View view = this.f69387d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeSelectView", "initView", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/WelcomeSelectView", "initView", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f69390g.setVisibility(8);
        this.f69390g.setText(com.tencent.mm.sdk.platformtools.k2.g(context, R.array.f34853v, R.string.f46435vs));
        this.f69390g.setAccessibilityDelegate(new yi(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public WelcomeSelectView(Context context) {
        super(context);
        b(context);
    }
}
