package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class x4 {
    public static Dialog a(Context context, ECardInfo eCardInfo, int i16) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d6w, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.close_icon);
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 50.0f);
        com.tencent.mm.sdk.platformtools.x8.q(imageView, iD, iD, iD, iD);
        TextView textView = (TextView) viewInflate.findViewById(R.id.j96);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.j90);
        Button button = (Button) viewInflate.findViewById(R.id.otp);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.j8x);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.btf);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.btm);
        textView.setText(eCardInfo.f169606p);
        if (com.tencent.mm.sdk.platformtools.x8.K0(eCardInfo.f169613w)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(eCardInfo.f169613w);
            textView2.setVisibility(0);
        }
        int length = eCardInfo.f169610t.length();
        int length2 = (eCardInfo.f169610t + eCardInfo.f169611u).length();
        SpannableString spannableString = new SpannableString(eCardInfo.f169610t + eCardInfo.f169611u);
        spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aa4)), length, length2, 33);
        if (com.tencent.mm.sdk.platformtools.x8.J0(spannableString)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(spannableString);
            textView3.setOnClickListener(new s4(eCardInfo, context, i16));
        }
        qo.b bVar = new qo.b(context, R.style.wd);
        bVar.setContentView(viewInflate);
        bVar.setTitle((CharSequence) null);
        bVar.setOnCancelListener(new t4(bVar));
        imageView.setOnClickListener(new u4(bVar));
        button.setOnClickListener(new v4(eCardInfo, context, bVar));
        if (eCardInfo.f169599f == 1) {
            checkBox.setOnCheckedChangeListener(new w4(button));
            if (eCardInfo.f169600g == 1) {
                checkBox.setChecked(true);
            } else {
                checkBox.setChecked(false);
                button.setEnabled(false);
                button.setClickable(false);
            }
        } else {
            checkBox.setVisibility(8);
        }
        int length3 = eCardInfo.f169601h.length();
        int length4 = (eCardInfo.f169601h + eCardInfo.f169602i).length();
        SpannableString spannableString2 = new SpannableString(eCardInfo.f169601h + eCardInfo.f169602i);
        spannableString2.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aa4)), length3, length4, 33);
        textView4.setText(spannableString2);
        textView4.setOnClickListener(new n4(eCardInfo, context));
        bVar.show();
        tw4.e1.a(context, bVar);
        return bVar;
    }

    public static void b(Context context) {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d8i, (ViewGroup) null, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.pr0);
        TextView textView = (TextView) viewInflate.findViewById(R.id.pr1);
        imageView.setImageResource(R.drawable.ci2);
        textView.setText(R.string.gr8);
        aVar.B = true;
        aVar.A = false;
        aVar.L = viewInflate;
        aVar.f198315a = c05.b.a(context).getString(R.string.l07);
        aVar.f198338v = c05.b.a(context).getString(R.string.l_e);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }

    public static Dialog c(Context context, String str, String str2, List list, String str3, int i16, String str4, String str5, String str6, String str7) throws Exception {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d6u, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.close_icon);
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 15.0f);
        com.tencent.mm.sdk.platformtools.x8.q(imageView, iD, iD, iD, iD);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.j96);
        TextView textView = (TextView) viewInflate.findViewById(R.id.j94);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.j95);
        Button button = (Button) viewInflate.findViewById(R.id.otp);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.j8x);
        mMNeat7extView.getPaint().setFakeBoldText(true);
        mMNeat7extView.b(str);
        textView.setText(str2);
        linearLayout.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str8 = (String) it.next();
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.d6v, (ViewGroup) null);
            ((TextView) viewInflate2.findViewById(R.id.po7)).setText(str8);
            linearLayout.addView(viewInflate2);
        }
        button.setText(str3);
        if (i16 > 0) {
            int length = str4.length();
            int length2 = (str4 + str5).length();
            SpannableString spannableString = new SpannableString(str4 + str5);
            spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aa4)), length, length2, 33);
            textView2.setText(spannableString);
        } else {
            textView2.setText("");
        }
        textView2.setOnClickListener(new o4(str6, context));
        qo.b bVar = new qo.b(context, R.style.wd);
        bVar.setContentView(viewInflate);
        bVar.setTitle((CharSequence) null);
        bVar.setOnCancelListener(new p4(bVar));
        imageView.setOnClickListener(new q4(bVar));
        button.setOnClickListener(new r4(str7, context, bVar));
        bVar.show();
        Window window = bVar.getWindow();
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
        window.getDecorView().setPadding(iB, 0, iB, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
        return bVar;
    }
}
