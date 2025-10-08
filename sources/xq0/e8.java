package xq0;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class e8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f426334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f426335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f426336g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f426337h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(ShootComposingPluginLayout shootComposingPluginLayout, di5.a aVar, String str, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2) {
        super(0);
        this.f426333d = shootComposingPluginLayout;
        this.f426334e = aVar;
        this.f426335f = str;
        this.f426336g = c0Var;
        this.f426337h = c0Var2;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426333d;
        o1 materialImportUIPlugin = shootComposingPluginLayout.getMaterialImportUIPlugin();
        materialImportUIPlugin.f426598m = null;
        materialImportUIPlugin.f426599n = null;
        this.f426334e.invoke();
        shootComposingPluginLayout.getRootView().setEnabled(true);
        shootComposingPluginLayout.getTemplateUIPlugin().f426568r = true;
        jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
        if (!kotlin.jvm.internal.o.b(this.f426335f, z7Var.G())) {
            shootComposingPluginLayout.getTemplateUIPlugin().b(z7Var.G(), false);
        }
        shootComposingPluginLayout.P0();
        View view = shootComposingPluginLayout.getFavoritePlugin().f426200d;
        view.setElevation(0.0f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 5);
        shootComposingPluginLayout.getFavoritePlugin().d(1.0f);
        if (this.f426336g.f292771d) {
            g3 recordPlugin = shootComposingPluginLayout.getRecordPlugin();
            recordPlugin.getClass();
            MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
            kotlin.jvm.internal.o.d(motionEventObtain);
            RecordButton recordButton = recordPlugin.f426373g;
            recordButton.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
            kotlin.jvm.internal.o.d(motionEventObtain2);
            recordButton.onTouchEvent(motionEventObtain2);
            motionEventObtain2.recycle();
        }
        if (this.f426337h.f292771d) {
            shootComposingPluginLayout.getMaterialImportUIPlugin().onClick(shootComposingPluginLayout);
        }
        return oh5.f0.f319900a;
    }
}
