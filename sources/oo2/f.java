package oo2;

import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b32.a1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.w6;
import pp2.f5;
import pp2.m9;
import q90.x4;
import r90.r4;
import wq4.f1;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f321188a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f321189b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f321190c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f321191d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f321192e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f321193f;

    /* renamed from: g, reason: collision with root package name */
    public FinderObject f321194g;

    public f(ImageView avatarView, TextView authorNameView, TextView finderDesc, LinearLayout avatarFl, FrameLayout jumpFinderViewFl) {
        kotlin.jvm.internal.o.g(avatarView, "avatarView");
        kotlin.jvm.internal.o.g(authorNameView, "authorNameView");
        kotlin.jvm.internal.o.g(finderDesc, "finderDesc");
        kotlin.jvm.internal.o.g(avatarFl, "avatarFl");
        kotlin.jvm.internal.o.g(jumpFinderViewFl, "jumpFinderViewFl");
        this.f321188a = avatarView;
        this.f321189b = authorNameView;
        this.f321190c = finderDesc;
        this.f321191d = avatarFl;
        this.f321192e = jumpFinderViewFl;
        Context context = avatarView.getContext();
        this.f321193f = context;
        avatarFl.setOnClickListener(new a(this));
        jumpFinderViewFl.setOnClickListener(new b(this));
        jumpFinderViewFl.setContentDescription(is4.a.r(context, R.string.j9w));
    }

    public final void a() {
        this.f321188a.setVisibility(4);
        this.f321189b.setVisibility(4);
        this.f321190c.setVisibility(4);
        this.f321191d.setVisibility(4);
    }

    public final void b() {
        Context context = this.f321193f;
        kotlin.jvm.internal.o.f(context, "context");
        Intent intent = new Intent();
        FinderObject finderObject = this.f321194g;
        intent.putExtra("feed_object_id", finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        FinderObject finderObject2 = this.f321194g;
        intent.putExtra("feed_object_nonceId", finderObject2 != null ? finderObject2.getObjectNonceId() : null);
        intent.putExtra("key_need_related_list", false);
        FinderObject finderObject3 = this.f321194g;
        if (finderObject3 != null) {
            r7 r7Var = r7.f97042a;
            intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(r7Var.i(r7.k(r7Var, FinderItem.Companion.a(finderObject3, 0), false, null, 4, null)), null, null));
        }
        ((w6) ((f5) n0.c(f5.class))).Rb(20, 2, 25, intent);
        ((f5) n0.c(f5.class)).getClass();
        m9.c(a1.f11528a, context, intent, false, 4, null);
        ((x4) ((r4) n0.c(r4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("doReportSnsCoverActionStruct", "com.tencent.mm.feature.sns.SnsReportHelperService");
        l0.f155111l0.h(4);
        SnsMethodCalculate.markEndTimeMs("doReportSnsCoverActionStruct", "com.tencent.mm.feature.sns.SnsReportHelperService");
    }

    public final void c(FinderObject finderObject) {
        String avatarUrl;
        this.f321194g = finderObject;
        if (finderObject != null) {
            this.f321192e.setVisibility(0);
            FinderContact contact = finderObject.getContact();
            s1 s1VarH = contact != null ? b32.d.h(contact, null, false, 3, null) : null;
            this.f321189b.post(new c(finderObject, s1VarH, this));
            this.f321190c.post(new d(this, finderObject));
            f1 f1VarB = j42.b0.b(finderObject);
            if (f1VarB == null || (avatarUrl = f1VarB.getString(1)) == null) {
                avatarUrl = s1VarH != null ? s1VarH.getAvatarUrl() : "";
            }
            this.f321188a.post(new e(avatarUrl, this));
        }
    }
}
