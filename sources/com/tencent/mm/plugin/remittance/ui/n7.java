package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f148534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f148535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f148536g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148537h;

    public n7(MMEditText mMEditText, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.h0 h0Var, ArrayList arrayList, RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage) {
        this.f148533d = mMEditText;
        this.f148534e = c0Var;
        this.f148535f = h0Var;
        this.f148536g = arrayList;
        this.f148537h = remittanceRemarkInputHalfPage;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 123) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("userName");
                String stringExtra2 = intent.getStringExtra("telNumber");
                String stringExtra3 = intent.getStringExtra("proviceFirstStageName");
                String stringExtra4 = intent.getStringExtra("addressCitySecondStageName");
                String stringExtra5 = intent.getStringExtra("addressCountiesThirdStageName");
                String stringExtra6 = intent.getStringExtra("addressDetailInfo");
                StringBuilder sb6 = new StringBuilder();
                if (!(stringExtra == null || stringExtra.length() == 0)) {
                    sb6.append(stringExtra);
                }
                if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
                    sb6.append(stringExtra2);
                }
                if (!(sb6.length() == 0)) {
                    sb6.append(" ");
                }
                if (!(stringExtra3 == null || stringExtra3.length() == 0)) {
                    sb6.append(stringExtra3);
                }
                if (!(stringExtra4 == null || stringExtra4.length() == 0)) {
                    sb6.append(stringExtra4);
                }
                if (!(stringExtra5 == null || stringExtra5.length() == 0)) {
                    sb6.append(stringExtra5);
                }
                if (!(stringExtra6 == null || stringExtra6.length() == 0)) {
                    sb6.append(stringExtra6);
                }
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String string2 = this.f148533d.getText().toString();
                if (!(string2 == null || string2.length() == 0) && !wk5.i0.m(string2, ";", false, 2, null)) {
                    this.f148533d.getText().append((CharSequence) ";");
                    MMEditText mMEditText = this.f148533d;
                    mMEditText.setSelection(mMEditText.getText().length());
                }
                this.f148534e.f292771d = true;
                this.f148533d.m(string.concat(";"));
                this.f148535f.f292782d = ((String) this.f148535f.f292782d) + string;
                if (this.f148536g.isEmpty() || !kotlin.jvm.internal.o.b(ph5.n0.g0(this.f148536g), "2")) {
                    this.f148536g.add("2");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRemarkInputHalfPage", "cancel select address", null);
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            m7 m7Var = new m7(this.f148537h);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(m7Var, 100L, false);
        }
    }
}
