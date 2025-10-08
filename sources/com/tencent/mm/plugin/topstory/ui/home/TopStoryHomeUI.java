package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.xweb.WebView;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

@p55.d(0)
/* loaded from: classes9.dex */
public class TopStoryHomeUI extends MMSecDataActivity implements q94.a {

    /* renamed from: e, reason: collision with root package name */
    public final j f164907e = new j(this, true);

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        int i16 = !getController().L() ? 0 : 100;
        if (i16 == 0) {
            super.finish();
        } else {
            x3.i(new h(this), i16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        this.f164907e.getClass();
        return R.layout.d1w;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            hashSet.addAll(setImportUIComponents);
        }
        hashSet.add(d1.class);
        hashSet.add(y1.class);
        hashSet.add(r94.d.class);
        hashSet.add(d.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        j jVar = this.f164907e;
        jVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onActivityResult requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == 1 && i17 == -1) {
            String stringExtra = intent.getStringExtra("key_video_play_info");
            String stringExtra2 = intent.getStringExtra("key_search_id");
            com.tencent.mm.plugin.topstory.ui.webview.l lVar = jVar.f165011m;
            lVar.getClass();
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "onVideoPlayInfo %s %s", stringExtra2, stringExtra);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("videoPlayInfo", stringExtra);
                jSONObject.put("searchId", stringExtra2);
                x3.h(new com.tencent.mm.plugin.topstory.ui.webview.z(lVar, jSONObject));
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i16 == 16 && i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "notifyEnterContentByRedDot", null);
            if (jVar.E) {
                if (h94.b0.n(jVar.h() != null ? jVar.h().f317461b : 0)) {
                    ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).sa(jVar.F, "onBackFromTransient", jVar.Q);
                    return;
                }
            }
            com.tencent.mm.plugin.topstory.ui.webview.l lVar2 = jVar.f165011m;
            JSONObject jSONObject2 = jVar.Q;
            String string = jSONObject2 == null ? "" : jSONObject2.toString();
            lVar2.getClass();
            x3.h(new com.tencent.mm.plugin.topstory.ui.webview.j0(lVar2, string));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        j jVar = this.f164907e;
        if (jVar.f165026v) {
            jVar.l();
            z16 = false;
        } else {
            ((wb3.b0) ((f60.w) bv4.n0.c(f60.w.class))).da("OnBackBtnClick");
            z16 = true;
        }
        if (z16) {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        super.onCancel();
        this.f164907e.onCancel();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUI", "use TopStoryHomeUI", null);
        mc0.e eVar = (mc0.e) bv4.n0.c(mc0.e.class);
        com.tencent.xweb.f1 f1Var = WebView.f204177m;
        com.tencent.xweb.f1 f1Var2 = com.tencent.xweb.f1.WV_KIND_PINUS;
        i iVar = new i(this);
        ((nc0.a0) eVar).getClass();
        com.tencent.mm.xwebutil.x0.b(f1Var2, iVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUI", "Start To Load WebView %s", f1Var2);
        this.f164907e.s(bundle);
        ((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).f390052e = true;
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.TopStoryHomeUI)).sd(this, qq1.a.TopStories);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f164907e.t();
        ((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).f390052e = false;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        super.onDrag();
        this.f164907e.onDrag();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        boolean z16;
        j jVar = this.f164907e;
        if (i16 == 4) {
            jVar.r();
            z16 = true;
        } else {
            jVar.getClass();
            z16 = false;
        }
        if (z16) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws JSONException {
        this.f164907e.w(intent);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        this.f164907e.x();
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        this.f164907e.y();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f164907e.z(bundle);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        wa0.f0 f0Var = (wa0.f0) ((h94.z) bv4.n0.c(h94.z.class));
        f0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryMultiTaskService", "on topStory foreground " + this, null);
        Set set = f0Var.f390051d;
        if (set.contains(this)) {
            return;
        }
        set.add(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        wa0.f0 f0Var = (wa0.f0) ((h94.z) bv4.n0.c(h94.z.class));
        f0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryMultiTaskService", "on topStory background " + this, null);
        f0Var.f390051d.remove(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        this.f164907e.onSwipeBack();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q02.p.class);
        hashSet.add(w94.j.class);
        hashSet.add(TopStorySearchUIC.class);
        hashSet.add(w94.f.class);
        hashSet.add(w94.a.class);
    }
}
