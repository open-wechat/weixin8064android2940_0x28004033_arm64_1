package com.tencent.mm.plugin.finder.assist;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pe;
import com.tencent.mm.plugin.finder.viewmodel.component.ue;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f97247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f97249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f97250g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f97251h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f97252i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f97253m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f97254n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97255o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(AppCompatActivity appCompatActivity, c75.s0 s0Var, FinderObject finderObject, String str, boolean z16, String str2, int i16, di5.l lVar, BaseFinderFeed baseFinderFeed) {
        super(2);
        this.f97247d = appCompatActivity;
        this.f97248e = s0Var;
        this.f97249f = finderObject;
        this.f97250g = str;
        this.f97251h = z16;
        this.f97252i = str2;
        this.f97253m = i16;
        this.f97254n = lVar;
        this.f97255o = baseFinderFeed;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        c75.s0 s0Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        if (zBooleanValue) {
            AppCompatActivity appCompatActivity = this.f97247d;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ue ueVar = (ue) d05.z.f207384a.a((MMActivity) appCompatActivity).a(ue.class);
            ueVar.getClass();
            if (pe.f127384i && iIntValue == 1 && (s0Var = this.f97248e) != null) {
                TextView textView = (TextView) s0Var.n(R.id.mnj);
                WeImageView weImageView = (WeImageView) s0Var.n(R.id.f42958m51);
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                }
                if (textView != null) {
                    textView.setText(ueVar.getContext().getResources().getString(R.string.f2c));
                }
                if (textView != null) {
                    textView.setTextColor(ueVar.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                }
            }
            long id6 = this.f97249f.getId();
            int i16 = this.f97253m;
            String reportJson = this.f97252i;
            kotlin.jvm.internal.o.g(reportJson, "reportJson");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("feedid", ah0.v.t(id6));
                if (this.f97251h) {
                    jSONObject.put("entrance", 1);
                } else {
                    jSONObject.put("entrance", 2);
                }
                if (pe.f127384i) {
                    jSONObject.put("feed_source", 1);
                } else {
                    jSONObject.put("feed_source", 0);
                }
                jSONObject.put("set_type", iIntValue);
                String str = this.f97250g;
                if (str != null) {
                    if (str.length() > 0) {
                        jSONObject.put("songid", str);
                    }
                }
                if (reportJson.length() > 0) {
                    jSONObject.put("bell_info", reportJson);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("intab", i16);
                    jSONObject.put("video_pos_info", jSONObject2.toString());
                }
            } catch (JSONException unused) {
            }
            fk2.p5 p5Var = fk2.p5.f230556a;
            boolean z16 = appCompatActivity instanceof MMFragmentActivity;
            jz jzVar = z16 ? (jz) d05.z.f207384a.a(appCompatActivity).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "set_song_success", 1, jSONObject, false, 16, null);
            jz jzVar2 = z16 ? (jz) d05.z.f207384a.a(appCompatActivity).a(jz.class) : null;
            if (jzVar2 != null) {
                fk2.i0.f230361a.b(jzVar2.J3(), this.f97255o, 45);
            }
        }
        this.f97254n.invoke(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
