package wm;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public class u extends UIComponent implements q, s {

    /* renamed from: d */
    public t f393494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public t B3() {
        if (p.f393493a == null) {
            return null;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new gx4.l((MMActivity) activity);
    }

    @Override // wm.q
    public void I4() {
        m2.j("MicroMsg.ReadyChattingCompatUI", "[onChattingUIEnter] ...", null);
    }

    @Override // wm.s
    public void V5() {
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).b();
        }
    }

    @Override // wm.q
    public boolean Z2() {
        m2.j("MicroMsg.ReadyChattingCompatUI", "[onChattingUIExit] ...", null);
        return true;
    }

    @Override // wm.s
    public void f6() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).f(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public final void onCreate(Bundle bundle) {
        Window window;
        AppCompatActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(50);
        }
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).g();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        t tVarB3 = B3();
        this.f393494d = tVarB3;
        if (tVarB3 != null) {
            ((gx4.l) tVarB3).f256984v.add(this);
        }
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).h();
        }
        t tVar2 = this.f393494d;
        if (tVar2 != null) {
            ((gx4.l) tVar2).f256987y = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).f256984v.remove(this);
        }
        t tVar2 = this.f393494d;
        if (tVar2 != null) {
            ((gx4.l) tVar2).i();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        t tVar = this.f393494d;
        boolean z16 = false;
        if (tVar != null && ((gx4.l) tVar).c(event)) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        t tVar = this.f393494d;
        boolean z16 = false;
        if (tVar != null && ((gx4.l) tVar).c(event)) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.onKeyUp(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).f256982t = gx4.k.ACTIVITY_PAUSE;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        ChattingUIFragment chattingUIFragment;
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        t tVar = this.f393494d;
        if (tVar == null || (chattingUIFragment = ((gx4.l) tVar).f256971f) == null) {
            return;
        }
        chattingUIFragment.onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        t tVar = this.f393494d;
        if (tVar != null) {
            ((gx4.l) tVar).j();
        }
    }
}
