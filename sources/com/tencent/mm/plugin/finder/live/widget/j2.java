package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class j2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f112145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f112146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f112147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z2 f112148g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f112149h;

    public j2(rv1 rv1Var, String str, FinderObject finderObject, z2 z2Var, TextView textView) {
        this.f112145d = rv1Var;
        this.f112146e = str;
        this.f112147f = finderObject;
        this.f112148g = z2Var;
        this.f112149h = textView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        jp1 liveInfo;
        if (menuItem.getItemId() == 4) {
            rv1 rv1Var = this.f112145d;
            rv1Var.set(1, 1);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0 w0Var = (y00.w0) mVarC;
            yc2.n4 n4Var = yc2.n4.f434174g;
            String str = this.f112146e;
            FinderObject finderObject = this.f112147f;
            long j16 = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
            yc2.m1 m1Var = yc2.m1.f434097d;
            String string = rv1Var.getString(3);
            if (string == null) {
                string = "";
            }
            String string2 = rv1Var.getString(4);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notice_type", 1);
            y00.w0.f4(w0Var, n4Var, str, j16, 0, "temp_30", null, null, null, null, string, null, string2, jSONObject.toString(), 0L, 0, null, 58848, null);
            String str2 = this.f112146e;
            z2 z2Var = this.f112148g;
            rv1 rv1Var2 = this.f112145d;
            k2.a(str2, z2Var, rv1Var2, this.f112149h, rv1Var2, 2);
            z2 z2Var2 = this.f112148g;
            tw4.u7.i(z2Var2.f113749a.getContext(), z2Var2.f113749a.getContext().getString(R.string.cn8), R.raw.icons_filled_done);
        }
    }
}
