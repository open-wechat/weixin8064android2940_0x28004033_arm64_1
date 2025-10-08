package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCreateAccountResultEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.security.NoSuchAlgorithmException;
import wq4.kv0;

/* loaded from: classes9.dex */
public final class g9 extends s5 {

    /* renamed from: i */
    public final String f126435i;

    /* renamed from: m */
    public final int f126436m;

    /* renamed from: n */
    public String f126437n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126435i = "Finder.FinderCreateAccountHalfScreenUIC";
        this.f126436m = 20002;
        this.f126437n = "";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public int B3() {
        return this.f126436m;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void D3() throws NoSuchAlgorithmException {
        View view;
        if (getIntent().getIntExtra("create_account_style", 0) == 1) {
            if (!(this.f127731f.length() == 0)) {
                Activity context = getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = getContext().getString(R.string.m7n);
                b4Var.c();
                N3(4);
                return;
            }
            String stringExtra = getIntent().getStringExtra("param_extra_info");
            TextView textView = null;
            lf0.g gVar = (stringExtra == null || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) ? null : new lf0.g(stringExtra);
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
                    this.f126437n = strOptString2;
                }
            }
            super.D3();
            if (this.f126437n.length() > 0) {
                com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f127729d;
                if (v1Var != null && (view = v1Var.f198618f) != null) {
                    textView = (TextView) view.findViewById(R.id.ebe);
                }
                if (textView != null) {
                    textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.m9n, this.f126437n));
                }
            }
            I3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void E3() {
        N3(2);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void F3() {
        N3(1);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void G3() {
        Activity context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = getContext().getString(R.string.m7m);
        b4Var.c();
        N3(5);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void J3(kv0 kv0Var) throws Resources.NotFoundException {
        super.J3(kv0Var);
        Activity context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = getContext().getString(R.string.m7m);
        b4Var.c();
        N3(5);
    }

    public final void N3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f126435i, "sendEvent :" + i16, null);
        FinderCreateAccountResultEvent finderCreateAccountResultEvent = new FinderCreateAccountResultEvent();
        finderCreateAccountResultEvent.f51616g.f212296a = i16;
        finderCreateAccountResultEvent.e();
        if (getActivity().isFinishing()) {
            return;
        }
        getActivity().finish();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != this.f126436m || i17 == 1) {
            return;
        }
        getActivity().finish();
    }
}
