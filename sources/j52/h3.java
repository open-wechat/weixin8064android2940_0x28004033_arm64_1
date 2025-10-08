package j52;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorSettingUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.di1;
import wq4.fi1;

/* loaded from: classes.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di1 f277025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f277026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277027f;

    public h3(di1 di1Var, s3 s3Var, String str) {
        this.f277025d = di1Var;
        this.f277026e = s3Var;
        this.f277027f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$refreshAnchorSetting$3$1$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onItemClick, title:");
        di1 di1Var = this.f277025d;
        sb6.append(di1Var.getString(1));
        sb6.append(", jumpInfo:");
        sb6.append((FinderJumpInfo) di1Var.getCustom(0));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", sb6.toString(), null);
        fi1 fi1Var = (fi1) di1Var.getCustom(3);
        s3 s3Var = this.f277026e;
        if (fi1Var != null) {
            Intent intent = new Intent(s3Var.getContext(), (Class<?>) FinderLiveAnchorSettingUI.class);
            fi1 fi1Var2 = (fi1) di1Var.getCustom(3);
            intent.putExtra("service", fi1Var2 != null ? fi1Var2.toByteArray() : null);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, di1Var.getString(1));
            s3Var.getIntent().addFlags(268435456);
            Activity context = s3Var.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$refreshAnchorSetting$3$1$2$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$refreshAnchorSetting$3$1$2$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            String str = this.f277027f;
            int i16 = ((str.length() > 0) == true && xc2.e.f422337a.h(str)) ? 1 : 0;
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) di1Var.getCustom(0);
            if (finderJumpInfo != null) {
                com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
                Activity context2 = s3Var.getContext();
                MMFinderUI mMFinderUI = context2 instanceof MMFinderUI ? (MMFinderUI) context2 : null;
                if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
                    string = "";
                }
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strC = fx1.b.c();
                yc2.r1 r1Var = yc2.r1.f434423e;
                z3Var.b(string, strC, "person_page_ext_entrance", "{\"entrance_id\":\"" + di1Var.getInteger(2) + "\";\"is_reddot\":\"" + i16 + "\"}");
                Activity context3 = s3Var.getContext();
                if (finderJumpInfo.getJumpinfo_type() == 6) {
                    com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
                    lf0.g gVar = new lf0.g();
                    gVar.o("isFromPersonalCenter", 1);
                    xc2.e.f422337a.k(context3 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context3 : null, "LivePersonalCenterLiveRecordEntryRight", new w2(gVar));
                    sVar.d(ph5.b1.d(new oh5.l("nativeData", gVar)));
                    sVar.f135536d = new z2(s3Var, sVar);
                    ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Nc(context3, finderJumpInfo, sVar);
                } else {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    kotlin.jvm.internal.o.g(context3, "context");
                    y42.t2 t2Var = y42.t2.f429717a;
                    y42.l0 l0Var = new y42.l0(finderJumpInfo);
                    l0Var.f429624n = 0;
                    y42.t2.g(t2Var, context3, l0Var, 0, null, 8, null);
                }
                if (di1Var.getInteger(2) == 3) {
                    xc2.e eVar = xc2.e.f422337a;
                    xc2.e.d(eVar, "LivePersonalCenterLiveRecordEntryLeft", false, false, 6, null);
                    xc2.e.d(eVar, "LivePersonalCenterLiveRecordEntryRight", false, false, 6, null);
                }
                if (i16 > 0) {
                    xc2.e eVar2 = xc2.e.f422337a;
                    xc2.b[] bVarArr = xc2.b.f422332d;
                    String strValueOf = String.valueOf(14);
                    xc2.a[] aVarArr = xc2.a.f422331d;
                    eVar2.n(strValueOf, str, 3);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC$refreshAnchorSetting$3$1$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
