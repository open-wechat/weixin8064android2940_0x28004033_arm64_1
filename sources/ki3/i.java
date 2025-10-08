package ki3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import org.json.JSONException;
import vj.x9;
import vj.y9;

/* loaded from: classes7.dex */
public final class i extends a implements View.OnClickListener {

    /* renamed from: f */
    public final ImageView f290083f;

    /* renamed from: g */
    public final oh5.g f290084g;

    /* renamed from: h */
    public qe0.u0 f290085h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ViewGroup parent, ImageView view, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290083f = view;
        this.f290084g = oh5.h.a(new f(parent));
        view.setOnClickListener(this);
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_sticker, -1));
    }

    public final fk3.a A() {
        return (fk3.a) ((oh5.n) this.f290084g).getValue();
    }

    public final void B() {
        if (!(A().f230719e != null)) {
            A().f230719e = new g(this);
            fk3.a aVarA = A();
            h hVar = new h(this);
            aVarA.getClass();
            x9 x9VarD = y9.d();
            x9VarD.f383329a = hVar;
            aVarA.f306169c.setCallback(x9VarD);
            kk3.f0 f0Var = kk3.f0.f290928a;
            fk3.a panel = A();
            kotlin.jvm.internal.o.g(panel, "panel");
            com.tencent.mm.sdk.platformtools.m2.j(kk3.f0.f290930c, "add panel  " + panel, null);
            kk3.f0.f290929b.add(panel);
        }
        A().b(true);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (!(A().f306168b.getVisibility() == 0)) {
            return false;
        }
        A().b(false);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditAddEmojiPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        B();
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_EMOJI_COUNT_INT", 0, 2, null);
        hVar.b(4);
        hVar.d(6);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditAddEmojiPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void release() {
        A().f306169c.a();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290083f.setVisibility(i16);
    }

    public final void z() {
        fk3.a aVarA = A();
        SmileyPanel smileyPanel = aVarA.f306169c;
        smileyPanel.setTalkerName("");
        smileyPanel.setShowSearch(true);
        smileyPanel.setHideSearchJumpMoreEntrance(true);
        smileyPanel.setSearchDialogForceDarkMode(aVarA.f230718d);
    }
}
