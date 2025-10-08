package da3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.UUID;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f209438d;

    public d1(e1 e1Var) {
        this.f209438d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/model/GlobalMusicPlayerFloatBallHelper$initMusicFloatBallView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f209438d;
        e1Var.getClass();
        vh4 vh4Var = new vh4();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        vh4Var.f412525e = string;
        vh4Var.f412524d = 4;
        Intent intentV2 = e1Var.v2();
        intentV2.putExtra("key_mv_report_data", vh4Var.toByteArray());
        intentV2.putExtra("key_music_stop_or_complete", q0.f209506h);
        intentV2.putExtra("markTryListen", e1Var.f209446u);
        intentV2.addFlags(268435456);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xh1.m.b(context, intentV2, true);
        oq4.l.j(a3.f181960a, "mv", ".ui.MusicMvMainUI", intentV2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/music/model/GlobalMusicPlayerFloatBallHelper$initMusicFloatBallView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
