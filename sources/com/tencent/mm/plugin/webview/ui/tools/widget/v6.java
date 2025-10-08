package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.AuthorizeItemListView;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class v6 {

    /* renamed from: a */
    public String f177412a;

    /* renamed from: b */
    public String f177413b = "";

    /* renamed from: c */
    public AuthorizeItemListView f177414c;

    /* renamed from: d */
    public LinearLayout f177415d;

    /* renamed from: e */
    public final Context f177416e;

    public v6(Context context) {
        this.f177416e = context;
    }

    public boolean a(LinkedList linkedList, String str, String str2, String str3, r6 r6Var) throws Throwable {
        this.f177413b = str;
        this.f177412a = str2;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeDialog", "scopeInfoList is empty or null", null);
            return false;
        }
        com.tencent.mm.ui.widget.dialog.h2 h2Var = new com.tencent.mm.ui.widget.dialog.h2(this.f177416e, R.style.wf);
        LinearLayout linearLayout = (LinearLayout) ((LayoutInflater) this.f177416e.getSystemService("layout_inflater")).inflate(R.layout.iu, (ViewGroup) null);
        TextView textView = (TextView) linearLayout.findViewById(R.id.pjg);
        if (!x8.K0(str3)) {
            textView.setText(str3);
        }
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.a17);
        y3.i iVar = new y3.i(com.tencent.mm.sdk.platformtools.a3.f181964e, ao.b.decodeResource(com.tencent.mm.sdk.platformtools.a3.f181964e, R.raw.default_avatar, null));
        iVar.b(true);
        if (imageView != null) {
            wt0.d0.f417016a.b(imageView, this.f177412a, iVar, new wt0.n0());
        }
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.a1p);
        if (this.f177413b == null) {
            this.f177413b = "";
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f177416e;
        String string = context.getString(R.string.ghf, this.f177413b);
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        this.f177414c = (AuthorizeItemListView) linearLayout.findViewById(R.id.a81);
        this.f177414c.setAdapter((ListAdapter) new u6(this, linkedList));
        if (linkedList.size() > 5) {
            this.f177414c.f185631d = linkedList.size();
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.a8b);
            this.f177415d = linearLayout2;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
            layoutParams.height = this.f177416e.getResources().getDimensionPixelSize(R.dimen.a4b);
            this.f177415d.setLayoutParams(layoutParams);
        }
        ((Button) linearLayout.findViewById(R.id.ioc)).setOnClickListener(new n6(this, linkedList, r6Var, h2Var));
        ((Button) linearLayout.findViewById(R.id.ipb)).setOnClickListener(new o6(this, linkedList, r6Var, h2Var));
        h2Var.setCanceledOnTouchOutside(false);
        h2Var.setOnDismissListener(new p6(this));
        h2Var.setOnCancelListener(new q6(this, r6Var));
        h2Var.setContentView(linearLayout);
        try {
            h2Var.show();
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeDialog", "dialog show failed %s", e16.getMessage());
            return false;
        }
    }
}
