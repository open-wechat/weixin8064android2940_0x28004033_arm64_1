package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCreateAccountResultEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public final class f9 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f126329d;

    /* renamed from: e, reason: collision with root package name */
    public String f126330e;

    /* renamed from: f, reason: collision with root package name */
    public String f126331f;

    /* renamed from: g, reason: collision with root package name */
    public String f126332g;

    /* renamed from: h, reason: collision with root package name */
    public int f126333h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.w2 f126334i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f126335m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126329d = "";
        this.f126330e = "";
        this.f126331f = "";
        this.f126332g = "";
        this.f126333h = 15;
    }

    public static final void B3(f9 f9Var, int i16) {
        f9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "sendEvent :" + i16, null);
        f9Var.f126335m = true;
        FinderCreateAccountResultEvent finderCreateAccountResultEvent = new FinderCreateAccountResultEvent();
        finderCreateAccountResultEvent.f51616g.f212296a = i16;
        finderCreateAccountResultEvent.e();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        if (getIntent().getIntExtra("create_account_style", 0) == 0) {
            Activity context = getContext();
            String stringExtra = getIntent().getStringExtra("param_extra_info");
            lf0.g gVar = (stringExtra == null || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) ? null : new lf0.g(stringExtra);
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "showCreateContactDialog", null);
            if (gVar != null) {
                lf0.g gVarB = gVar.b("tipsWording");
                if (gVarB == null) {
                    String strOptString = gVar.optString("tipsWording");
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                        gVarB = new lf0.g(strOptString);
                    }
                }
                if (gVarB != null) {
                    String strOptString2 = gVarB.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                    this.f126329d = strOptString2;
                    String strOptString3 = gVarB.optString("tip");
                    kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                    this.f126330e = strOptString3;
                    String strOptString4 = gVarB.optString("cancelWording");
                    kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                    this.f126331f = strOptString4;
                    String strOptString5 = gVarB.optString("confirmWording");
                    kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
                    this.f126332g = strOptString5;
                }
                this.f126333h = gVar.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            }
            if (this.f126330e.length() == 0) {
                String string = context.getResources().getString(R.string.cr5);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                this.f126330e = string;
            }
            if (this.f126331f.length() == 0) {
                String string2 = context.getResources().getString(R.string.f47247cr3);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                this.f126331f = string2;
            }
            if (this.f126332g.length() == 0) {
                String string3 = context.getResources().getString(R.string.f47248cr4);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                this.f126332g = string3;
            }
            com.tencent.mm.plugin.finder.view.w2 w2Var = this.f126334i;
            if (w2Var != null) {
                if (w2Var.e()) {
                    return;
                }
                w2Var.i();
                return;
            }
            com.tencent.mm.plugin.finder.view.w2 w2Var2 = new com.tencent.mm.plugin.finder.view.w2(context);
            this.f126334i = w2Var2;
            w2Var2.f(R.layout.akn);
            TextView textView = (TextView) w2Var2.f125216f.findViewById(R.id.e8l);
            if (textView != null) {
                if (this.f126329d.length() > 0) {
                    textView.setText(this.f126329d);
                    com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
            }
            TextView textView2 = (TextView) w2Var2.f125216f.findViewById(R.id.e8f);
            if (textView2 != null) {
                textView2.setText(this.f126330e);
                com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
            }
            TextView textView3 = (TextView) w2Var2.f125216f.findViewById(R.id.ei_);
            if (textView3 != null) {
                textView3.setText(this.f126331f);
                com.tencent.mm.ui.oj.o0(textView3.getPaint(), 0.8f);
                textView3.setOnClickListener(new c9(w2Var2));
            }
            TextView textView4 = (TextView) w2Var2.f125216f.findViewById(R.id.eia);
            if (textView4 != null) {
                textView4.setText(this.f126332g);
                com.tencent.mm.ui.oj.o0(textView4.getPaint(), 0.8f);
            }
            if (textView4 != null) {
                textView4.setOnClickListener(new d9(context, this, w2Var2));
            }
            w2Var2.f125225r = new e9(this);
            com.tencent.mm.plugin.finder.view.w2 w2Var3 = this.f126334i;
            if (w2Var3 != null) {
                w2Var3.i();
            }
        }
    }
}
