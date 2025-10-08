package ww3;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class d {
    public static Dialog a(Context context, View view) {
        SnsMethodCalculate.markStartTimeMs("showTipsDialog", "com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyCommentAlertUI");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.btx, (ViewGroup) null);
        String str = k2.l() ? "font_1.otf" : k2.m() ? "font_2.otf" : null;
        TextView textView = (TextView) viewInflate.findViewById(R.id.j7a);
        if (!x8.K0(str)) {
            textView.setTypeface(Typeface.createFromAsset(context.getAssets(), str));
        }
        if (!k2.j()) {
            textView.setTextSize(1, 10.0f);
        }
        qo.b bVar = new qo.b(context, R.style.f50314wd);
        bVar.setContentView(viewInflate);
        bVar.setTitle((CharSequence) null);
        bVar.setOnCancelListener(new a(bVar));
        ((TextView) viewInflate.findViewById(R.id.gso)).setOnClickListener(new b(bVar, view));
        View viewFindViewById = viewInflate.findViewById(R.id.oaa);
        int iD = j.d(context, 10.0f);
        x8.q(viewFindViewById, iD, iD, iD, iD);
        viewFindViewById.setOnClickListener(new c(bVar));
        bVar.show();
        SnsMethodCalculate.markEndTimeMs("showTipsDialog", "com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyCommentAlertUI");
        return bVar;
    }
}
