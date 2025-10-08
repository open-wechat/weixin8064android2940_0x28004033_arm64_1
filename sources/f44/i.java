package f44;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import lq1.v;
import oh5.f0;
import wk5.n0;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f225879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f225880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f225881f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, j jVar, String str2) {
        super(0);
        this.f225879d = str;
        this.f225880e = jVar;
        this.f225881f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f225879d;
        if (!(str == null || n0.K(str))) {
            j jVar = this.f225880e;
            View tingRedDotArea = jVar.getTingRedDotArea();
            if (tingRedDotArea != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(tingRedDotArea, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$updateRedDotArea$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                tingRedDotArea.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(tingRedDotArea, "com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$updateRedDotArea$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView noticeTitleTextView = jVar.getNoticeTitleTextView();
            if (noticeTitleTextView != null) {
                noticeTitleTextView.setText(str);
            }
            jVar.getTingRedDotArea().setOnClickListener(new h(jVar));
            kq1.a aVar = (kq1.a) ((v) bv4.n0.c(v.class));
            aVar.pe(jVar.getTingRedDotArea(), "tyt_mid_cont_pul_rd");
            aVar.Wd(jVar.getTingRedDotArea(), "sessionuffer", this.f225881f);
            aVar.xd(jVar.getTingRedDotArea(), 40, 5, true);
        }
        return f0.f319900a;
    }
}
