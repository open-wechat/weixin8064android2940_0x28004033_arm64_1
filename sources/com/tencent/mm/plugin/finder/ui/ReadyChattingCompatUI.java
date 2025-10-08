package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/ReadyChattingCompatUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lwm/q;", "Lwm/s;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class ReadyChattingCompatUI extends MMFinderUI implements wm.q, wm.s {

    /* renamed from: q, reason: collision with root package name */
    public wm.t f121164q;

    @Override // wm.q
    public void I4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReadyChattingCompatUI", "[onChattingUIEnter] ...", null);
    }

    @Override // wm.s
    public void V5() {
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).b();
        }
    }

    @Override // wm.q
    public boolean Z2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReadyChattingCompatUI", "[onChattingUIExit] ...", null);
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        wm.t tVar = this.f121164q;
        boolean z16 = false;
        if (tVar != null && ((gx4.l) tVar).c(keyEvent)) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // wm.s
    public void f6() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).f(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        gx4.l lVar = wm.p.f393493a != null ? new gx4.l(this) : null;
        this.f121164q = lVar;
        if (lVar != null) {
            lVar.f256984v.add(this);
        }
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).h();
        }
        super.onCreate(bundle);
        getWindow().setSoftInputMode(50);
        wm.t tVar2 = this.f121164q;
        if (tVar2 != null) {
            ((gx4.l) tVar2).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).f256984v.remove(this);
        }
        wm.t tVar2 = this.f121164q;
        if (tVar2 != null) {
            ((gx4.l) tVar2).i();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).f256982t = gx4.k.ACTIVITY_PAUSE;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        ChattingUIFragment chattingUIFragment;
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        wm.t tVar = this.f121164q;
        if (tVar == null || (chattingUIFragment = ((gx4.l) tVar).f256971f) == null) {
            return;
        }
        chattingUIFragment.onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        wm.t tVar = this.f121164q;
        if (tVar != null) {
            ((gx4.l) tVar).j();
        }
    }
}
