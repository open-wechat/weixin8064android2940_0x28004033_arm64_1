package fr;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.jvm.internal.o;
import lq1.v;
import ph5.c1;

/* loaded from: classes3.dex */
public final class n extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public c4 f232887d;

    /* renamed from: e, reason: collision with root package name */
    public final int f232888e;

    /* renamed from: f, reason: collision with root package name */
    public final int f232889f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f232888e = 1;
        this.f232889f = 2;
    }

    public static final void B3(n nVar, String str, String str2, int i16) {
        nVar.getClass();
        ((kq1.a) ((v) n0.c(v.class))).yc(str2, "view_unexp", c1.j(new oh5.l("contacts_max_limit_sort_sessionid", str), new oh5.l("contacts_max_limit_feedback_action_type", Integer.valueOf(i16))), 32337);
    }
}
