package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import b94.l3;
import b94.n3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import gf5.tc0;
import gf5.vc0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import pa0.m4;
import pa0.z2;
import vj.i9;
import vj.k9;
import vj.q8;

/* loaded from: classes9.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f141942d;

    public k(j jVar) {
        this.f141942d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/MusicBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f141942d;
        boolean z16 = jVar.f141932r;
        WeakReference weakReference = jVar.f438412g;
        if (z16) {
            m2.j("MicroMsg.MusicBanner", "enterTingPlayer from MusicBanner", null);
            Context context = (Context) weakReference.get();
            if (context == null) {
                context = a3.f181960a;
            }
            Context context2 = context;
            x74.e eVar = new x74.e();
            vc0 vc0Var = vc0.TingScene_WeixinHomeMusicBanner;
            eVar.f421297c = 1004;
            if (jVar.f141933s && ((z2) ((q8) bv4.n0.c(q8.class))).sa() && ((m4) ((k9) bv4.n0.c(k9.class))).Ca()) {
                m2.j("MicroMsg.MusicBanner", "enterTingPlayer isTingAudioPlaying", null);
                ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).A(context2, false, ((k8) ((i9) bv4.n0.c(i9.class))).Hb(), eVar, null, null, vc0Var, null);
            } else {
                ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).y(context2, null, vc0Var, eVar, null);
            }
            l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
            if (l3VarIa != null) {
                ((n3) l3VarIa).j0(tc0.TingReportAction_ClickWeixinHomeMusicBanner, vc0Var, ((k8) ((i9) bv4.n0.c(i9.class))).Hb(), null, null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/music/ui/MusicBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        iv0.r rVarB = iv0.m.b();
        if (rVarB != null && rVarB.G && !TextUtils.isEmpty(rVarB.H)) {
            String str3 = rVarB.H;
            m2.j("MusicBanner", "barBackToWebView is true, start to jump Url:%s", str3);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str3);
            oq4.l.j((Context) weakReference.get(), "webview", ".ui.tools.WebViewUI", intent, null);
        } else {
            if (rVarB == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/music/ui/MusicBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Intent intent2 = new Intent();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11992, 1);
            intent2.putExtra("key_scene", 1);
            if (rVarB.T) {
                str = "mv";
                str2 = ".ui.MusicMvMainUI";
            } else {
                str = "music";
                str2 = ".ui.MusicMainUI";
            }
            oq4.l.j((Context) weakReference.get(), str, str2, intent2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/music/ui/MusicBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
