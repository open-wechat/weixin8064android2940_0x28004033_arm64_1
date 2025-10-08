package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.kz;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public abstract class ri extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f98755e;

    /* renamed from: f, reason: collision with root package name */
    public final ql2.b f98756f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.r f98757g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f98758h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f98759i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f98760m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f98761n;

    /* renamed from: o, reason: collision with root package name */
    public kz f98762o;

    /* renamed from: p, reason: collision with root package name */
    public ValueAnimator f98763p;

    public /* synthetic */ ri(int i16, ql2.b bVar, int i17, di5.r rVar, di5.a aVar, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, (i18 & 2) != 0 ? new ql2.b() : bVar, (i18 & 4) != 0 ? -1 : i17, (i18 & 8) != 0 ? null : rVar, (i18 & 16) != 0 ? null : aVar);
    }

    public static /* synthetic */ void w(ri riVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshPostTime");
        }
        if ((i16 & 4) != 0) {
            f16 = 0.0f;
        }
        riVar.v(s0Var, baseFinderFeed, f16);
    }

    @Override // c75.r
    public int e() {
        return this.f98755e;
    }

    public final void n(c75.s0 holder, BaseFinderFeed feed) {
        Resources resources;
        Resources resources2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(feed, "feed");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.g4f);
        ImageView imageView = (ImageView) holder.n(R.id.f42756l91);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (feed.getFeedObject().isMemberFeed()) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b32.s1 contact = feed.getContact();
            if (wk5.i0.o(contact != null ? contact.field_username : null, np2.c.e(context), false, 2, null) && feed.getFeedObject().isPrivate()) {
                if (imageView != null) {
                    Context context2 = imageView.getContext();
                    Context context3 = imageView.getContext();
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context2, R.raw.finder_icons_filled_lock, (context3 == null || (resources2 = context3.getResources()) == null) ? 0 : resources2.getColor(R.color.f35393an)));
                }
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(0);
                return;
            }
        }
        if (feed.getFeedObject().getStickyTime() <= 0) {
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        if (imageView != null) {
            Context context4 = imageView.getContext();
            Context context5 = imageView.getContext();
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context4, R.raw.icons_outlined_top_new, (context5 == null || (resources = context5.getResources()) == null) ? 0 : resources.getColor(R.color.f35393an)));
        }
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    public final boolean o() {
        vr2 vr2Var;
        sw0 sw0Var;
        kz kzVar = this.f98762o;
        return !com.tencent.mm.sdk.platformtools.x8.K0((kzVar == null || (vr2Var = kzVar.f101365a) == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? null : sw0Var.getString(5));
    }

    public final void p(c75.s0 holder, Context context, BaseFinderFeed feed, String username) {
        jz jzVar;
        fz fzVar;
        String sessionBuffer;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(username, "username");
        oh5.f0 f0Var = null;
        if (j42.b0.f(feed.getFeedObject().getFeedObject(), holder, 0)) {
            jzVar = null;
        } else {
            wq4.mj bizInfo = feed.getFeedObject().getBizInfo();
            fz fzVar2 = jz.f126821y1;
            if (bizInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedRoundCornerConvert", "jumpBizProfile: bizUsername = " + bizInfo.getString(0), null);
                String string = bizInfo.getString(0);
                if (string == null) {
                    string = "";
                }
                Intent intent = new Intent();
                jzVar = null;
                fz.e(fzVar2, context, intent, feed.getItemId(), null, 0, 5, false, 0, 192, null);
                intent.putExtra("Contact_User", string);
                intent.putExtra("Contact_Scene", com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);
                boolean z16 = true;
                intent.putExtra("biz_profile_enter_from_finder", true);
                intent.putExtra("force_get_contact", true);
                intent.putExtra("key_use_new_contact_profile", true);
                intent.putExtra("biz_profile_tab_type", 1);
                String sessionBuffer2 = feed.getFeedObject().getFeedObject().getSessionBuffer();
                if (sessionBuffer2 != null && sessionBuffer2.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    long itemId = feed.getItemId();
                    fzVar = fzVar2;
                    jz jzVarF = fzVar.f(context);
                    sessionBuffer = f3Var.Md(itemId, jzVarF != null ? jzVarF.f126830m : 0);
                } else {
                    fzVar = fzVar2;
                    sessionBuffer = feed.getFeedObject().getFeedObject().getSessionBuffer();
                }
                intent.putExtra("Contact_Scene_Note", sessionBuffer);
                oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                f0Var = oh5.f0.f319900a;
            } else {
                fzVar = fzVar2;
                jzVar = null;
            }
            if (f0Var == null) {
                Intent intent2 = new Intent();
                intent2.putExtra("finder_username", username);
                fz.e(fzVar, context, intent2, feed.getItemId(), null, 0, 1, false, 0, 192, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent2);
            }
        }
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : jzVar;
        if (jzVar2 != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ya(4, feed.getItemId(), jzVar2.J3(), 1, username);
        }
    }

    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.e_e);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        String strN = item.n();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strN == null) {
            strN = "";
        }
        oe2.w wVar = new oe2.w(strN, f40.X);
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        TextView textView = (TextView) holder.n(R.id.fuv);
        int iIntValue = ((Number) ((oh5.n) this.f98761n).getValue()).intValue();
        di5.a aVar = this.f98758h;
        String str2 = (aVar == null || (str = (String) aVar.invoke()) == null) ? "" : str;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        textView.setText(r(context, paint, item.getFeedObject().getNickNameSpan(), iIntValue, str2));
        if (item.getCurrentUsed()) {
            View viewN = holder.n(R.id.g4l);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewN2 = holder.n(R.id.g4l);
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        t(holder, item);
        s(holder, item);
        TextView textView2 = (TextView) holder.n(R.id.f41454g13);
        String inner_recommend_reason = item.getFeedObject().getFeedObject().getInner_recommend_reason();
        if (inner_recommend_reason == null || inner_recommend_reason.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableString spannableStringYa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).ya(context, item.getFeedObject().getFeedObject().getInner_recommend_reason(), (int) textView2.getTextSize(), 1);
            int color = context.getResources().getColor(R.color.f36078u1);
            int color2 = context.getResources().getColor(R.color.f36092uf);
            com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringYa.getSpans(0, spannableStringYa.length(), com.tencent.mm.pluginsdk.ui.span.x0.class);
            if (x0VarArr != null) {
                for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : x0VarArr) {
                    x0Var.setColor(color2, color);
                }
            }
            textView2.setText(spannableStringYa);
            textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
        }
        ((TextView) holder.n(R.id.f41453g12)).setVisibility(8);
        d05.z zVar = d05.z.f207384a;
        boolean z18 = context instanceof AppCompatActivity;
        if (!z18) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        androidx.lifecycle.c1 c1VarA = zVar.a(appCompatActivity).a(t42.j7.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((t42.j7) c1VarA).P3(item, holder, "TWO_FLOW", false, new ni(item));
        if (i16 == 0 && item.getIsOriginFeed()) {
            View viewN3 = holder.n(R.id.f41963i22);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) holder.n(R.id.klw)).setVisibility(0);
        } else {
            View viewN4 = holder.n(R.id.f41963i22);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) holder.n(R.id.klw)).setVisibility(8);
        }
        View viewN5 = holder.n(R.id.i2f);
        if (viewN5 != null) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshFriendsLike", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshFriendsLike", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView3 = (TextView) holder.n(R.id.f41558gf4);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        imageView.setOnClickListener(new li(this, holder, item));
        textView.setOnClickListener(new mi(this, holder, item));
        u(holder, item);
        CheckBox checkBox = (CheckBox) holder.n(R.id.mie);
        if (!z18) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA2 = zVar.a(appCompatActivity).a(com.tencent.mm.plugin.finder.viewmodel.component.pd.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.pd pdVar = (com.tencent.mm.plugin.finder.viewmodel.component.pd) c1VarA2;
        if (!pdVar.f127382d || this.f98757g == null) {
            checkBox.setVisibility(8);
        } else {
            checkBox.setVisibility(0);
            boolean zB3 = pdVar.B3(item.getItemId());
            if (checkBox.isChecked() != zB3) {
                checkBox.setChecked(zB3);
            }
        }
        if (o()) {
            TextView textView4 = (TextView) holder.n(R.id.ebv);
            int color3 = context.getResources().getColor(R.color.f35812mj);
            int color4 = context.getResources().getColor(R.color.f35814ml);
            int color5 = context.getResources().getColor(R.color.f35816mn);
            textView.setTextColor(color3);
            textView4.setTextColor(color3);
            TextView textView5 = (TextView) holder.n(R.id.fwn);
            if (textView5 != null) {
                textView5.setTextColor(color3);
            }
            TextView textView6 = (TextView) holder.n(R.id.fvz);
            if (textView6 != null) {
                textView6.setTextColor(color3);
            }
            View viewN6 = holder.n(R.id.f41390fs4);
            if (viewN6 != null) {
                viewN6.setBackgroundColor(color5);
            }
            View viewN7 = holder.n(R.id.lb6);
            if (viewN7 != null) {
                viewN7.setBackgroundColor(color5);
            }
            View viewN8 = holder.n(R.id.l96);
            if (viewN8 != null) {
                viewN8.setBackgroundColor(color5);
            }
            holder.n(R.id.f42755l90).setBackgroundColor(color4);
            ((WeImageView) holder.n(R.id.f42756l91)).setIconColor(color4);
        }
    }

    public final CharSequence r(Context context, TextPaint textPaint, SpannableString spannableString, int i16, String str) {
        if (spannableString == null) {
            return null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return spannableString;
        }
        int I = wk5.n0.I(spannableString, str, 0, false, 6, null);
        int length = str.length() + I;
        if (I < 0) {
            return spannableString;
        }
        float fMeasureText = textPaint.measureText("\u2026");
        float fMeasureText2 = textPaint.measureText(spannableString, 0, I);
        float fMeasureText3 = textPaint.measureText(spannableString, I, length);
        float fMeasureText4 = textPaint.measureText(spannableString, length, spannableString.length());
        float f16 = fMeasureText2 + fMeasureText3;
        float f17 = i16;
        if (f16 + fMeasureText4 < f17) {
            spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f35342m)), I, length, 33);
            return spannableString;
        }
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f35342m)), 0, str.length(), 33);
        if (f16 + fMeasureText < f17) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString, 0, I);
            spannableStringBuilder.append((CharSequence) spannableString2);
            CharSequence charSequenceSubSequence = spannableString.subSequence(length, spannableString.length());
            kotlin.jvm.internal.o.f(charSequenceSubSequence, "subSequence(...)");
            spannableStringBuilder.append(TextUtils.ellipsize(charSequenceSubSequence, textPaint, (f17 - fMeasureText2) - fMeasureText3, TextUtils.TruncateAt.END));
            return spannableStringBuilder;
        }
        if (fMeasureText3 + fMeasureText4 + fMeasureText < f17) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            CharSequence charSequenceSubSequence2 = spannableString.subSequence(0, I);
            kotlin.jvm.internal.o.f(charSequenceSubSequence2, "subSequence(...)");
            spannableStringBuilder2.append(TextUtils.ellipsize(charSequenceSubSequence2, textPaint, (f17 - fMeasureText3) - fMeasureText4, TextUtils.TruncateAt.START));
            spannableStringBuilder2.append((CharSequence) spannableString2);
            spannableStringBuilder2.append((CharSequence) spannableString, length, spannableString.length());
            return spannableStringBuilder2;
        }
        if (fMeasureText + fMeasureText3 + fMeasureText >= f17) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append(TextUtils.ellipsize(spannableString2, textPaint, f17, TextUtils.TruncateAt.END));
            return spannableStringBuilder3;
        }
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
        float f18 = (f17 - fMeasureText3) / 2;
        CharSequence charSequenceSubSequence3 = spannableString.subSequence(0, I);
        kotlin.jvm.internal.o.f(charSequenceSubSequence3, "subSequence(...)");
        CharSequence charSequenceSubSequence4 = spannableString.subSequence(length, spannableString.length());
        kotlin.jvm.internal.o.f(charSequenceSubSequence4, "subSequence(...)");
        spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence3, textPaint, f18, TextUtils.TruncateAt.START));
        spannableStringBuilder4.append((CharSequence) spannableString2);
        spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence4, textPaint, f18, TextUtils.TruncateAt.END));
        return spannableStringBuilder4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(c75.s0 r13, com.tencent.mm.plugin.finder.model.BaseFinderFeed r14) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ri.s(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(c75.s0 r10, com.tencent.mm.plugin.finder.model.BaseFinderFeed r11) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ri.t(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public void u(c75.s0 holder, BaseFinderFeed item) {
        FinderAuthInfo finderAuthInfo;
        wq4.mj mjVarA;
        FinderAuthInfo finderAuthInfo2;
        wq4.mj mjVarA2;
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        RingProgressView ringProgressView = (RingProgressView) holder.n(R.id.lb7);
        View viewN = holder.n(R.id.lb6);
        View viewN2 = holder.n(R.id.l96);
        View viewN3 = holder.n(R.id.e_e);
        View viewN4 = holder.n(R.id.fuv);
        ImageView imageView = (ImageView) holder.n(R.id.f40027a85);
        Context context = holder.f20431e;
        float fQ = is4.a.q(context);
        if (!(fQ == 1.0f) && (layoutParams = imageView.getLayoutParams()) != null) {
            int dimension = (int) (context.getResources().getDimension(R.dimen.f36490c9) * fQ);
            layoutParams.width = dimension;
            layoutParams.height = dimension;
            imageView.setLayoutParams(layoutParams);
        }
        if (item.getFeedObject().isPostFailed()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!item.getFeedObject().isPostFinish() && !item.w0()) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewN4, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ringProgressView.getProgress(), item.getFeedObject().getPostInfo().getInteger(4));
            this.f98763p = valueAnimatorOfInt;
            kotlin.jvm.internal.o.d(valueAnimatorOfInt);
            valueAnimatorOfInt.addUpdateListener(new oi(ringProgressView));
            ValueAnimator valueAnimator = this.f98763p;
            kotlin.jvm.internal.o.d(valueAnimator);
            ValueAnimator duration = valueAnimator.setDuration(400L);
            if (duration != null) {
                duration.start();
                return;
            }
            return;
        }
        ArrayList arrayList9 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList9.add(8);
        Collections.reverse(arrayList9);
        ie0.a.d(viewN2, arrayList9.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(8);
        Collections.reverse(arrayList10);
        ie0.a.d(viewN, arrayList10.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = this.f98756f.f338001b;
        if (i16 == 2) {
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(viewN3, arrayList11.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(viewN4, arrayList12.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            return;
        }
        b32.g1 g1Var = b32.g1.f11555a;
        if (i16 != 3) {
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(0);
            Collections.reverse(arrayList13);
            ie0.a.d(viewN3, arrayList13.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            ie0.a.d(viewN4, arrayList14.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b32.s1 contact = item.getContact();
            if (contact == null || (mjVarA = b32.d.a(contact, false)) == null || (finderAuthInfoE = b32.d.e(mjVarA)) == null) {
                b32.s1 contact2 = item.getContact();
                if (contact2 != null) {
                    FinderAuthInfo finderAuthInfoE = contact2.field_authInfo;
                    finderAuthInfo = finderAuthInfoE;
                } else {
                    finderAuthInfo = null;
                }
            } else {
                finderAuthInfo = finderAuthInfoE;
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            kotlin.jvm.internal.o.d(imageView);
            pp2.la.a(g1Var, imageView, finderAuthInfo, 0, 4, null);
            return;
        }
        b32.g gVar = b32.h.f11556a;
        String str = item.getFeedObject().field_username;
        wq4.mj bizInfo = item.getFeedObject().getBizInfo();
        if (!b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null)) {
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(8);
            Collections.reverse(arrayList15);
            ie0.a.d(viewN3, arrayList15.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(8);
            Collections.reverse(arrayList16);
            ie0.a.d(viewN4, arrayList16.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            return;
        }
        ArrayList arrayList17 = new ArrayList();
        arrayList17.add(0);
        Collections.reverse(arrayList17);
        ie0.a.d(viewN3, arrayList17.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList17.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList18 = new ArrayList();
        arrayList18.add(0);
        Collections.reverse(arrayList18);
        ie0.a.d(viewN4, arrayList18.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList18.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert", "refreshPost", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b32.s1 contact3 = item.getContact();
        if (contact3 == null || (mjVarA2 = b32.d.a(contact3, false)) == null || (finderAuthInfoE = b32.d.e(mjVarA2)) == null) {
            b32.s1 contact4 = item.getContact();
            if (contact4 != null) {
                FinderAuthInfo finderAuthInfoE2 = contact4.field_authInfo;
                finderAuthInfo2 = finderAuthInfoE2;
            } else {
                finderAuthInfo2 = null;
            }
        } else {
            finderAuthInfo2 = finderAuthInfoE2;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.d(imageView);
        pp2.la.a(g1Var, imageView, finderAuthInfo2, 0, 4, null);
    }

    public final void v(c75.s0 holder, BaseFinderFeed item, float f16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        long integer = item.getFeedObject().getLiveInfo() != null ? r0.getInteger(6) : 0L;
        if (integer == 0) {
            integer = item.getFeedObject().getCreateTime() * 1000;
        }
        if (integer <= 0 || !item.getFeedObject().isPostFinish()) {
            TextView textView = (TextView) holder.n(R.id.l1s);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = (TextView) holder.n(R.id.l1s);
        if (textView2 != null) {
            textView2.setVisibility(0);
            Context context = holder.f20431e;
            textView2.setText(com.tencent.mm.plugin.finder.assist.w2.k(context, integer));
            if (f16 > 0.0f) {
                textView2.setTextSize(0, f16 * is4.a.q(context));
            }
        }
    }

    public final void x(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.i1g);
        ImageView imageView = (ImageView) holder.n(R.id.i1n);
        textView.setVisibility(item.getFeedObject().getReadCount() > 0 ? 0 : 8);
        imageView.setVisibility(item.getFeedObject().getReadCount() <= 0 ? 8 : 0);
        Context context = holder.f20431e;
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_eyes_on, context.getResources().getColor(R.color.f35393an)));
        textView.setText(com.tencent.mm.plugin.finder.assist.w2.i(item.getFeedObject().getReadCount()));
        textView.setTextColor(context.getResources().getColor(R.color.f35393an));
    }

    public ri(int i16, ql2.b itemViewConfig, int i17, di5.r rVar, di5.a aVar) {
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        this.f98755e = i16;
        this.f98756f = itemViewConfig;
        this.f98757g = rVar;
        this.f98758h = aVar;
        this.f98759i = oh5.h.a(pi.f98574d);
        this.f98760m = oh5.h.a(ki.f98198d);
        this.f98761n = oh5.h.a(new qi(this));
    }
}
