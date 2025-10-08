package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import oe2.a4;
import oe2.l1;
import oe2.o1;
import oe2.p1;
import ph5.n0;
import wq4.q04;

/* loaded from: classes2.dex */
public final class r extends nf2.q {

    /* renamed from: u, reason: collision with root package name */
    public static final o f114232u = new o(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.tencent.mm.plugin.finder.member.question.c cVar, AppCompatActivity appCompatActivity, String authorFinderUsername, boolean z16, int i16) {
        super(cVar, appCompatActivity, authorFinderUsername, z16, i16);
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
    }

    @Override // nf2.q
    public void s(BaseFinderFeed item, s0 holder) {
        LinkedList<FinderMedia> media;
        FinderMedia first;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.r87);
        ImageView imageView = (ImageView) holder.n(R.id.r88);
        TextView textView = (TextView) holder.n(R.id.r89);
        frameLayout.setVisibility(0);
        frameLayout.setOutlineProvider(this.f310888t);
        q04 q04Var = (q04) n0.X(item.getFeedObject().getMediaList());
        boolean z16 = this.f310879h;
        if (q04Var != null) {
            boolean zK0 = x8.K0(q04Var.getString(16));
            p1 p1Var = p1.f319052a;
            if (zK0) {
                l1 l1Var = new l1(q04Var, f40.f119622f, null, null, 12, null);
                fj0.d dVarE = p1Var.e();
                kotlin.jvm.internal.o.d(imageView);
                dVarE.c(l1Var, imageView, p1Var.h(o1.C));
            } else {
                a4 a4Var = new a4(q04Var, f40.f119621e, null, 4, null);
                fj0.d dVarE2 = p1Var.e();
                kotlin.jvm.internal.o.d(imageView);
                dVarE2.c(a4Var, imageView, p1Var.h(o1.F));
            }
            o oVar = f114232u;
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Rect rectA = oVar.a(context, q04Var.getFloat(5) > q04Var.getFloat(4), z16, ((Number) ((oh5.n) this.f310882n).getValue()).intValue());
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = rectA.width();
            marginLayoutParams.height = rectA.height();
        }
        FinderObjectDesc objectDesc = item.getFeedObject().getFeedObject().getObjectDesc();
        int videoDuration = (objectDesc == null || (media = objectDesc.getMedia()) == null || (first = media.getFirst()) == null) ? 0 : first.getVideoDuration();
        if (videoDuration > 0) {
            textView.setVisibility(0);
            textView.setText(w2.c(videoDuration));
        } else {
            textView.setVisibility(8);
        }
        frameLayout.setOnClickListener(new p(item, this, holder));
        q qVar = new q(this, holder, item);
        if (!z16) {
            holder.n(R.id.pzw).setOnLongClickListener(qVar);
        }
        frameLayout.setOnLongClickListener(qVar);
    }
}
