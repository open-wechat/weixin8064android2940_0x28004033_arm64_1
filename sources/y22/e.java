package y22;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.view.card.FinderProfileCardView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderContact f428788d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileCardView f428789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderContact finderContact, FinderProfileCardView finderProfileCardView) {
        super(1);
        this.f428788d = finderContact;
        this.f428789e = finderProfileCardView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        intent.putExtra("finder_username", this.f428788d.getUsername());
        intent.putExtra("key_enter_profile_type", 38);
        j0 j0Var = (j0) n0.c(j0.class);
        Context context = this.f428789e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.pe(context, intent);
        return f0.f319900a;
    }
}
