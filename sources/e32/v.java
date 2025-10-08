package e32;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import sf2.r1;
import tw4.g4;
import tw4.n4;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class v implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sm f218276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f218278c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f218279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f218280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f218281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f218282g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f218283h;

    public v(sm smVar, MMFragmentActivity mMFragmentActivity, List list, al2 al2Var, r1 r1Var, l0 l0Var, boolean z16, boolean z17) {
        this.f218276a = smVar;
        this.f218277b = mMFragmentActivity;
        this.f218278c = list;
        this.f218279d = al2Var;
        this.f218280e = r1Var;
        this.f218281f = l0Var;
        this.f218282g = z16;
        this.f218283h = z17;
    }

    @Override // tw4.n4
    public final void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        boolean zBooleanValue = ((Boolean) a20.f118939a.z().p()).booleanValue();
        List list = this.f218278c;
        if (zBooleanValue) {
            sm smVar = this.f218276a;
            int integer = smVar.getInteger(8);
            MMFragmentActivity mMFragmentActivity = this.f218277b;
            g4Var.h(14, integer > 0 ? w2.o(smVar.getInteger(8), false) : mMFragmentActivity.getString(R.string.nzf), smVar.getInteger(9) == 0 ? R.raw.icons_outlined_star_new : R.raw.icons_filled_good, smVar.getInteger(9) == 0 ? -1 : mMFragmentActivity.getColor(R.color.Red_100));
            if (smVar.getInteger(9) == 0) {
                list.add(1);
            } else {
                list.add(3);
            }
            g4Var.h(15, mMFragmentActivity.getString(R.string.nzg), R.raw.bullet_screen_filled, -1);
            list.add(2);
        } else {
            g4Var.h(5, "", R.raw.icons_filled_bullet_follow_post, -1);
        }
        g4Var.h(6, "", R.raw.icons_filled_more, -1);
        list.add(4);
        x.a(x.f218289a, "finder_barrage_comments_options", this.f218279d, this.f218276a, this.f218280e, "view_exp", ph5.n0.e0(this.f218278c, "#", null, null, 0, null, null, 62, null), this.f218281f, this.f218282g, this.f218283h);
    }
}
