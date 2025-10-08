package ie2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.fd;
import wq4.td1;

/* loaded from: classes.dex */
public final class u implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269588a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269589b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269588a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269589b = (TextView) viewFindViewById2;
        StringBuilder sb6 = new StringBuilder("show MMFinder_LiveAppMsg_Type_ReserveOrDownloadGame ");
        Object objB = liveMsg.B();
        if (objB == null) {
            objB = "";
        }
        sb6.append(ah0.b0.g(objB));
        m2.j("LiveGameReserveOrDownloadBulletItem", sb6.toString(), null);
        Object objB2 = liveMsg.B();
        td1 td1Var = objB2 instanceof td1 ? (td1) objB2 : null;
        if (td1Var != null) {
            TextView textView = this.f269589b;
            if (textView == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView.setText(td1Var.getString(0) + td1Var.getString(1));
        }
        TextView textView2 = this.f269589b;
        if (textView2 != null) {
            textView2.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
            return rootView;
        }
        kotlin.jvm.internal.o.o("bulletContentTv");
        throw null;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dqx;
    }
}
