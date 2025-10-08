package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import fk2.w2;
import java.util.Iterator;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public class a extends b22.d {
    public String B;
    public long C;
    public String D;
    public String E;
    public String F;
    public JSONObject G;
    public al2 H;
    public final int I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.B = "";
        this.C = kc.c();
        this.D = np2.c.e(activity) + '-' + this.C;
        this.E = "";
        this.F = "";
        this.G = new JSONObject();
        this.I = -1;
    }

    @Override // b22.d, b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        LinearLayout linearLayout = this.f11247n;
        if (linearLayout != null) {
            w12.g.d(w12.g.f388338a, getActivity(), linearLayout, "activity_more", 0, 8, null);
        }
    }

    @Override // b22.q
    public void F3(com.tencent.mm.protobuf.f fVar) {
        sw0 sw0Var;
        FinderContact finderContact;
        vr2 vr2Var = (vr2) fVar;
        super.F3(vr2Var);
        String username = (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null) ? null : finderContact.getUsername();
        if (username == null) {
            username = "";
        }
        this.B = username;
    }

    @Override // b22.d
    public z12.g L3() {
        return new e22.i((vr2) this.f11289d, getActivity());
    }

    @Override // b22.d
    public String M3() {
        sw0 sw0Var;
        vr2 vr2Var = (vr2) this.f11289d;
        String string = (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? null : sw0Var.getString(2);
        return string == null ? "" : string;
    }

    @Override // b22.d, b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("start_time", -1L);
        String stringExtra = getIntent().getStringExtra("vst_id");
        if (longExtra > 0) {
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            this.C = longExtra;
            this.D = stringExtra;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() throws JSONException {
        super.onStop();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.H = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        this.F = ah0.v.t(getIntent().getLongExtra("key_feed_report_id", -1L));
        String stringExtra = getIntent().getStringExtra("key_activity_profile_src_type");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_extra_report_info");
        String str = stringExtra2 != null ? stringExtra2 : "";
        int intExtra = getIntent().getIntExtra("key_enter_scene", 0);
        if (kotlin.jvm.internal.o.b(this.E, "1")) {
            this.G.put("src_type", this.E).put("vst_id", this.D).put("src_ext_info", new JSONObject().put("feedid", this.F));
        } else if (kotlin.jvm.internal.o.b(this.E, "2")) {
            this.G.put("src_type", this.E).put("vst_id", this.D).put("src_ext_info", new JSONObject().put("finderusername", this.B));
        } else {
            this.G.put("src_type", this.E).put("vst_id", this.D);
        }
        if (intExtra == 15) {
            this.G = new JSONObject(str);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        JSONObject jSONObject = ((o) d05.z.f207384a.a(activity).a(o.class)).X;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.G.put(next, jSONObject.opt(next));
            }
        }
        int i16 = this.I;
        if (i16 != -1) {
            this.G.put("activity_entry_type", i16);
        }
        w2 w2Var = w2.f230675a;
        w2Var.a(getContext(), this.G, true, 0L, this.C, this.H);
        this.G = new JSONObject();
        if (kotlin.jvm.internal.o.b(this.E, "1")) {
            this.G.put("src_type", this.E).put("vst_id", this.D).put("src_ext_info", new JSONObject().put("feedid", this.F));
        } else if (kotlin.jvm.internal.o.b(this.E, "2")) {
            this.G.put("src_type", this.E).put("vst_id", this.D).put("src_ext_info", new JSONObject().put("finderusername", this.B));
        } else {
            this.G.put("src_type", this.E).put("vst_id", this.D);
        }
        if (intExtra == 15) {
            this.G = new JSONObject(str);
        }
        if (i16 != -1) {
            this.G.put("activity_entry_type", i16);
        }
        w2Var.a(getContext(), this.G, false, kc.c() - this.C, -1L, this.H);
    }
}
