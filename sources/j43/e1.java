package j43;

import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes7.dex */
public class e1 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f276668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f276669b;

    public e1(MassSendMsgUI massSendMsgUI, o3 o3Var, l3 l3Var) {
        this.f276668a = o3Var;
        this.f276669b = l3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f276668a.z();
        l3 l3Var = this.f276669b;
        if (l3Var != null) {
            l3Var.a();
        }
    }
}
