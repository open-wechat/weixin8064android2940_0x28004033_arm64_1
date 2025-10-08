package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusExpandMoreFriendsView;
import com.tencent.mm.plugin.textstatus.ui.pc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qg;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import p64.a2;
import s44.f1;

/* loaded from: classes10.dex */
public final class u extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public di5.l f163451e;

    /* renamed from: f, reason: collision with root package name */
    public final int f163452f;

    /* renamed from: g, reason: collision with root package name */
    public final int f163453g;

    /* renamed from: h, reason: collision with root package name */
    public final int f163454h;

    /* renamed from: i, reason: collision with root package name */
    public final int f163455i;

    /* renamed from: m, reason: collision with root package name */
    public final float f163456m;

    /* renamed from: n, reason: collision with root package name */
    public final Context f163457n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.textstatus.ui.m0 f163458o;

    public u(Context activity) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        kotlin.jvm.internal.o.g(activity, "activity");
        Integer numValueOf = Integer.valueOf(R.dimen.f36506cn);
        int dimensionPixelOffset3 = 0;
        if (numValueOf != null) {
            dimensionPixelOffset = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf.intValue());
        } else {
            dimensionPixelOffset = 0;
        }
        Integer numValueOf2 = Integer.valueOf(R.dimen.f36532dd);
        if (numValueOf2 != null) {
            dimensionPixelOffset2 = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf2.intValue());
        } else {
            dimensionPixelOffset2 = 0;
        }
        this.f163452f = dimensionPixelOffset2;
        this.f163453g = dimensionPixelOffset;
        Integer numValueOf3 = Integer.valueOf(R.dimen.f36550dv);
        if (numValueOf3 != null) {
            dimensionPixelOffset3 = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf3.intValue());
        }
        this.f163454h = dimensionPixelOffset3;
        this.f163455i = qg.a(a3.f181960a).f196354a;
        this.f163456m = 1.3f;
        this.f163457n = activity;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dop;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws JSONException, Resources.NotFoundException {
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("[onBindViewHolder] username = ");
        String userName = item.f163361e;
        sb6.append(userName);
        m2.j("MicroMsg.TextStatus.SquareSameTopicFriendItemConvert", sb6.toString(), null);
        boolean zB = kotlin.jvm.internal.o.b(userName, "arrow@name");
        int i18 = this.f163452f;
        int i19 = this.f163455i;
        if (zB) {
            RelativeLayout relativeLayout = (RelativeLayout) holder.itemView.findViewById(R.id.hy7);
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
                Context context = relativeLayout.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                TextStatusExpandMoreFriendsView textStatusExpandMoreFriendsView = new TextStatusExpandMoreFriendsView(context, null, 0, 6, null);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i19 - i18, -2);
                relativeLayout.addView(textStatusExpandMoreFriendsView, layoutParams);
                layoutParams.addRule(13, -1);
                relativeLayout.setLayoutParams(layoutParams);
                textStatusExpandMoreFriendsView.setOnClickListener(new s(item, this));
                textStatusExpandMoreFriendsView.setUserNameList(item.f163364h);
                return;
            }
            return;
        }
        b64.f fVar = item.f163363g;
        if (fVar != null) {
            RelativeLayout relativeLayout2 = (RelativeLayout) holder.itemView.findViewById(R.id.hy7);
            relativeLayout2.removeAllViews();
            Context context2 = holder.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            f1 f1Var = new f1();
            f1Var.d(true);
            f1Var.e(true);
            f1Var.r(true);
            int dimensionPixelOffset = 0;
            f1Var.i(false);
            f1Var.f351824e = false;
            f1Var.f351826g = 12;
            f1Var.s(true);
            f1Var.c(false);
            f1Var.h(false);
            f1Var.b(true);
            f1Var.f(false);
            f1Var.g(true);
            f1Var.o(true);
            f1Var.m(true);
            f1Var.l(true);
            f1Var.f351823d |= 1024;
            kotlin.jvm.internal.o.g(userName, "userName");
            com.tencent.mm.plugin.textstatus.ui.m0 m0Var = this.f163458o;
            Context context3 = this.f163457n;
            if (m0Var == null) {
                com.tencent.mm.plugin.textstatus.ui.m0 m0Var2 = new com.tencent.mm.plugin.textstatus.ui.m0(context3, f1Var);
                this.f163458o = m0Var2;
                m0Var2.K = new r(context2);
            }
            com.tencent.mm.plugin.textstatus.ui.m0 m0Var3 = this.f163458o;
            kotlin.jvm.internal.o.d(m0Var3);
            kotlin.jvm.internal.o.g(context3, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            pc pcVar = (pc) zVar.a((AppCompatActivity) context3).a(pc.class);
            pcVar.getClass();
            ((HashSet) pcVar.f164245d).add(m0Var3);
            int i26 = (((i19 - i18) - this.f163453g) - this.f163454h) / 2;
            relativeLayout2.setTag("status_avatar_".concat(userName));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i26, (int) (i26 * this.f163456m));
            layoutParams2.addRule(13, -1);
            View view = m0Var3.f164148f;
            relativeLayout2.addView(view, layoutParams2);
            s44.p0.g3(m0Var3, item.f163361e, item.f163363g, null, 4, null);
            Integer numValueOf = Integer.valueOf(R.dimen.f36550dv);
            if (numValueOf != null) {
                dimensionPixelOffset = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf.intValue());
            }
            relativeLayout2.setOutlineProvider(new a2(dimensionPixelOffset));
            relativeLayout2.setClipToOutline(true);
            view.setTag("status_avatar_".concat(userName));
            m0Var3.f164145J = new t(holder, item, view, this);
            r44.f0.f341985a.H().k(fVar.field_UserName, fVar.field_StatusID);
            f64.o.g(f64.o.f226133a, this.f163457n, 1L, null, item.f163363g, 0L, 0L, 0L, 0L, null, null, 12L, 1012, null);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
