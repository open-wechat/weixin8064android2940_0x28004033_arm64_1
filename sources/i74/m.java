package i74;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextPaint;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.e1;
import gf5.f1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingAudioPushConfigLogic f268114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f268115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yu0.b f268116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(TingAudioPushConfigLogic tingAudioPushConfigLogic, e1 e1Var, yu0.b bVar) {
        super(0);
        this.f268114d = tingAudioPushConfigLogic;
        this.f268115e = e1Var;
        this.f268116f = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        yu0.b bVar = this.f268116f;
        Bitmap bitmap = bVar != null ? bVar.f439715d : null;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268114d;
        long j16 = tingAudioPushConfigLogic.f164651i;
        e1 e1Var = this.f268115e;
        tingAudioPushConfigLogic.i(e1Var, j16);
        if (tingAudioPushConfigLogic.c()) {
            tingAudioPushConfigLogic.i(e1Var, tingAudioPushConfigLogic.f164654l);
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            Map mapJ = tingAudioPushConfigLogic.j(e1Var);
            ((HashMap) mapJ).put("view_id", "tyt_push_bubble");
            ((kq1.a) vVar).Qb("view_exp", null, mapJ, 5, false);
            Object value = ((oh5.n) tingAudioPushConfigLogic.f164662t).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            Context context = (Context) value;
            f1 f1Var = e1Var.f239471n[7] ? e1Var.f239470m : new f1();
            kotlin.jvm.internal.o.f(f1Var, "getShowInfo(...)");
            c0 c0Var = tingAudioPushConfigLogic.f164663u;
            k kVar = new k(tingAudioPushConfigLogic, e1Var, c0Var);
            l lVar = new l(tingAudioPushConfigLogic, e1Var, c0Var);
            c0Var.getClass();
            if (c0Var.f268081a == null) {
                Object systemService = context.getSystemService("window");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                c0Var.f268081a = new a55.a((WindowManager) systemService);
            }
            if (c0Var.f268082b == null) {
                c0Var.f268084d = new GestureDetector(context, c0Var.f268089i);
                c0Var.f268082b = LayoutInflater.from(context).inflate(R.layout.doq, (ViewGroup) null, false);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
            layoutParams.flags = 2621992;
            layoutParams.format = -3;
            layoutParams.packageName = context.getPackageName();
            layoutParams.gravity = 49;
            layoutParams.width = -2;
            layoutParams.height = -2;
            View view = c0Var.f268082b;
            if (view != null) {
                TextView textView = (TextView) view.findViewById(R.id.f43498r52);
                TextView textView2 = (TextView) view.findViewById(R.id.f43496r50);
                ImageView imageView = (ImageView) view.findViewById(R.id.rbf);
                TextPaint paint = textView != null ? textView.getPaint() : null;
                if (paint != null) {
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                }
                TextPaint paint2 = textView != null ? textView.getPaint() : null;
                if (paint2 != null) {
                    paint2.setStrokeWidth(0.8f);
                }
                boolean[] zArr = f1Var.f239796g;
                textView.setText(zArr[1] ? f1Var.f239793d : "");
                textView2.setText(zArr[2] ? f1Var.f239794e : "");
                imageView.setImageBitmap(bitmap);
                view.setOnTouchListener(new v(c0Var, view));
                view.setOnClickListener(new w(lVar));
                ((FrameLayout) view.findViewById(R.id.f43497r51)).setOnClickListener(new x(kVar));
            }
            View view2 = c0Var.f268082b;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager", "show", "(Landroid/content/Context;Lcom/tencent/wechat/aff/proto/AudioPushShowInfo;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager", "show", "(Landroid/content/Context;Lcom/tencent/wechat/aff/proto/AudioPushShowInfo;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewManager viewManager = c0Var.f268081a;
                if (viewManager != null) {
                    viewManager.addView(view2, layoutParams);
                }
                view2.post(new a0(c0Var, view2));
            }
            new b0(c0Var).sendEmptyMessageDelayed(0, 8000L);
        } else {
            tingAudioPushConfigLogic.i(e1Var, tingAudioPushConfigLogic.f164653k);
            m2.s(tingAudioPushConfigLogic.f164643a, "tryShowPushTips fail, isFeatureAvailable = false", null);
        }
        return f0.f319900a;
    }
}
