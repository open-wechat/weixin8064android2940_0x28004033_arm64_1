package dc4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import wq4.b40;

/* loaded from: classes13.dex */
public final class q0 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final View f210066f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f210067g;

    /* renamed from: h, reason: collision with root package name */
    public RecordConfigProvider f210068h;

    /* renamed from: i, reason: collision with root package name */
    public fn0.b f210069i;

    /* renamed from: m, reason: collision with root package name */
    public uh3.y f210070m;

    /* renamed from: n, reason: collision with root package name */
    public final b40 f210071n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(View finishBtn, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(finishBtn, "finishBtn");
        kotlin.jvm.internal.o.g(status, "status");
        this.f210066f = finishBtn;
        Context context = finishBtn.getContext();
        this.f210067g = context;
        this.f210071n = new b40();
        if (finishBtn instanceof TextView) {
            vc4.c cVar = vc4.c.f380935a;
            kotlin.jvm.internal.o.f(context, "context");
            float fA = cVar.a(context, 14.0f);
            TextView textView = finishBtn instanceof TextView ? (TextView) finishBtn : null;
            if (textView != null) {
                textView.setTextSize(1, fA);
            }
        }
        finishBtn.setOnClickListener(new m0(status));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03e1 A[LOOP:2: B:125:0x03db->B:127:0x03e1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x049e A[LOOP:3: B:129:0x0498->B:131:0x049e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(l65.w r23, java.lang.String r24, android.graphics.Rect r25, android.graphics.Rect r26, android.graphics.Rect r27, boolean r28, di5.l r29) {
        /*
            Method dump skipped, instructions count: 1431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dc4.q0.z(l65.w, java.lang.String, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, boolean, di5.l):void");
    }
}
