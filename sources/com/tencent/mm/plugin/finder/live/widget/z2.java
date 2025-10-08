package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f113749a;

    /* renamed from: b, reason: collision with root package name */
    public final el0 f113750b;

    /* renamed from: c, reason: collision with root package name */
    public final View f113751c;

    /* renamed from: d, reason: collision with root package name */
    public final View f113752d;

    /* renamed from: e, reason: collision with root package name */
    public final View f113753e;

    /* renamed from: f, reason: collision with root package name */
    public final View f113754f;

    /* renamed from: g, reason: collision with root package name */
    public y00.i0 f113755g;

    /* renamed from: h, reason: collision with root package name */
    public FinderObject f113756h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f113757i;

    public z2(ViewGroup root, el0 plugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f113749a = root;
        this.f113750b = plugin;
        View viewFindViewById = root.findViewById(R.id.f41281fe4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113751c = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.fur);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f113752d = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.rok);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113753e = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.t2u);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113754f = viewFindViewById4;
    }

    public static final void a(rv1 rv1Var, TextView textView, z2 z2Var) throws Resources.NotFoundException {
        if (rv1Var.getInteger(1) == 1) {
            textView.setText(z2Var.f113749a.getContext().getResources().getString(R.string.cs6));
            ViewGroup viewGroup = z2Var.f113749a;
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_7));
            textView.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.a_5));
            return;
        }
        textView.setText(z2Var.f113749a.getContext().getResources().getString(R.string.cs7));
        ViewGroup viewGroup2 = z2Var.f113749a;
        textView.setTextColor(viewGroup2.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        textView.setBackground(viewGroup2.getContext().getResources().getDrawable(R.drawable.f38486zz));
    }

    public final void b(FinderObject finderObject, yc2.u1 u1Var, JSONObject jSONObject) throws JSONException {
        z2 z2Var;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
            z2Var = this;
        } else {
            z2Var = this;
            jSONObject2 = jSONObject;
        }
        jSONObject2.put("liveid", ah0.v.t(z2Var.f113750b.X().f355588m.getLong(0)));
        jSONObject2.put("exposeType", 1);
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterNextLiveInfoWidget", "abel end page log, 21053, action=" + u1Var.f434604d + ", extra=" + string, null);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String username = finderObject.getUsername();
        String strValueOf = String.valueOf(finderObject.getRefObjectId());
        long refObjectId = finderObject.getRefObjectId();
        jp1 liveInfo = finderObject.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        yc2.m1 m1Var = yc2.m1.f434097d;
        jp1 liveInfo2 = finderObject.getLiveInfo();
        int integer = liveInfo2 != null ? liveInfo2.getInteger(1) : -1;
        String nickname = finderObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        ((f12.a1) qaVar).aa(new yc2.d0(null, username, 0, strValueOf, refObjectId, j16, u1Var, "temp_30", integer, nickname, yc2.c0.f433766f, false, false, 0, null, null, string, null, 1L, null, 0, 0L, 0, null, null, null, 66777088, null));
    }

    public final void c(int i16) {
        ViewGroup viewGroup = this.f113749a;
        viewGroup.setVisibility(i16);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(wq4.rv1 r48, com.tencent.mm.protocal.protobuf.FinderObject r49, boolean r50, wq4.a21 r51, wq4.rk4 r52) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.z2.d(wq4.rv1, com.tencent.mm.protocal.protobuf.FinderObject, boolean, wq4.a21, wq4.rk4):boolean");
    }
}
