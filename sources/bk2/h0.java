package bk2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.d2;
import dz0.na;
import dz0.pa;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import tw4.t4;
import wq4.it1;
import wq4.ms0;
import yc2.f3;

/* loaded from: classes.dex */
public final class h0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.i1 f16708d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f16709e;

    /* renamed from: f, reason: collision with root package name */
    public final tb2.e f16710f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.view.k0 f16711g;

    public h0(com.tencent.mm.ui.widget.dialog.i1 i1Var, Context context, tb2.e buContext, com.tencent.mm.plugin.finder.live.view.k0 basePluginLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(basePluginLayout, "basePluginLayout");
        this.f16708d = i1Var;
        this.f16709e = context;
        this.f16710f = buContext;
        this.f16711g = basePluginLayout;
    }

    public final void a(boolean z16, boolean z17) {
        Context context = this.f16709e;
        r3 r3VarG = r3.g(context, context.getString(R.string.f46576zq), false, 3, null);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 0);
        it1 it1Var = new it1();
        it1Var.set(0, Integer.valueOf(z16 ? 1 : 0));
        if (!z16) {
            it1Var.set(1, Integer.valueOf(z17 ? 1 : 0));
        }
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(it1Var.toByteArray()));
        tb2.e eVar = this.f16710f;
        ah0.v.S(new rb2.f1(((dk2.j) eVar.a(dk2.j.class)).B3(), ((dk2.j) eVar.a(dk2.j.class)).D3(), 1, ms0Var).j(), new g0(r3VarG, z17, this, z16));
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Integer num;
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        com.tencent.mm.ui.widget.dialog.i1 i1Var2;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        yc2.x0 x0Var = yc2.x0.f434680a;
        Context context = this.f16709e;
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.f16708d;
        tb2.e eVar = this.f16710f;
        if (numValueOf == null) {
            i1Var = i1Var3;
            num = numValueOf;
        } else {
            num = numValueOf;
            if (numValueOf.intValue() == 1) {
                FinderObject finderObject = ((zd2.v0) eVar.a(zd2.v0.class)).f444180m;
                if (finderObject != null) {
                    i1Var2 = i1Var3;
                    FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16384);
                    finderItemA.setEcSource(((zd2.v0) eVar.a(zd2.v0.class)).S2);
                    bv4.m mVarC = bv4.n0.c(na.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    na.E2((na) mVarC, (AppCompatActivity) context, finderItemA, null, 0, null, 28, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("object_id", ah0.v.t(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
                    jSONObject.put("share_des", "chat");
                    x0Var.a(jSONObject);
                    qa qaVar = (qa) bv4.n0.c(qa.class);
                    f3[] f3VarArr = f3.f433863d;
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    ((yc2.h0) qaVar).sd("share_record_duration", string);
                } else {
                    i1Var2 = i1Var3;
                }
                if (i1Var2 != null) {
                    i1Var2.t();
                }
            }
            i1Var = i1Var3;
        }
        if (num != null && num.intValue() == 2) {
            FinderObject finderObject2 = ((zd2.v0) eVar.a(zd2.v0.class)).f444180m;
            if (finderObject2 != null) {
                FinderItem finderItemA2 = FinderItem.Companion.a(finderObject2, 16384);
                finderItemA2.setEcSource(((zd2.v0) eVar.a(zd2.v0.class)).S2);
                bv4.m mVarC2 = bv4.n0.c(na.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                na.c4((na) mVarC2, (AppCompatActivity) context, new sf2.f1(finderItemA2), null, 0, 0, 28, null);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("object_id", ah0.v.t(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
                jSONObject2.put("share_des", "moment");
                x0Var.a(jSONObject2);
                qa qaVar2 = (qa) bv4.n0.c(qa.class);
                f3[] f3VarArr2 = f3.f433863d;
                String string2 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                ((yc2.h0) qaVar2).sd("share_record_duration", string2);
            }
            if (i1Var != null) {
                i1Var.t();
            }
        } else {
            if (num == null || num.intValue() != 4) {
                if (num != null && num.intValue() == 9) {
                    ld2.u.o(this.f16711g, null, null, new d0(this, null), 3, null);
                    return;
                }
                if (num == null || num.intValue() != 8) {
                    if (num != null && num.intValue() == 6) {
                        a(true, false);
                        if (i1Var != null) {
                            i1Var.t();
                            return;
                        }
                        return;
                    }
                    if (num != null && num.intValue() == 7) {
                        a(false, false);
                        if (i1Var != null) {
                            i1Var.t();
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var4 = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
                i1Var4.s(true);
                kotlin.jvm.internal.o.g(context, "context");
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45302by3, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
                textView.setGravity(17);
                textView.setText(zd2.g0.D3((zd2.g0) eVar.a(zd2.g0.class), null, 1, null) ? context.getResources().getString(R.string.eaj) : context.getResources().getString(R.string.eai));
                textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_3));
                textView.setTextSize(1, 14.0f);
                i1Var4.r(viewInflate, false);
                i1Var4.f198461i = new e0(this);
                i1Var4.f198469q = new f0(this);
                if (i1Var != null) {
                    i1Var.t();
                }
                i1Var4.u();
                return;
            }
            pa paVar = (pa) bv4.n0.c(pa.class);
            long jB3 = ((dk2.j) eVar.a(dk2.j.class)).B3();
            String strA3 = ((dk2.j) eVar.a(dk2.j.class)).A3();
            ((d2) paVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            m2.j("FinderExposeLogic", "liveRepalyExpose liveId:" + jB3 + ",exposeUrl:https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=80,username:" + strA3 + ",commentSeq:null", null);
            Intent intent = new Intent();
            intent.putExtra("showShare", false);
            String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=80", Arrays.copyOf(new Object[]{62, Long.valueOf(jB3), strA3, ""}, 4));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent.putExtra("rawUrl", str);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            if (i1Var != null) {
                i1Var.t();
            }
        }
    }
}
