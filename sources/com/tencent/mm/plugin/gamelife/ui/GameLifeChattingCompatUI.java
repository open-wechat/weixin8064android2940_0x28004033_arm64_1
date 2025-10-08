package com.tencent.mm.plugin.gamelife.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.plugin.game.commlib.util.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import gx4.k;
import gx4.l;
import kotlin.Metadata;
import wm.p;
import wm.q;
import wm.r;
import wm.s;
import wm.t;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/gamelife/ui/GameLifeChattingCompatUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lwm/q;", "Lwm/s;", "Lwm/r;", "<init>", "()V", "plugin-gamelife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class GameLifeChattingCompatUI extends MMActivity implements q, s, r {

    /* renamed from: e */
    public t f133533e;

    @Override // wm.q
    public void I4() {
        m2.j("GameLife.ChattingCompatUI", "[onChattingUIEnter] ...", null);
    }

    @Override // wm.s
    public void V5() {
        m2.j("GameLife.ChattingCompatUI", "[onChattingFinishEnd] ...", null);
        t tVar = this.f133533e;
        if (tVar != null) {
            ((l) tVar).b();
        }
    }

    @Override // wm.q
    public boolean Z2() {
        m2.j("GameLife.ChattingCompatUI", "[onChattingUIExit] ...", null);
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        t tVar = this.f133533e;
        boolean z16 = false;
        if (tVar != null && ((l) tVar).c(keyEvent)) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // wm.s
    public void f6() {
        m2.j("GameLife.ChattingCompatUI", "[onChattingFinishBegin] ...", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l lVar = p.f393493a != null ? new l(this) : null;
        this.f133533e = lVar;
        if (lVar != null) {
            lVar.f256984v.add(this);
        }
        t tVar = this.f133533e;
        if (tVar != null) {
            ((l) tVar).f256985w = this;
        }
        if (tVar != null) {
            ((l) tVar).h();
        }
        super.onCreate(bundle);
        t tVar2 = this.f133533e;
        if (tVar2 != null) {
            ((l) tVar2).g();
        }
        getWindow().setSoftInputMode(50);
        i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i.f(this);
        t tVar = this.f133533e;
        if (tVar != null) {
            ((l) tVar).f256984v.remove(this);
        }
        t tVar2 = this.f133533e;
        if (tVar2 != null) {
            ((l) tVar2).i();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        t tVar = this.f133533e;
        if (tVar != null) {
            ((l) tVar).f256982t = k.ACTIVITY_PAUSE;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        t tVar = this.f133533e;
        if (tVar != null) {
            ((l) tVar).j();
        }
    }
}
