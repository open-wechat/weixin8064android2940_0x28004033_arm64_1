package com.tencent.mm.plugin.recordvideo.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import bv4.m;
import bv4.n0;
import ci3.g;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import d30.o0;
import d80.r2;
import ei3.t;
import gp.b;
import hi3.k;
import hi3.p;
import ho4.f0;
import ho4.j0;
import ho4.k0;
import io4.e;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kk3.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import nt2.f;
import o30.r;
import org.json.JSONException;
import p53.s1;
import p55.d;
import qr.x0;
import rd5.t0;
import rg0.j1;
import tw4.a;
import tw4.e1;
import uh3.a0;
import vh3.c;
import vh3.h;
import vt.i0;
import xh3.v;
import yi.l;
import yi3.j;
import zh1.x;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/activity/MMRecordUI;", "Lcom/tencent/mm/ui/gallery/BaseMediaTabActivity;", "<init>", "()V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes13.dex */
public class MMRecordUI extends BaseMediaTabActivity {

    /* renamed from: s */
    public static final /* synthetic */ int f146413s = 0;

    /* renamed from: f */
    public g f146414f;

    /* renamed from: g */
    public RecordConfigProvider f146415g;

    /* renamed from: i */
    public h f146417i;

    /* renamed from: m */
    public ViewGroup f146418m;

    /* renamed from: n */
    public j0 f146419n;

    /* renamed from: o */
    public boolean f146420o;

    /* renamed from: q */
    public boolean f146422q;

    /* renamed from: h */
    public final vh3.a f146416h = new vh3.a();

    /* renamed from: p */
    public int f146421p = -1;

    /* renamed from: r */
    public final MMRecordUI$voipCallEventListener$1 f146423r = new IListener<VoipCallingStatusEvent>() { // from class: com.tencent.mm.plugin.recordvideo.activity.MMRecordUI$voipCallEventListener$1
        {
            super(this.f146424d);
            this.__eventId = 1965200980;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            h hVar;
            VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
            o.g(event, "event");
            boolean z16 = false;
            if (!j1.a()) {
                return false;
            }
            MMRecordUI mMRecordUI = this.f146424d;
            if (mMRecordUI.isFinishing() || mMRecordUI.isDestroyed()) {
                return false;
            }
            if (event.f52283g.f214197d == 11) {
                int i16 = MMRecordUI.f146413s;
                mMRecordUI.R6();
                j0 j0Var = mMRecordUI.f146419n;
                if (j0Var != null && ((e) j0Var).f271784c) {
                    z16 = true;
                }
                if (z16 && (hVar = mMRecordUI.f146417i) != null) {
                    hVar.b();
                }
            }
            return true;
        }
    };

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public void M6(AppCompatActivity activity) {
        BasePluginLayout basePluginLayout;
        o.g(activity, "activity");
        m2.j("MicroMsg.MMRecordUI", "onPageSelected: ", null);
        activity.getWindow().addFlags(1024);
        h hVar = this.f146417i;
        if (hVar != null && (basePluginLayout = hVar.f381806g) != null) {
            basePluginLayout.r();
        }
        this.f146422q = true;
    }

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public void N6(AppCompatActivity activity) {
        BasePluginLayout basePluginLayout;
        o.g(activity, "activity");
        m2.j("MicroMsg.MMRecordUI", "onPageUnselected: ", null);
        h hVar = this.f146417i;
        if (hVar != null && (basePluginLayout = hVar.f381806g) != null) {
            basePluginLayout.t();
        }
        this.f146422q = false;
    }

