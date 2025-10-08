package j52;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class x3 extends UIComponent {

    /* renamed from: d */
    public int f277296d;

    /* renamed from: e */
    public int f277297e;

    /* renamed from: f */
    public boolean f277298f;

    /* renamed from: g */
    public t3 f277299g;

    /* renamed from: h */
    public di5.t f277300h;

    /* renamed from: i */
    public final oh5.g f277301i;

    /* renamed from: m */
    public final oh5.g f277302m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277297e = 3;
        this.f277298f = true;
        this.f277300h = new v3(this);
        this.f277301i = oh5.h.a(new w3(activity));
        this.f277302m = oh5.h.a(new u3(activity));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int intExtra = getIntent().getIntExtra("ENTER_SCENE", 0);
        this.f277296d = intExtra;
        if (intExtra == 1) {
            p5 p5Var = (p5) ((oh5.n) this.f277301i).getValue();
            ((x3) ((oh5.n) p5Var.f277175d).getValue()).f277297e = 9;
            ((x3) ((oh5.n) p5Var.f277175d).getValue()).f277299g = new n5();
            return;
        }
        if (intExtra != 2) {
            return;
        }
        l lVar = (l) ((oh5.n) this.f277302m).getValue();
        String stringExtra = lVar.getIntent().getStringExtra("KEY_FROM_CHAT_ROOM_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lVar.f277077d = stringExtra;
        lVar.f277079f = lVar.getIntent().getBooleanExtra("KEY_WHITE_LIST_MODE_UNSELECT", false);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "init fromChatRoomId:" + lVar.f277077d, null);
        lVar.C3().f277297e = 3;
        lVar.C3().f277298f = false;
        x3 x3VarC3 = lVar.C3();
        i iVar = new i(lVar);
        x3VarC3.getClass();
        x3VarC3.f277300h = iVar;
        lVar.C3().f277299g = new j();
    }
}
