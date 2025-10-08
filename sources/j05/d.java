package j05;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.n;

/* loaded from: classes.dex */
public final class d extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f275510d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f275511e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f275510d = oh5.h.a(new b(activity));
        this.f275511e = oh5.h.a(a.f275505d);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (((Boolean) ((n) this.f275510d).getValue()).booleanValue()) {
            ((kq1.a) ((v) n0.c(v.class))).Wc(getActivity());
            ((kq1.a) ((v) n0.c(v.class))).Ld(getActivity(), qq1.c.WeChatContactsBlackListPage);
            ((kq1.a) ((v) n0.c(v.class))).Wd(getActivity(), "black_list_sid", (String) ((n) this.f275511e).getValue());
            ((kq1.a) ((v) n0.c(v.class))).ae(getActivity(), 4, 33328);
        }
    }
}
