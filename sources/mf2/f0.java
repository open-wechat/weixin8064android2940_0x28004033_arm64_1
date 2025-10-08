package mf2;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f0 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberSearchUI f304777d;

    public f0(FinderMemberSearchUI finderMemberSearchUI) {
        this.f304777d = finderMemberSearchUI;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderMemberSearchUI finderMemberSearchUI = this.f304777d;
        finderMemberSearchUI.hideVKB();
        if (i16 < 0) {
            m2.j("Finder.FinderMemberSearchUI", "onItemClick position:" + i16, null);
        } else {
            Object obj = finderMemberSearchUI.f114497x.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            Intent intent = new Intent();
            intent.putExtra("key_member_saerch_feed_id", ((kf2.e) obj).f289106d.f402968i);
            finderMemberSearchUI.setResult(-1, intent);
            finderMemberSearchUI.finish();
        }
    }
}