    public final void O6() {
        ViewGroup.LayoutParams layoutParams;
        if (oj.w()) {
            RecordConfigProvider recordConfigProvider = this.f146415g;
            boolean z16 = false;
            if (recordConfigProvider != null && recordConfigProvider.N) {
                z16 = true;
            }
            if (z16) {
                getContext().getWindow().getDecorView().setBackgroundColor(is4.a.d(getContext(), R.color.f3));
                int i16 = nk.b(getContext()).y;
                int i17 = (int) (i16 * 0.5625f);
                ViewGroup viewGroup = this.f146418m;
                if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                    layoutParams.width = i17;
                    layoutParams.height = i16;
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
                    } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                    } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
                    }
                }
                int i18 = p.f261969a;
                p.f261969a = i17;
                p.f261970b = i16;
                return;
            }
        }
        ViewGroup viewGroup2 = this.f146418m;
        ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = -1;
        }
        ViewGroup viewGroup3 = this.f146418m;
        ViewGroup.LayoutParams layoutParams3 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = -1;
        }
        int i19 = p.f261969a;
        p.f261969a = nk.b(getContext()).x;
        p.f261970b = nk.b(getContext()).y;
    }

    public final void P6(boolean z16) {
        m2.j("MicroMsg.MMRecordUI", "enableVPSlide: " + z16, null);
        if (z16) {
            g15.a aVar = this.f195530e;
            if (aVar != null) {
                ((f) aVar).K3();
                return;
            }
            return;
        }
        g15.a aVar2 = this.f195530e;
        if (aVar2 != null) {
            ((f) aVar2).M3();
        }
    }

    public final void Q6() {
        Intent intent = new Intent();
        intent.putExtra("report", yi3.h.f437076a.l());
        setResult(0, intent);
        j.f437087a.j(2, 3L);
        finish();
    }

    public final void R6() {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        if (voipCheckIsDeviceUsingEvent.f52284g.f214313c || b.H()) {
            m2.e("MicroMsg.MMRecordUI", "requestFocus fail for voip", null);
            return;
        }
        j0 j0Var = this.f146419n;
        if (j0Var != null) {
            m mVarC = n0.c(k0.class);
            o.f(mVarC, "getService(...)");
            ((k0) mVarC).nh(j0Var);
        }
        this.f146419n = ((k0) n0.c(k0.class)).ig(f0.f263794c, new a0(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.MMRecordUI", "finish  " + hashCode(), null);
        super.finish();
        kk3.f0.f290928a.a();
        gi3.e.f247261c.f247262a = null;
        m2.j("MicroMsg.SightRecordConfig", "unInit", null);
        t.f221692e = false;
        v vVar = v.f423897a;
        m2.j("MicroMsg.mix_background.VideoMixHandler", "VideoMixHandler resumeBgMix!", null);
        v.f423899c = false;
        v.f423902f = null;
        vVar.b();
        h hVar = this.f146417i;
        if (hVar != null) {
            m2.j("MicroMsg.RecordUIRouter", "finish " + hVar.f381806g, null);
            hVar.f381808i = true;
            x3.h(new c(hVar));
        }
        if (getIntent() == null || getIntent().getIntExtra("KEY_PARAMS_EXIT_ANIM", -1) == -1) {
            return;
        }
        overridePendingTransition(-1, getIntent().getIntExtra("KEY_PARAMS_EXIT_ANIM", -1));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.MMRecordUI", "requestCode : " + i16 + " resultCode:" + i17 + "  " + hashCode(), null);
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || i16 != 1 || intent == null) {
            h hVar = this.f146417i;
            if (hVar != null) {
                m2.j("MicroMsg.RecordUIRouter", "onActivityResult " + i16 + ' ' + i17 + ' ' + intent, null);
                if (hVar.f381810k) {
                    ((t0) t0.f344539d).B(new vh3.d(hVar, i16, i17, intent));
                    return;
                }
                BasePluginLayout basePluginLayout = hVar.f381806g;
                if (basePluginLayout != null) {
                    basePluginLayout.onActivityResult(i16, i17, intent);
                    return;
                }
                return;
            }
            return;
        }
        g gVar = this.f146414f;
        if (gVar != null) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            m2.j("MicroMsg.MMRecordUI", "select %s for sending imagePath:%s", stringExtra, gVar.f23910d);
            boolean z16 = x8.f182599a;
            ArrayList arrayListP1 = x8.P1((stringExtra == null ? "" : stringExtra).split(","));
            r3 r3VarP = e1.P(this, "", getResources().getString(R.string.hi3), true, false, null);
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_clear_c2c_tmp_file, true);
            for (int i18 = 0; i18 < arrayListP1.size(); i18++) {
                String str = (String) arrayListP1.get(i18);
                o0 o0Var = new o0();
                o0Var.f207679a = 4;
                String str2 = gVar.f23910d;
                String strS = w1.s();
                k30.g gVar2 = new k30.g(str2, 0, strS == null ? "" : strS, str == null ? "" : str, o0Var);
                gVar2.f285961i = "media_generate_send_img";
                ((r) ((x0) n0.c(x0.class))).Ta(gVar2);
                if (zNa && i18 == arrayListP1.size() - 1) {
                    c0 c0Var = c0.f290904a;
                    String str3 = gVar.f23910d;
                    StringBuilder sb6 = new StringBuilder("cache delete key: ");
                    String str4 = gVar2.f285958f;
                    sb6.append(str4);
                    sb6.append(" , file ");
                    sb6.append(str3);
                    m2.j("MicroMsg.MediaFileUtil", sb6.toString(), null);
                    if (str4 != null && str3 != null) {
                        c0.f290908e.A(str4, str3);
                    }
                }
            }
            ((u5) s1.a()).ma(stringExtra2, stringExtra);
            if (r3VarP != null) {
                r3VarP.dismiss();
            }
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        m2.j("MicroMsg.MMRecordUI", "onBackPressed  " + hashCode(), null);
        h hVar = this.f146417i;
        boolean z16 = false;
        if (hVar != null) {
            RecordConfigProvider recordConfigProvider = this.f146415g;
            int i16 = recordConfigProvider != null ? recordConfigProvider.F : 0;
            m2.j("MicroMsg.RecordUIRouter", "onBackPressed " + i16, null);
            BasePluginLayout basePluginLayout = hVar.f381806g;
            boolean zOnBackPress = basePluginLayout != null ? basePluginLayout.onBackPress() : false;
            if (!zOnBackPress) {
                yi3.h hVar2 = yi3.h.f437076a;
                hVar2.d(14);
                hVar2.i(i16);
            }
            if (zOnBackPress) {
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        Q6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i16 = newConfig.screenLayout;
        boolean z16 = ((i16 & 3) == 0 || (i16 & 16) == 0) ? false : true;
        if (z16 != this.f146420o) {
            this.f146420o = z16;
            O6();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:330:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02f8  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.activity.MMRecordUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.MMRecordUI", "MMRecordUI onDestroy " + hashCode(), null);
        super.onDestroy();
        h hVar = this.f146417i;
        if (hVar != null) {
            m2.j("MicroMsg.RecordUIRouter", "onDestroy " + hVar.f381806g, null);
            x3.h(new vh3.e(hVar));
            if (hVar.f381806g instanceof RecordPluginLayout) {
                yi3.h.f437076a.n("KEY_EXIT_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
            }
        }
        kk3.f0.f290928a.a();
        if (getIntent().getIntExtra("KEY_PARAMS_SELECTED_BIZ_INT", -1) == 2) {
            ((k70.e) ((l70.e) n0.c(l70.e.class))).getClass();
            new l().a();
        }
        j.f437087a.a();
        lm0.b.f298742a.c();
        l65.m.f296207a.a();
        dead();
        j0 j0Var = this.f146419n;
        if (j0Var != null) {
            m mVarC = n0.c(k0.class);
            o.f(mVarC, "getService(...)");
            ((k0) mVarC).nh(j0Var);
        }
        this.f146419n = null;
        k.f261943a.d();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        Object next;
        h hVar;
        m2.j("MicroMsg.MMRecordUI", "MMRecordUI onPause  isFinishing  : " + isFinishing() + "  " + hashCode() + "  ", null);
        super.onPause();
        x xVarDa = ((i0) ((wt.e0) n0.c(wt.e0.class))).da();
        List listK0 = xVarDa.k0();
        o.f(listK0, "getBallInfoListSync(...)");
        Iterator it = listK0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i16 = ((BallInfo) next).f87634d;
            if (i16 == 35 || i16 == 34 || i16 == 21 || i16 == 32) {
                break;
            }
        }
        BallInfo ballInfo = (BallInfo) next;
        if (this.f146421p != 1) {
            m2.j("MicroMsg.MMRecordUI", "abandonFocus", null);
            j0 j0Var = this.f146419n;
            if (j0Var != null) {
                m mVarC = n0.c(k0.class);
                o.f(mVarC, "getService(...)");
                ((k0) mVarC).nh(j0Var);
            }
            this.f146419n = null;
            h hVar2 = this.f146417i;
            if (hVar2 != null) {
                hVar2.d();
            }
        }
        if (this.f146421p == 0 && ballInfo != null) {
            xVarDa.T(false);
            xVarDa.x(true);
        }
        if (isFinishing() || (hVar = this.f146417i) == null) {
            return;
        }
        m2.j("MicroMsg.RecordUIRouter", "onPause " + hVar.f381806g, null);
        BasePluginLayout basePluginLayout = hVar.f381806g;
        if (basePluginLayout != null) {
            basePluginLayout.onPause();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        m2.j("MicroMsg.MMRecordUI", "onRequestPermissionsResult, requestCode:" + i16, null);
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        h hVar = this.f146417i;
        if (hVar != null) {
            m2.j("MicroMsg.RecordUIRouter", "onRequestPermissionsResult " + i16, null);
            BasePluginLayout basePluginLayout = hVar.f381806g;
            if (basePluginLayout != null) {
                basePluginLayout.onRequestPermissionsResult(i16, permissions, grantResults);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        Object next;
        try {
            super.onResume();
            x xVarDa = ((i0) ((wt.e0) n0.c(wt.e0.class))).da();
            List listK0 = xVarDa.k0();
            o.f(listK0, "getBallInfoListSync(...)");
            Iterator it = listK0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int i16 = ((BallInfo) next).f87634d;
                if (i16 == 35 || i16 == 34 || i16 == 21 || i16 == 32) {
                    break;
                }
            }
            BallInfo ballInfo = (BallInfo) next;
            h hVar = this.f146417i;
            if (hVar != null) {
                m2.j("MicroMsg.RecordUIRouter", "onResume " + hVar.f381806g, null);
                BasePluginLayout basePluginLayout = hVar.f381806g;
                if (basePluginLayout != null) {
                    basePluginLayout.onResume();
                }
            }
            if (this.f146421p != 1) {
                R6();
            }
            if (this.f146421p == 0 && ballInfo != null) {
                xVarDa.T(true);
                xVarDa.e(true);
            }
            m2.j("MicroMsg.MMRecordUI", "MMRecordUI onResume " + hashCode() + "  ", null);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMRecordUI", "MMRecordUI onResume " + hashCode(), null);
            m2.n("MicroMsg.MMRecordUI", e16, "", new Object[0]);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        h hVar = this.f146417i;
        if (hVar != null) {
            Map viewMap = hVar.f381805f;
            o.f(viewMap, "viewMap");
            Iterator it = viewMap.entrySet().iterator();
            while (it.hasNext()) {
                ((BasePluginLayout) ((Map.Entry) it.next()).getValue()).x(outState);
            }
        }
        g gVar = this.f146414f;
        if (gVar != null) {
            outState.putString("key_media_share_image_path", gVar.f23910d);
        }
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(th3.l.class);
        set.add(th3.g.class);
        set.addAll(((r2) ((e80.e1) n0.c(e80.e1.class))).f208906e);
    }
}
