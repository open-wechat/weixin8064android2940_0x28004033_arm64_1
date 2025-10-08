package t42;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes2.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v5 f361093d;

    /* renamed from: e */
    public final /* synthetic */ View f361094e;

    /* renamed from: f */
    public final /* synthetic */ View f361095f;

    /* renamed from: g */
    public final /* synthetic */ View f361096g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(v5 v5Var, View view, View view2, View view3) {
        super(0);
        this.f361093d = v5Var;
        this.f361094e = view;
        this.f361095f = view2;
        this.f361096g = view3;
    }

    @Override // di5.a
    public Object invoke() {
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        View view = this.f361095f;
        v5 v5Var = this.f361093d;
        v5Var.getClass();
        View view2 = this.f361094e;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) view2.findViewById(R.id.eej);
        TextView textView = (TextView) view2.findViewById(R.id.edk);
        View viewFindViewById = view2.findViewById(R.id.pw4);
        View viewFindViewById2 = view2.findViewById(R.id.eet);
        View viewFindViewById3 = view2.findViewById(R.id.lte);
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = (RoundedCornerFrameLayout) view2.findViewById(R.id.eei);
        TextView textView2 = (TextView) view2.findViewById(R.id.edj);
        View viewFindViewById4 = view2.findViewById(R.id.edl);
        View viewFindViewById5 = view2.findViewById(R.id.ees);
        View viewFindViewById6 = view2.findViewById(R.id.ltf);
        Rect rect = new Rect();
        View view3 = this.f361096g;
        view3.getGlobalVisibleRect(rect);
        y42.l0 l0Var = v5Var.f12658g;
        if ((l0Var == null || (finderJumpInfo = l0Var.f429607a) == null || (native_info = finderJumpInfo.getNative_info()) == null || native_info.getNative_type() != 14) ? false : true) {
            View viewFindViewById7 = view2.findViewById(R.id.kfm);
            viewFindViewById7.animate().cancel();
            viewFindViewById7.animate().alpha(0.0f).setDuration(100L).start();
        }
        viewFindViewById5.animate().cancel();
        viewFindViewById5.animate().alpha(0.0f).setDuration(100L).start();
        b52.h.E(v5Var, view, view3, 0L, null, new c5(view3, view, viewFindViewById2), 12, null);
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout2);
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout);
        b52.h.E(v5Var, roundedCornerFrameLayout2, roundedCornerFrameLayout, 0L, null, null, 28, null);
        kotlin.jvm.internal.o.d(textView2);
        kotlin.jvm.internal.o.d(textView);
        b52.h.E(v5Var, textView2, textView, 0L, null, null, 28, null);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        kotlin.jvm.internal.o.d(viewFindViewById);
        b52.h.E(v5Var, viewFindViewById4, viewFindViewById, 0L, null, null, 28, null);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        b52.h.E(v5Var, viewFindViewById5, viewFindViewById2, 0L, null, null, 28, null);
        kotlin.jvm.internal.o.d(viewFindViewById6);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        b52.h.E(v5Var, viewFindViewById6, viewFindViewById3, 0L, null, null, 28, null);
        return oh5.f0.f319900a;
    }
}
