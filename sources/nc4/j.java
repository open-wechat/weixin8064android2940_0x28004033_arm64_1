package nc4;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.xeffect.effect.EffectManager;
import iw1.c0;
import iw1.e0;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import rg0.j1;
import wq4.c40;
import wq4.t95;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class j extends qr4.b {

    /* renamed from: b, reason: collision with root package name */
    public final ei3.r f309949b;

    /* renamed from: c, reason: collision with root package name */
    public final fn0.b f309950c;

    /* renamed from: d, reason: collision with root package name */
    public final RecordConfigProvider f309951d;

    /* renamed from: e, reason: collision with root package name */
    public jc4.a f309952e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f309953f;

    /* renamed from: g, reason: collision with root package name */
    public final cj3.f f309954g;

    /* renamed from: h, reason: collision with root package name */
    public final jc4.x f309955h;

    /* renamed from: i, reason: collision with root package name */
    public final ei3.s f309956i;

    public j(ei3.r encode, fn0.b bVar, RecordConfigProvider recordConfigProvider, jc4.a aVar, Context context, cj3.f fVar, jc4.x xVar, ei3.s editConfig) {
        kotlin.jvm.internal.o.g(encode, "encode");
        kotlin.jvm.internal.o.g(editConfig, "editConfig");
        this.f309949b = encode;
        this.f309950c = bVar;
        this.f309951d = recordConfigProvider;
        this.f309952e = aVar;
        this.f309953f = context;
        this.f309954g = fVar;
        this.f309955h = xVar;
        this.f309956i = editConfig;
    }

    public static final void f(j jVar, boolean z16, boolean z17, String str, int i16, ei3.r rVar, int i17, RecordConfigProvider recordConfigProvider, jc4.x xVar, ei3.s sVar, String str2, di5.p pVar) {
        boolean z18;
        um0.q qVarA;
        jVar.getClass();
        c40 c40VarF = r.f309981a.f(recordConfigProvider, sVar, xVar, z16, z17, str, i16);
        if (c40VarF == null) {
            pVar.invoke(Boolean.FALSE, 1009);
            return;
        }
        kk3.k.f290941a.d(j1.u().h() + "mediaOpt/remux/tempVideo/");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "mediaOpt/remux/tempVideo/");
        sb6.append("sns_");
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        m2.j("MicroMsg.VideoBackgroundRemuxChain", "create dir:" + string + " result:" + w6.v(string), null);
        LinkedList tracks = c40VarF.f396126d;
        kotlin.jvm.internal.o.f(tracks, "tracks");
        Iterator it = tracks.iterator();
        while (true) {
            z18 = false;
            if (!it.hasNext()) {
                break;
            }
            wa6 wa6Var = (wa6) it.next();
            z7 z7VarA = z7.a(wa6Var.f413244d);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            kotlin.jvm.internal.o.f(strSubstring, "getName(...)");
            String str4 = string + '/' + strSubstring;
            w6.c(wa6Var.f413244d, str4);
            m2.j("MicroMsg.VideoBackgroundRemuxChain", "file copy form:" + wa6Var.f413244d + " to:" + str4, null);
            wa6Var.f413244d = str4;
            if (xVar != null) {
                t95 cropRect = wa6Var.f413255r.f414946e;
                kotlin.jvm.internal.o.f(cropRect, "cropRect");
                Rect rect = xVar.f279242i;
                com.tencent.mm.plugin.vlog.model.x.g(rect, cropRect);
                t95 contentRect = wa6Var.f413255r.f414948g;
                kotlin.jvm.internal.o.f(contentRect, "contentRect");
                com.tencent.mm.plugin.vlog.model.x.g(rect, contentRect);
            }
        }
        h0 h0Var = new h0();
        h0 h0Var2 = new h0();
        try {
            h0Var.f292782d = c40VarF.toByteArray();
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
            recordConfigProvider.f146462n.writeToParcel(parcelObtain, 0);
            h0Var2.f292782d = parcelObtain.marshall();
            parcelObtain.recycle();
            a aVar = new a(pVar);
            gk3.c cVarE = com.tencent.mm.plugin.vlog.model.x.e(c40VarF);
            EffectManager effectManager = new EffectManager();
            ((gk3.f) cVarE).e();
            h1 h1VarD = com.tencent.mm.plugin.vlog.model.x.d(c40VarF, effectManager);
            h1VarD.p(cVarE);
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_finder_post_hdr_cover_color_correct, 1) == 1) {
                Iterator it5 = h1VarD.f165526c.iterator();
                while (it5.hasNext()) {
                    i1 i1Var = (i1) it5.next();
                    if (i1Var.f165546b == 2 && (qVarA = um0.r.f374280a.a(i1Var.f165545a)) != null) {
                        h1VarD.b(qVarA.f374277b, qVarA.f374278c, qVarA.f374279d);
                    }
                }
            }
            h1VarD.l(c40VarF.f396131i.f397055e, new i(cVarE, effectManager, recordConfigProvider, aVar, c40VarF, jVar));
            Bundle bundle = recordConfigProvider.M;
            if (bundle != null && bundle.getBoolean("key_save_composition_info")) {
                z18 = true;
            }
            if (z18) {
                gi3.e.f247261c.f247263b.putByteArray("key_composition_info", c40VarF.toByteArray());
            }
            kotlinx.coroutines.l.d(y0.b(), null, null, new b(str2, recordConfigProvider, i16, i17, str, jVar, rVar, h0Var, h0Var2, c40VarF, null), 3, null);
        } catch (IOException unused) {
            m2.e("MicroMsg.VideoBackgroundRemuxChain", "parse byte error", null);
            pVar.invoke(Boolean.FALSE, 1009);
        }
    }

    @Override // qr4.b
    public Object d(l53.d dVar, l53.e eVar, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new h(this, dVar, null), continuation);
    }
}
