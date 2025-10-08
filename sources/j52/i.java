package j52;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.t {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f277037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(6);
        this.f277037d = lVar;
    }

    @Override // di5.t
    public Object I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) throws JSONException {
        Activity context = (Activity) obj;
        Intent intent = (Intent) obj2;
        int iIntValue = ((Number) obj3).intValue();
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) obj4;
        DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) obj5;
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj6;
        kotlin.jvm.internal.o.g(context, "context");
        m mVar = m.f277097a;
        mVar.c("154");
        mVar.e("room_live_start_create_finder", "154");
        boolean z16 = com.tencent.mm.sdk.platformtools.r4.M("tag_live_core").getBoolean("anchor_verify", false);
        String string = context.getString(R.string.dkf);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = z16 ? context.getString(R.string.dkd) : context.getString(R.string.dke);
        kotlin.jvm.internal.o.d(string2);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context);
        o3Var.i(R.layout.f44510sh);
        l lVar = this.f277037d;
        TextView textView = (TextView) o3Var.f198538g.findViewById(R.id.f40610cm3);
        TextView textView2 = (TextView) o3Var.f198538g.findViewById(R.id.f40609cm2);
        View viewFindViewById = o3Var.f198538g.findViewById(R.id.b5i);
        View viewFindViewById2 = o3Var.f198538g.findViewById(R.id.khs);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        kotlin.jvm.internal.o.d(textView2);
        sj.a(textView2);
        textView.setText(string);
        textView2.setText(string2);
        viewFindViewById.setOnClickListener(new f(onClickListener2, o3Var));
        viewFindViewById2.setOnClickListener(new g(intent, lVar, context, iIntValue, onClickListener, o3Var));
        o3Var.l(new h(onDismissListener));
        o3Var.A();
        return oh5.f0.f319900a;
    }
}
