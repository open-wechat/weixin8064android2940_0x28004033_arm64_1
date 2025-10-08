package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class xy {

    /* renamed from: f */
    public static final ry f113660f = new ry(null);

    /* renamed from: a */
    public final Context f113661a;

    /* renamed from: b */
    public final oh5.g f113662b;

    /* renamed from: c */
    public tb2.e f113663c;

    /* renamed from: d */
    public vh0.r f113664d;

    /* renamed from: e */
    public boolean f113665e;

    public xy(Context context, tb2.e buContext) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f113661a = context;
        this.f113662b = oh5.h.a(wy.f113579d);
        this.f113663c = buContext;
    }

    public final void a(boolean z16) throws JSONException {
        vh0.i iVar;
        vh0.g gVar;
        StringBuilder sb6 = new StringBuilder("resolutionChange result:");
        sb6.append(z16);
        sb6.append(",modifyVideoDefinition:");
        sb6.append(this.f113665e);
        sb6.append(",showLevel:");
        vh0.r rVar = this.f113664d;
        sb6.append(rVar != null ? Integer.valueOf(rVar.f381743b) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVideoDefinitionWidget", sb6.toString(), null);
        if (this.f113665e) {
            int iA = 0;
            this.f113665e = false;
            if (z16) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                vh0.r rVar2 = this.f113664d;
                int i16 = rVar2 != null ? rVar2.f381743b : 0;
                tb2.e eVar = this.f113663c;
                if (eVar != null && (iVar = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s) != null && (gVar = iVar.f381704b) != null) {
                    iA = gVar.a();
                }
                p0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from_birate", i16);
                jSONObject.put("to_birate", iA);
                yc2.p0.Ma(p0Var, yc2.q3.P, null, 0L, jSONObject.toString(), null, null, null, null, 244, null);
            }
            if (((Boolean) ((oh5.n) this.f113662b).getValue()).booleanValue()) {
                Context context = this.f113661a;
                if (z16) {
                    tw4.u7.h(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egw));
                } else {
                    tw4.u7.g(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r18, int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.xy.b(boolean, int):void");
    }
}
