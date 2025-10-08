package qr1;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes9.dex */
public class l extends View implements View.OnLayoutChangeListener, View.OnFocusChangeListener, View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public long f339311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f339312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar, Context context) {
        super(context);
        this.f339312e = eVar;
        addOnLayoutChangeListener(this);
        setOnFocusChangeListener(this);
        setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: qr1.l$$a
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
                l lVar = this.f339313a;
                lVar.getClass();
                je0.b bVar = new je0.b();
                bVar.c(view);
                bVar.b(i16);
                bVar.b(i17);
                bVar.b(i18);
                bVar.b(i19);
                ie0.a.b("com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor$AssistMonitorView", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", lVar, bVar.a());
                je0.b bVar2 = new je0.b();
                bVar2.c(view);
                bVar2.b(i16);
                bVar2.b(i17);
                bVar2.b(i18);
                bVar2.b(i19);
                ie0.a.b("com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor$AssistMonitorView", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", lVar, bVar2.a());
                lVar.a();
                ie0.a.h(lVar, "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor$AssistMonitorView", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
                ie0.a.h(lVar, "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor$AssistMonitorView", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
            }
        });
        setOnApplyWindowInsetsListener(this);
    }

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f339311d >= 251) {
            this.f339312e.ya(1, 251L);
            this.f339311d = jCurrentTimeMillis;
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        a();
    }

    @Override // android.view.View
    public void layout(int i16, int i17, int i18, int i19) {
        super.layout(i16, i17, i18, i19);
        a();
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        a();
        return windowInsets;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        a();
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        a();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        a();
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        a();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z16) {
        super.onVisibilityAggregated(z16);
        a();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        a();
    }
}
