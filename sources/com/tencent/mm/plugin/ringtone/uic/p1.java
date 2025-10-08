package com.tencent.mm.plugin.ringtone.uic;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.ringtone.widget.RingtoneAuthorLayout;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;

/* loaded from: classes9.dex */
public final class p1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f149123d;

    public p1(x1 x1Var) {
        this.f149123d = x1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        cm3.i iVar = (cm3.i) obj;
        long j16 = iVar.f25290o;
        if (j16 > 0) {
            xl3.d.c(j16, iVar);
        }
        jm3.d dVar = this.f149123d.f149207d;
        if (dVar != null) {
            boolean z16 = iVar.f25289n;
            TextView textView = dVar.f281257b;
            MMAnimateView mMAnimateView = dVar.f281258c;
            Context context = dVar.f281262g;
            if (z16) {
                if (textView != null) {
                    textView.setText(context.getString(R.string.i3f));
                }
                if (textView != null) {
                    textView.setTextColor(is4.a.d(context, R.color.FG_4));
                }
                if (mMAnimateView != null) {
                    kotlin.jvm.internal.o.g(context, "context");
                    int iD = is4.a.d(context, R.color.a38);
                    Drawable drawableMutate = is4.a.i(context, R.raw.icons_filled_error).mutate();
                    kotlin.jvm.internal.o.f(drawableMutate, "mutate(...)");
                    drawableMutate.setColorFilter(new PorterDuffColorFilter(Color.argb(Color.alpha(iD), Color.red(iD), Color.green(iD), Color.blue(iD)), PorterDuff.Mode.SRC_ATOP));
                    drawableMutate.setAlpha(Color.alpha(iD));
                    mMAnimateView.setImageDrawable(drawableMutate);
                }
            } else {
                cm3.i iVar2 = dVar.f281263h;
                if (kotlin.jvm.internal.o.b(iVar2 != null ? iVar2.e() : null, iVar.e())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonRingtoneLayout", "hashCode is same:" + iVar.e() + ", skip bind!", null);
                    return;
                }
                if (textView != null) {
                    textView.setText(iVar.f25284i);
                }
                RingtoneAuthorLayout ringtoneAuthorLayout = dVar.f281261f;
                if (ringtoneAuthorLayout != null) {
                    ((p80.i0) ((q80.p0) bv4.n0.c(q80.p0.class))).aa(ringtoneAuthorLayout, iVar);
                }
                int iB = is4.a.b(context, iVar.j() ? 202 : 80);
                int iB2 = is4.a.b(context, iVar.j() ? 266 : 80);
                ImageView imageView = dVar.f281259d;
                if (imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
                    layoutParams2.width = iB;
                    layoutParams2.height = iB2;
                    imageView.setLayoutParams(layoutParams2);
                }
                int i16 = iVar.j() ? R.dimen.f36535df : R.dimen.f36526d7;
                if (mMAnimateView != null && (layoutParams = mMAnimateView.getLayoutParams()) != null) {
                    layoutParams.width = is4.a.h(context, i16);
                    layoutParams.height = is4.a.h(context, i16);
                    mMAnimateView.setLayoutParams(layoutParams);
                }
                if (mMAnimateView != null) {
                    kotlin.jvm.internal.o.g(context, "context");
                    int iD2 = is4.a.d(context, R.color.aaw);
                    Drawable drawableMutate2 = is4.a.i(context, R.raw.icons_outlined_play2).mutate();
                    kotlin.jvm.internal.o.f(drawableMutate2, "mutate(...)");
                    drawableMutate2.setColorFilter(new PorterDuffColorFilter(Color.argb(Color.alpha(iD2), Color.red(iD2), Color.green(iD2), Color.blue(iD2)), PorterDuff.Mode.SRC_ATOP));
                    drawableMutate2.setAlpha(Color.alpha(iD2));
                    mMAnimateView.setImageDrawable(drawableMutate2);
                }
                if (iVar.f25286k.length() > 0) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    b32.l.f11570a.e(iVar.f25286k, imageView, iVar.e());
                } else if (imageView != null) {
                    imageView.setImageResource(R.drawable.axm);
                }
                dVar.f281256a.setOnClickListener(new jm3.c(dVar, iVar));
            }
            boolean zB = kotlin.jvm.internal.o.b(iVar.g(), "voip_default_sound");
            View view = dVar.f281266k;
            if (zB) {
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "refreshCommonRingBackInfo", "(Lcom/tencent/mm/plugin/ringtone/params/TPMediaInfoDesc;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "refreshCommonRingBackInfo", "(Lcom/tencent/mm/plugin/ringtone/params/TPMediaInfoDesc;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "refreshCommonRingBackInfo", "(Lcom/tencent/mm/plugin/ringtone/params/TPMediaInfoDesc;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "refreshCommonRingBackInfo", "(Lcom/tencent/mm/plugin/ringtone/params/TPMediaInfoDesc;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            dVar.f281263h = iVar;
        }
    }
}
