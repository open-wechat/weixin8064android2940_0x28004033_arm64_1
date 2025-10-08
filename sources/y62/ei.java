package y62;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ei implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f430538d;

    public ei(ti tiVar) {
        this.f430538d = tiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ti tiVar = this.f430538d;
        com.tencent.mm.sdk.platformtools.m2.j(tiVar.f431805m, "[delCustomText]", null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(tiVar.B3(), 1, false);
        View viewInflate = View.inflate(tiVar.B3(), R.layout.as5, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(tiVar.B3(), 12), com.tencent.mm.ui.lk.a(tiVar.B3(), 12), 0.0f, 0.0f);
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
        Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        button.setOnClickListener(new xh(tiVar, c0Var, i1Var));
        button2.setOnClickListener(new yh(i1Var));
        i1Var.f198453d = new zh(c0Var, tiVar);
        i1Var.f198461i = new ai(i1Var, roundedCornerFrameLayout);
        i1Var.e(true);
        i1Var.u();
        LiveBottomSheetPanel liveBottomSheetPanel = tiVar.f431808p;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
