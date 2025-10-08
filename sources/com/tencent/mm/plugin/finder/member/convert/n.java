package com.tencent.mm.plugin.finder.member.convert;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class n extends nf2.q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.tencent.mm.plugin.finder.member.question.c cVar, AppCompatActivity appCompatActivity, String authorFinderUsername, boolean z16, int i16) {
        super(cVar, appCompatActivity, authorFinderUsername, z16, i16);
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
    }

    @Override // nf2.q
    public void s(BaseFinderFeed item, s0 holder) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        ((FrameLayout) holder.n(R.id.f42263r82)).setVisibility(8);
        if (this.f310879h) {
            return;
        }
        holder.n(R.id.pzw).setOnLongClickListener(new m(this, holder, item));
    }
}
